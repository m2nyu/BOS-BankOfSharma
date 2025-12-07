package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class PrepaidCardService {

    // Inject repositories
    @Autowired
    private PrepaidCardRepository prepaidCardRepository;

    @Autowired
    private AccountRepository accountRepository;

    // Inject the main account service (for withdrawals)
    @Autowired
    private AccountService accountService;

    /**
     * Creates a new prepaid card by withdrawing funds from the main account.
     */
    @Transactional // Ensures this is all-or-nothing
    public PrepaidCard createPrepaidCard(int userId, BigDecimal amount) throws Exception {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Withdraw money from the main account (this can throw an error)
        accountService.withdraw(account.getAccountId(), amount);

        // 3. If withdrawal is successful, create the card
        PrepaidCard newCard = new PrepaidCard();
        newCard.setAccountId(account.getAccountId());
        newCard.setBalance(amount); // Load the card with the withdrawn amount
        newCard.setCreatedAt(LocalDateTime.now());

        // 4. Generate a unique card number
        // We add a loop to ensure the (very rare) chance of a duplicate doesn't
        // cause a database error.
        String cardNumber;
        do {
            cardNumber = generateRandomCardNumber();
        } while (prepaidCardRepository.findByCardNumber(cardNumber).isPresent()); // Assumes you'll add findByCardNumber

        newCard.setCardNumber(cardNumber);

        // 5. Save and return the new card
        return prepaidCardRepository.save(newCard);
    }

    /**
     * Gets a list of all prepaid cards for a user.
     */
    public List<PrepaidCard> getCardsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method from the repository
        return prepaidCardRepository.findByAccountId(account.getAccountId());
    }

    /**
     * Helper method to generate a random 16-digit card number.
     * (e.g., "5555 1234 5678 9012")
     */
    private String generateRandomCardNumber() {
        Random random = new Random();
        StringBuilder card = new StringBuilder("5555"); // Start with a bank prefix

        for (int i = 0; i < 3; i++) {
            card.append(" ");
            for (int j = 0; j < 4; j++) {
                card.append(random.nextInt(10));
            }
        }
        return card.toString();
    }
}
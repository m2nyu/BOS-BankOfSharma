package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- THE FIX IS HERE

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class ShareTradingAccountService {

    // Inject repositories
    @Autowired
    private ShareTradingAccountRepository tradingRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountService accountService;

    /**
     * Creates a new, empty share trading account for a user.
     */
    public ShareTradingAccount createTradingAccount(int userId) {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Create the new trading account object
        ShareTradingAccount newTradingAccount = new ShareTradingAccount();
        newTradingAccount.setAccountId(account.getAccountId());
        newTradingAccount.setCashBalance(BigDecimal.ZERO); // Starts with $0
        newTradingAccount.setCreatedAt(LocalDateTime.now());

        // 3. Generate a unique trading account number
        String tradingAccountNumber;
        do {
            tradingAccountNumber = generateRandomTradingNumber();
        } while (tradingRepository.findByTradingAccountNumber(tradingAccountNumber).isPresent());

        newTradingAccount.setTradingAccountNumber(tradingAccountNumber);

        // 4. Save and return the new account
        return tradingRepository.save(newTradingAccount);
    }

    /**
     * Gets a list of all trading accounts for a user.
     */
    public List<ShareTradingAccount> getTradingAccountsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // --- UPDATED LINE ---
        // Use the new stable-order method
        return tradingRepository.findByAccountIdOrderByTradingAccountIdAsc(account.getAccountId());
    }

    /**
     * Helper method to generate a random trading account number.
     */
    private String generateRandomTradingNumber() {
        Random random = new Random();
        int number = 10000000 + random.nextInt(90000000); // 8-digit number
        return "TRD-" + number;
    }

    /**
     * Transfers money FROM the main account TO the trading account.
     */
    @Transactional
    public ShareTradingAccount fundAccount(int userId, BigDecimal amount) throws Exception {
        Account mainAccount = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Main account not found"));
        accountService.withdraw(mainAccount.getAccountId(), amount);

        // --- UPDATED LINE ---
        // Use the new stable-order method
        ShareTradingAccount tradingAccount = tradingRepository.findByAccountIdOrderByTradingAccountIdAsc(mainAccount.getAccountId())
                .stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Trading account not found"));

        tradingAccount.setCashBalance(tradingAccount.getCashBalance().add(amount));
        return tradingRepository.save(tradingAccount);
    }

    /**
     * Transfers money FROM the trading account TO the main account.
     */
    @Transactional
    public ShareTradingAccount withdrawFromAccount(int userId, BigDecimal amount) throws Exception {
        Account mainAccount = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Main account not found"));

        // --- UPDATED LINE ---
        // Use the new stable-order method
        ShareTradingAccount tradingAccount = tradingRepository.findByAccountIdOrderByTradingAccountIdAsc(mainAccount.getAccountId())
                .stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Trading account not found"));

        if (tradingAccount.getCashBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds in trading account. Balance: $" + tradingAccount.getCashBalance());
        }

        tradingAccount.setCashBalance(tradingAccount.getCashBalance().subtract(amount));
        tradingRepository.save(tradingAccount);

        accountService.deposit(mainAccount.getAccountId(), amount);

        return tradingAccount;
    }
}
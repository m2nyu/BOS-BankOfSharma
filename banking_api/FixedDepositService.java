package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FixedDepositService {

    // Inject the tool for THIS feature
    @Autowired
    private FixedDepositRepository fixedDepositRepository;

    // Inject the tool for the main Account
    @Autowired
    private AccountRepository accountRepository;

    // Inject the BRAIN for the main Account
    @Autowired
    private AccountService accountService;

    /**
     * Creates a new fixed deposit.
     * This is @Transactional, meaning if any step fails,
     * the whole operation is rolled back.
     */
    @Transactional
    // THIS IS THE FIXED LINE:
    public FixedDeposit createFixedDeposit(int userId, BigDecimal amount, int termInMonths) throws Exception {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Withdraw the money from their main account
        // This line will now work, as its warning is being handled
        accountService.withdraw(account.getAccountId(), amount);

        // 3. If withdrawal was successful, create the new Fixed Deposit
        FixedDeposit newFD = new FixedDeposit();
        newFD.setAccountId(account.getAccountId());
        newFD.setAmount(amount);
        newFD.setCreatedAt(LocalDateTime.now());

        // Set a simple interest rate and maturity date
        newFD.setInterestRate(new BigDecimal("3.50")); // 3.5%
        newFD.setMaturityDate(LocalDateTime.now().plusMonths(termInMonths));

        // 4. Save the new deposit and return it
        return fixedDepositRepository.save(newFD);
    }

    /**
     * Gets a list of all fixed deposits for a user.
     */
    public List<FixedDeposit> getDepositsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method we created in the repository
        return fixedDepositRepository.findByAccountId(account.getAccountId());
    }
}
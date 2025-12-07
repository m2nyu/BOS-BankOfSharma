package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service // Tells Spring this is our "Account" brain
public class AccountService {

    @Autowired // Injects the "Account" database tool
    private AccountRepository accountRepository;

    /**
     * Gets the account details for a specific user.
     *
     * @param userId The ID of the user.
     * @return The Account.
     * @throws Exception if no account is found.
     */
    public Account getAccountByUserId(int userId) throws Exception {
        Optional<Account> accountOptional = accountRepository.findByUserId(userId);

        if (accountOptional.isEmpty()) {
            throw new Exception("No account found for user ID: " + userId);
        }

        return accountOptional.get();
    }

    /**
     * Deposits a specific amount into an account.
     *
     * @param accountId The ID of the account.
     * @param amount    The amount to deposit (must be > 0).
     * @return The updated Account.
     * @throws Exception if amount is invalid or account not found.
     */
    @Transactional // Ensures this operation is "all or nothing"
    public Account deposit(int accountId, BigDecimal amount) throws Exception {
        // 1. Validation: Check if amount is positive
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Deposit amount must be positive.");
        }

        // 2. Get the account
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new Exception("Account not found: " + accountId));

        // 3. Do the math
        BigDecimal newBalance = account.getBalance().add(amount);
        account.setBalance(newBalance);

        // 4. Save the updated account to the database
        return accountRepository.save(account);
    }

    /**
     * Withdraws a specific amount from an account.
     *
     * @param accountId The ID of the account.
     * @param amount    The amount to withdraw (must be > 0).
     * @return The updated Account.
     * @throws Exception if amount is invalid, account not found, or insufficient funds.
     */
    @Transactional // Ensures this operation is "all or nothing"
    public Account withdraw(int accountId, BigDecimal amount) throws Exception {
        // 1. Validation: Check if amount is positive
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Withdrawal amount must be positive.");
        }

        // 2. Get the account
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new Exception("Account not found: " + accountId));

        // 3. Business Logic: Check for sufficient funds
        if (account.getBalance().compareTo(amount) < 0) {
            // compareTo() < 0 means balance is LESS THAN amount
            throw new Exception("Insufficient funds. Current balance: " + account.getBalance());
        }

        // 4. Do the math
        BigDecimal newBalance = account.getBalance().subtract(amount);
        account.setBalance(newBalance);

        // 5. Save the updated account to the database
        return accountRepository.save(account);
    }
}
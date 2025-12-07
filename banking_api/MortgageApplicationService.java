package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MortgageApplicationService {

    // Inject repositories
    @Autowired
    private MortgageApplicationRepository mortgageRepository;

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Creates a new mortgage application and saves it as "Pending".
     */
    public MortgageApplication submitApplication(int userId, String address, BigDecimal value, BigDecimal downPayment, int term) {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Create the new application object
        MortgageApplication app = new MortgageApplication();
        app.setAccountId(account.getAccountId());
        app.setPropertyAddress(address);
        app.setPropertyValue(value);
        app.setDownPayment(downPayment);
        app.setLoanTermYears(term);
        app.setStatus("Pending"); // Set default status
        app.setAppliedOn(LocalDateTime.now());

        // 3. Save and return the new application
        return mortgageRepository.save(app);
    }

    /**
     * Gets a list of all mortgage applications for a user.
     */
    public List<MortgageApplication> getApplicationsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method from the repository
        return mortgageRepository.findByAccountId(account.getAccountId());
    }
}
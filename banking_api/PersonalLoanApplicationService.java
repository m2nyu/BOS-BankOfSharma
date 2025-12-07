package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PersonalLoanApplicationService {

    // Inject repositories
    @Autowired
    private PersonalLoanApplicationRepository loanRepository;

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Creates a new loan application and saves it as "Pending".
     */
    public PersonalLoanApplication submitApplication(int userId, BigDecimal amount, int term, String purpose) {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Create the new application object
        PersonalLoanApplication app = new PersonalLoanApplication();
        app.setAccountId(account.getAccountId());
        app.setAmountRequested(amount);
        app.setLoanTermMonths(term);
        app.setPurpose(purpose);
        app.setStatus("Pending"); // Set default status
        app.setAppliedOn(LocalDateTime.now());

        // 3. Save and return the new application
        return loanRepository.save(app);
    }

    /**
     * Gets a list of all loan applications for a user.
     */
    public List<PersonalLoanApplication> getApplicationsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method from the repository
        return loanRepository.findByAccountId(account.getAccountId());
    }
}
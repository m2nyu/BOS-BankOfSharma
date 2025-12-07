package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CarLoanApplicationService {

    // Inject repositories
    @Autowired
    private CarLoanApplicationRepository carLoanRepository;

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Creates a new car loan application and saves it as "Pending".
     */
    public CarLoanApplication submitApplication(int userId, BigDecimal amount, int term, String make, String model, int year) {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Create the new application object
        CarLoanApplication app = new CarLoanApplication();
        app.setAccountId(account.getAccountId());
        app.setAmountRequested(amount);
        app.setLoanTermMonths(term);
        app.setVehicleMake(make);
        app.setVehicleModel(model);
        app.setVehicleYear(year);
        app.setStatus("Pending"); // Set default status
        app.setAppliedOn(LocalDateTime.now());

        // 3. Save and return the new application
        return carLoanRepository.save(app);
    }

    /**
     * Gets a list of all car loan applications for a user.
     */
    public List<CarLoanApplication> getApplicationsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method from the repository
        return carLoanRepository.findByAccountId(account.getAccountId());
    }
}
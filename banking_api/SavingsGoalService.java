package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SavingsGoalService {

    // Inject repositories
    @Autowired
    private SavingsGoalRepository savingsGoalRepository;

    @Autowired
    private AccountRepository accountRepository;

    // Inject the main account service (for withdrawals)
    @Autowired
    private AccountService accountService;

    /**
     * Creates a new, empty savings goal.
     */
    public SavingsGoal createGoal(int userId, String goalName, BigDecimal targetAmount) {
        // 1. Find the user's main account ID
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Create the new goal object
        SavingsGoal newGoal = new SavingsGoal();
        newGoal.setAccountId(account.getAccountId());
        newGoal.setGoalName(goalName);
        newGoal.setTargetAmount(targetAmount);
        newGoal.setCurrentAmount(BigDecimal.ZERO); // Start with $0
        newGoal.setCreatedAt(LocalDateTime.now());

        // 3. Save and return the new goal
        return savingsGoalRepository.save(newGoal);
    }

    /**
     * Transfers money from the user's main account into a savings goal.
     */
    @Transactional // Ensures this is all-or-nothing
    public SavingsGoal transferToGoal(int userId, int goalId, BigDecimal amount) throws Exception {

        // 1. Find the user's main account
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // 2. Withdraw money from the main account (this can throw an error)
        accountService.withdraw(account.getAccountId(), amount);

        // 3. Find the specific savings goal
        SavingsGoal goal = savingsGoalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Savings goal not found with ID: " + goalId));

        // 4. Check if this goal actually belongs to the user
        if (goal.getAccountId() != account.getAccountId()) {
            throw new Exception("This goal does not belong to the logged-in user.");
        }

        // 5. Add the money to the goal's current amount
        goal.setCurrentAmount(goal.getCurrentAmount().add(amount));

        // 6. Save the updated goal and return it
        return savingsGoalRepository.save(goal);
    }

    /**
     * Gets a list of all savings goals for a user.
     */
    public List<SavingsGoal> getGoalsForUser(int userId) {
        // Find the account ID first
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user ID: " + userId));

        // Use the custom method from the repository
        return savingsGoalRepository.findByAccountId(account.getAccountId());
    }
}
package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/goals") // Base URL for all savings goal actions
public class SavingsGoalController {

    @Autowired
    private SavingsGoalService savingsGoalService;

    /**
     * Endpoint to create a new savings goal.
     * Listens for POST requests to "/api/goals/create"
     * Expects JSON: { "userId": 1, "goalName": "Vacation", "targetAmount": 1000 }
     */
    @PostMapping("/create")
    public ResponseEntity<?> createGoal(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            String goalName = (String) payload.get("goalName");
            BigDecimal targetAmount = new BigDecimal(payload.get("targetAmount").toString());

            SavingsGoal newGoal = savingsGoalService.createGoal(userId, goalName, targetAmount);
            return ResponseEntity.ok(newGoal);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to transfer money to a savings goal.
     * Listens for POST requests to "/api/goals/transfer"
     * Expects JSON: { "userId": 1, "goalId": 1, "amount": 50 }
     */
    @PostMapping("/transfer")
    public ResponseEntity<?> transferToGoal(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            int goalId = (Integer) payload.get("goalId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // This service method can throw an "Insufficient funds" exception
            SavingsGoal updatedGoal = savingsGoalService.transferToGoal(userId, goalId, amount);
            return ResponseEntity.ok(updatedGoal);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all savings goals for a specific user.
     * Listens for GET requests to "/api/goals/user/1", "/api/goals/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getGoalsForUser(@PathVariable int userId) {
        try {
            List<SavingsGoal> goals = savingsGoalService.getGoalsForUser(userId);
            return ResponseEntity.ok(goals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
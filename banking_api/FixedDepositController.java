package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deposits") // Base URL for all fixed deposit actions
public class FixedDepositController {

    @Autowired
    private FixedDepositService fixedDepositService;

    /**
     * Endpoint to create a new fixed deposit.
     * Listens for POST requests to "/api/deposits/create"
     * Expects JSON: { "userId": 1, "amount": 1000, "termInMonths": 12 }
     */
    @PostMapping("/create")
    public ResponseEntity<?> createFixedDeposit(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());
            int termInMonths = (Integer) payload.get("termInMonths");

            // Call the service, which might throw an exception
            FixedDeposit newFD = fixedDepositService.createFixedDeposit(userId, amount, termInMonths);

            // Send 200 OK with the new deposit details
            return ResponseEntity.ok(newFD);

        } catch (Exception e) {
            // If any error occurs (like "Insufficient funds"), send a 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all fixed deposits for a specific user.
     * Listens for GET requests to "/api/deposits/user/1", "/api/deposits/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getDepositsForUser(@PathVariable int userId) {
        try {
            List<FixedDeposit> deposits = fixedDepositService.getDepositsForUser(userId);
            return ResponseEntity.ok(deposits);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

// Set the base URL for all methods in this class
// All our account URLs will start with "http://localhost:8080/api/accounts"
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    // Inject our "account brain" (the AccountService)
    @Autowired
    private AccountService accountService;

    /**
     * Creates the GET BALANCE/DETAILS endpoint.
     * Listens for GET requests to "/api/accounts/user/{userId}"
     * For example: "/api/accounts/user/1"
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAccountByUserId(@PathVariable int userId) {
        try {
            // Call the service to find the account
            Account account = accountService.getAccountByUserId(userId);
            // Send 200 OK with the account details
            return ResponseEntity.ok(account);
        } catch (Exception e) {
            // Send 400 Bad Request if no account is found
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Creates the DEPOSIT endpoint.
     * Listens for POST requests to "/api/accounts/deposit"
     * Expects JSON: {"accountId": 1, "amount": 100.00}
     */
    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int accountId = (Integer) payload.get("accountId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // Call the service to perform the deposit
            Account updatedAccount = accountService.deposit(accountId, amount);
            // Send 200 OK with the *new* account state
            return ResponseEntity.ok(updatedAccount);
        } catch (Exception e) {
            // Send 400 Bad Request (e.g., "Amount must be positive")
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Creates the WITHDRAW endpoint.
     * Listens for POST requests to "/api/accounts/withdraw"
     * Expects JSON: {"accountId": 1, "amount": 50.00}
     */
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int accountId = (Integer) payload.get("accountId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // Call the service to perform the withdrawal
            Account updatedAccount = accountService.withdraw(accountId, amount);
            // Send 200 OK with the *new* account state
            return ResponseEntity.ok(updatedAccount);
        } catch (Exception e) {
            // Send 400 Bad Request (e.g., "Insufficient funds")
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
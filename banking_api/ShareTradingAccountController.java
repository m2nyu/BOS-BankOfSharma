package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trading") // Base URL for all trading account actions
public class ShareTradingAccountController {

    @Autowired
    private ShareTradingAccountService tradingService;

    /**
     * Endpoint to open a new share trading account.
     * Listens for POST requests to "/api/trading/open"
     * Expects JSON: { "userId": 1 }
     */
    @PostMapping("/open")
    public ResponseEntity<?> openTradingAccount(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            ShareTradingAccount newAccount = tradingService.createTradingAccount(userId);
            return ResponseEntity.ok(newAccount);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all trading accounts for a specific user.
     * Listens for GET requests to "/api/trading/user/1", "/api/trading/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getTradingAccountsForUser(@PathVariable int userId) {
        try {
            List<ShareTradingAccount> accounts = tradingService.getTradingAccountsForUser(userId);
            return ResponseEntity.ok(accounts);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // === NEW ENDPOINT 1: FUND ACCOUNT ===
    /**
     * Endpoint to add funds to the trading account from the main account.
     * Listens for POST requests to "/api/trading/fund"
     * Expects JSON: { "userId": 1, "amount": 100 }
     */
    @PostMapping("/fund")
    public ResponseEntity<?> fundTradingAccount(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // This service method can throw "Insufficient funds"
            ShareTradingAccount updatedAccount = tradingService.fundAccount(userId, amount);
            return ResponseEntity.ok(updatedAccount);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // === NEW ENDPOINT 2: WITHDRAW FUNDS ===
    /**
     * Endpoint to withdraw funds from the trading account to the main account.
     * Listens for POST requests to "/api/trading/withdraw"
     * Expects JSON: { "userId": 1, "amount": 100 }
     */
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdrawFromTradingAccount(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // This service method can throw "Insufficient funds"
            ShareTradingAccount updatedAccount = tradingService.withdrawFromAccount(userId, amount);
            return ResponseEntity.ok(updatedAccount);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
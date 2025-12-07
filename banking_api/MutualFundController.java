package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mutual-funds") // Base URL for all mutual fund actions
public class MutualFundController {

    @Autowired
    private MutualFundService mutualFundService;

    /**
     * Endpoint to get the complete list of all available mutual funds.
     * Listens for GET requests to "/api/mutual-funds/all"
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllAvailableFunds() {
        try {
            List<MutualFund> funds = mutualFundService.getAllAvailableFunds();
            return ResponseEntity.ok(funds);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get the list of funds a specific user owns.
     * Listens for GET requests to "/api/mutual-funds/user/1", "/api/mutual-funds/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getHoldingsForUser(@PathVariable int userId) {
        try {
            List<UserMutualFundHolding> holdings = mutualFundService.getUserHoldings(userId);
            return ResponseEntity.ok(holdings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to buy a mutual fund.
     * Listens for POST requests to "/api/mutual-funds/buy"
     * Expects JSON: { "userId": 1, "fundId": 2, "amount": 500 }
     */
    @PostMapping("/buy")
    public ResponseEntity<?> buyFund(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            int fundId = (Integer) payload.get("fundId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            UserMutualFundHolding holding = mutualFundService.buyFund(userId, fundId, amount);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to sell a mutual fund.
     * Listens for POST requests to "/api/mutual-funds/sell"
     * Expects JSON: { "userId": 1, "fundId": 2, "units": 10.5 }
     */
    @PostMapping("/sell")
    public ResponseEntity<?> sellFund(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            int fundId = (Integer) payload.get("fundId");
            BigDecimal units = new BigDecimal(payload.get("units").toString());

            UserMutualFundHolding holding = mutualFundService.sellFund(userId, fundId, units);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
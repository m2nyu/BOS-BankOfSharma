package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fx") // Base URL for all FX actions
public class FxController {

    @Autowired
    private FxService fxService;

    /**
     * Endpoint to get the complete list of all available currencies and rates.
     * Listens for GET requests to "/api/fx/rates"
     */
    @GetMapping("/rates")
    public ResponseEntity<?> getAllAvailableRates() {
        try {
            List<FxRate> rates = fxService.getAllAvailableRates();
            return ResponseEntity.ok(rates);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get the list of currencies a specific user owns.
     * Listens for GET requests to "/api/fx/user/1", "/api/fx/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getHoldingsForUser(@PathVariable int userId) {
        try {
            List<UserFxHolding> holdings = fxService.getUserHoldings(userId);
            return ResponseEntity.ok(holdings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to buy a foreign currency.
     * Listens for POST requests to "/api/fx/buy"
     * Expects JSON: { "userId": 1, "currencyCode": "EUR", "amount": 100.50 }
     * 'amount' is the amount of USD to spend.
     */
    @PostMapping("/buy")
    public ResponseEntity<?> buyFx(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            String currencyCode = (String) payload.get("currencyCode");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            UserFxHolding holding = fxService.buyFx(userId, currencyCode, amount);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to sell a foreign currency.
     * Listens for POST requests to "/api/fx/sell"
     * Expects JSON: { "userId": 1, "currencyCode": "EUR", "units": 50.25 }
     * 'units' is the amount of foreign currency to sell.
     */
    @PostMapping("/sell")
    public ResponseEntity<?> sellFx(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            String currencyCode = (String) payload.get("currencyCode");
            BigDecimal units = new BigDecimal(payload.get("units").toString());

            UserFxHolding holding = fxService.sellFx(userId, currencyCode, units);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
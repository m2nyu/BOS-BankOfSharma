package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bonds") // Base URL for all bond actions
public class BondController {

    @Autowired
    private BondService bondService;

    /**
     * Endpoint to get the complete list of all available bonds.
     * Listens for GET requests to "/api/bonds/all"
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllAvailableBonds() {
        try {
            List<Bond> bonds = bondService.getAllAvailableBonds();
            return ResponseEntity.ok(bonds);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get the list of bonds a specific user owns.
     * Listens for GET requests to "/api/bonds/user/1", "/api/bonds/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getHoldingsForUser(@PathVariable int userId) {
        try {
            List<UserBondHolding> holdings = bondService.getUserHoldings(userId);
            return ResponseEntity.ok(holdings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to buy a bond.
     * Listens for POST requests to "/api/bonds/buy"
     * Expects JSON: { "userId": 1, "bondId": 2, "units": 5 }
     */
    @PostMapping("/buy")
    public ResponseEntity<?> buyBond(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            int bondId = (Integer) payload.get("bondId");
            int units = (Integer) payload.get("units");

            UserBondHolding holding = bondService.buyBond(userId, bondId, units);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to sell a bond.
     * Listens for POST requests to "/api/bonds/sell"
     * Expects JSON: { "userId": 1, "bondId": 2, "units": 3 }
     */
    @PostMapping("/sell")
    public ResponseEntity<?> sellBond(@RequestBody Map<String, Object> payload) {
        try {
            int userId = (Integer) payload.get("userId");
            int bondId = (Integer) payload.get("bondId");
            int units = (Integer) payload.get("units");

            UserBondHolding holding = bondService.sellBond(userId, bondId, units);
            return ResponseEntity.ok(holding);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
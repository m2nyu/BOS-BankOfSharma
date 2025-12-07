package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prepaid") // Base URL for all prepaid card actions
public class PrepaidCardController {

    @Autowired
    private PrepaidCardService prepaidCardService;

    /**
     * Endpoint to create a new prepaid card.
     * Listens for POST requests to "/api/prepaid/create"
     * Expects JSON: { "userId": 1, "amount": 100 }
     */
    @PostMapping("/create")
    public ResponseEntity<?> createPrepaidCard(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            // This service method can throw an "Insufficient funds" exception
            PrepaidCard newCard = prepaidCardService.createPrepaidCard(userId, amount);

            // Send 200 OK with the new card details
            return ResponseEntity.ok(newCard);

        } catch (Exception e) {
            // If any error occurs, send a 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all prepaid cards for a specific user.
     * Listens for GET requests to "/api/prepaid/user/1", "/api/prepaid/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getCardsForUser(@PathVariable int userId) {
        try {
            List<PrepaidCard> cards = prepaidCardService.getCardsForUser(userId);
            return ResponseEntity.ok(cards);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
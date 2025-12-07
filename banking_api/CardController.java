package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

// @RestController tells Spring this is a Controller that returns JSON
@RestController
// Sets the base URL for all methods in this class
@RequestMapping("/api/cards")
public class CardController {

    // Inject our "card brain"
    @Autowired
    private CardService cardService;

    /**
     * Creates the "Apply for Card" endpoint.
     * Listens for POST requests to "/api/cards/apply"
     * Expects JSON like:
     * {
     * "userId": 1,
     * "cardType": "Platinum Credit",
     * "annualIncome": 50000.00
     * }
     */
    @PostMapping("/apply")
    public ResponseEntity<?> applyForCard(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            String cardType = (String) payload.get("cardType");
            BigDecimal annualIncome = new BigDecimal(payload.get("annualIncome").toString());

            // Call the service to do the work
            CardApplication newApplication = cardService.submitApplication(
                    userId,
                    cardType,
                    annualIncome
            );

            // Send 200 OK with the new application details
            return ResponseEntity.ok(newApplication);

        } catch (Exception e) {
            // Send 400 Bad Request if something goes wrong
            return ResponseEntity.badRequest().body("Error submitting application: " + e.getMessage());
        }
    }

    // Later, we could add a GET endpoint for a user to check their application status
    // @GetMapping("/status/{userId}")
}
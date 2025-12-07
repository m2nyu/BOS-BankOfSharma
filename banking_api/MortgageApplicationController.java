package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mortgages") // Base URL for all mortgage actions
public class MortgageApplicationController {

    @Autowired
    private MortgageApplicationService mortgageService;

    /**
     * Endpoint to submit a new mortgage application.
     * Listens for POST requests to "/api/mortgages/apply"
     */
    @PostMapping("/apply")
    public ResponseEntity<?> applyForMortgage(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            String address = (String) payload.get("address");
            BigDecimal value = new BigDecimal(payload.get("value").toString());
            BigDecimal downPayment = new BigDecimal(payload.get("downPayment").toString());
            int term = (Integer) payload.get("term");

            MortgageApplication app = mortgageService.submitApplication(userId, address, value, downPayment, term);

            // Send 200 OK with the new application details
            return ResponseEntity.ok(app);

        } catch (Exception e) {
            // If any error occurs, send a 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all mortgage applications for a specific user.
     * Listens for GET requests to "/api/mortgages/user/1", "/api/mortgages/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getApplicationsForUser(@PathVariable int userId) {
        try {
            List<MortgageApplication> applications = mortgageService.getApplicationsForUser(userId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/car-loans") // Base URL for all car loan actions
public class CarLoanApplicationController {

    @Autowired
    private CarLoanApplicationService carLoanService;

    /**
     * Endpoint to submit a new car loan application.
     * Listens for POST requests to "/api/car-loans/apply"
     */
    @PostMapping("/apply")
    public ResponseEntity<?> applyForCarLoan(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());
            int term = (Integer) payload.get("term");
            String make = (String) payload.get("make");
            String model = (String) payload.get("model");
            int year = (Integer) payload.get("year");

            CarLoanApplication app = carLoanService.submitApplication(userId, amount, term, make, model, year);

            // Send 200 OK with the new application details
            return ResponseEntity.ok(app);

        } catch (Exception e) {
            // If any error occurs, send a 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all car loan applications for a specific user.
     * Listens for GET requests to "/api/car-loans/user/1", "/api/car-loans/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getApplicationsForUser(@PathVariable int userId) {
        try {
            List<CarLoanApplication> applications = carLoanService.getApplicationsForUser(userId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/loans") // Base URL for all loan actions
public class PersonalLoanApplicationController {

    @Autowired
    private PersonalLoanApplicationService loanService;

    /**
     * Endpoint to submit a new loan application.
     * Listens for POST requests to "/api/loans/apply"
     * Expects JSON: { "userId": 1, "amount": 10000, "term": 36, "purpose": "Debt..." }
     */
    @PostMapping("/apply")
    public ResponseEntity<?> applyForLoan(@RequestBody Map<String, Object> payload) {
        try {
            // Extract data from the JSON payload
            int userId = (Integer) payload.get("userId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());
            int term = (Integer) payload.get("term");
            String purpose = (String) payload.get("purpose");

            PersonalLoanApplication app = loanService.submitApplication(userId, amount, term, purpose);

            // Send 200 OK with the new application details
            return ResponseEntity.ok(app);

        } catch (Exception e) {
            // If any error occurs, send a 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint to get all loan applications for a specific user.
     * Listens for GET requests to "/api/loans/user/1", "/api/loans/user/2", etc.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getApplicationsForUser(@PathVariable int userId) {
        try {
            List<PersonalLoanApplication> applications = loanService.getApplicationsForUser(userId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// @RestController tells Spring this class is a Controller that returns JSON
@RestController
// @RequestMapping sets the base URL for all methods in this class
// All our user URLs will start with "http://localhost:8080/api/users"
@RequestMapping("/api/users")
public class UserController {

    // Inject our "brain" (the UserService)
    @Autowired
    private UserService userService;

    /**
     * Creates the REGISTRATION endpoint.
     * Listens for POST requests to "/api/users/register"
     *
     * @RequestBody Map<String, String> payload - This grabs the JSON sent from the website
     * e.g., {"username": "user1", "password": "pw123"}
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String password = payload.get("password");

        try {
            User newUser = userService.registerUser(username, password);

            // We should not return the password!
            // Let's create a "safe" response.
            Map<String, Object> response = new HashMap<>();
            response.put("userId", newUser.getUserId());
            response.put("username", newUser.getUsername());

            // ResponseEntity.ok() sends a "200 OK" status with the data
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // ResponseEntity.badRequest() sends a "400 Bad Request" status
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Creates the LOGIN endpoint.
     * Listens for POST requests to "/api/users/login"
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String password = payload.get("password");

        try {
            User user = userService.loginUser(username, password);

            // Create a "safe" response, hiding the password
            Map<String, Object> response = new HashMap<>();
            response.put("userId", user.getUserId());
            response.put("username", user.getUsername());

            // Send 200 OK
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Send 400 Bad Request
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
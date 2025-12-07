package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Import this

import java.math.BigDecimal;
import java.util.Optional;

// @Service tells Spring that this class is a "service"
// It's where our business logic lives.
@Service
public class UserService {

    // --- Dependency Injection ---

    // @Autowired tells Spring to "inject" an instance of our
    // repositories here. We don't have to write "new UserRepository()".
    // Spring manages it for us.
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;


    // --- Business Logic Methods ---

    /**
     * Handles the logic for registering a new user.
     * It also creates a new bank account for them.
     *
     * @Transactional makes this an "all or nothing" operation.
     * If creating the account fails, the user creation will be rolled back.
     */
    @Transactional
    public User registerUser(String username, String password) throws Exception {
        // 1. Check if user already exists
        if (userRepository.findByUsername(username).isPresent()) {
            // Throwing an exception is better than returning null
            // We'll handle this later in our "Controller"
            throw new Exception("Username already exists: " + username);
        }

        // 2. Create and save the new user
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(password); // In a real app, we would HASH this password
        User savedUser = userRepository.save(newUser);

        // 3. Create a new "Checking" account for this user
        Account newAccount = new Account();
        newAccount.setUserId(savedUser.getUserId());
        newAccount.setAccountType("Checking");
        newAccount.setBalance(BigDecimal.valueOf(0.00)); // Start with $0
        accountRepository.save(newAccount);

        // 4. Return the new user
        return savedUser;
    }


    /**
     * Handles the logic for logging in a user.
     *
     * @return The User object if login is successful.
     * @throws Exception if username is not found or password doesn't match.
     */
    public User loginUser(String username, String password) throws Exception {
        // 1. Find the user by their username
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isEmpty()) {
            throw new Exception("User not found: " + username);
        }

        // 2. Check if the password matches
        User user = userOptional.get();
        if (!user.getPassword().equals(password)) {
            // Again, in a real app, we'd compare password hashes
            throw new Exception("Invalid password");
        }

        // 3. Login successful, return the user
        // We return the user object (without the password) later
        return user;
    }
}
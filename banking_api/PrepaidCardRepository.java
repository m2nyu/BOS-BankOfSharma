package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional; // <-- Make sure this is imported

@Repository
public interface PrepaidCardRepository extends JpaRepository<PrepaidCard, Integer> {

    // This one you already have
    List<PrepaidCard> findByAccountId(int accountId);

    // === THIS IS THE NEW METHOD YOU MUST ADD ===
    // It checks if a card number already exists
    Optional<PrepaidCard> findByCardNumber(String cardNumber);

}
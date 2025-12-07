package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service // Tells Spring this is our "Card" brain
public class CardService {

    // Inject our new "database tool"
    @Autowired
    private CardApplicationRepository cardApplicationRepository;

    /**
     * Handles the business logic for submitting a new card application.
     *
     * @param userId       The ID of the user applying.
     * @param cardType     The type of card (e.g., "Platinum Credit").
     * @param annualIncome The user's stated annual income.
     * @return The newly created and saved CardApplication object.
     */
    public CardApplication submitApplication(int userId, String cardType, BigDecimal annualIncome) {

        // 1. Create a new application object
        CardApplication newApplication = new CardApplication();
        newApplication.setUserId(userId);
        newApplication.setCardType(cardType);
        newApplication.setAnnualIncome(annualIncome);

        // 2. Set the initial status and date (business logic)
        newApplication.setStatus("PENDING");
        newApplication.setAppliedOn(LocalDateTime.now());

        // 3. Save the new application to the database and return it
        return cardApplicationRepository.save(newApplication);
    }

    // Later, we could add other methods here like:
    // - approveApplication(int applicationId)
    // - denyApplication(int applicationId)
    // - getApplicationStatus(int applicationId)
}
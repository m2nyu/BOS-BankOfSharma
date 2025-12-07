package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserFxHoldingRepository extends JpaRepository<UserFxHolding, Integer> {

    // Find all holdings for a specific trading account
    List<UserFxHolding> findByTradingAccountId(int tradingAccountId);

    // Find a specific holding for a user (e.g., "Do you own EUR?")
    Optional<UserFxHolding> findByTradingAccountIdAndCurrencyCode(int tradingAccountId, String currencyCode);
}
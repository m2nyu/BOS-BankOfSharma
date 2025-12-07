package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserMutualFundHoldingRepository extends JpaRepository<UserMutualFundHolding, Integer> {

    // Find all holdings for a specific trading account
    List<UserMutualFundHolding> findByTradingAccountId(int tradingAccountId);

    // Find a specific holding for a user (e.g., "Do you own Fund #5?")
    Optional<UserMutualFundHolding> findByTradingAccountIdAndFundId(int tradingAccountId, int fundId);
}
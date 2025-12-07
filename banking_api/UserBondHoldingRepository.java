package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserBondHoldingRepository extends JpaRepository<UserBondHolding, Integer> {

    // Find all holdings for a specific trading account
    List<UserBondHolding> findByTradingAccountId(int tradingAccountId);

    // Find a specific holding for a user (e.g., "Do you own Bond #5?")
    Optional<UserBondHolding> findByTradingAccountIdAndBondId(int tradingAccountId, int bondId);
}
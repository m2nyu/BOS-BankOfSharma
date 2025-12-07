package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MutualFundRepository extends JpaRepository<MutualFund, Integer> {

    // This will help us find a fund by its stock market symbol
    Optional<MutualFund> findByTickerSymbol(String tickerSymbol);

}
package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BondRepository extends JpaRepository<Bond, Integer> {

    // This will help us find a bond by its stock market symbol
    Optional<Bond> findByTickerSymbol(String tickerSymbol);

}
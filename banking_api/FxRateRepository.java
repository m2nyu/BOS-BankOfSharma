package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FxRateRepository extends JpaRepository<FxRate, Integer> {

    // This will help us find a currency by its code, e.g., "EUR"
    Optional<FxRate> findByCurrencyCode(String currencyCode);

}
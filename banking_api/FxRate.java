package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fx_rates") // Binds it to our 'fx_rates' table
public class FxRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rateId;

    @Column(name = "currency_code", unique = true, nullable = false)
    private String currencyCode; // "EUR", "JPY"

    @Column(name = "currency_name", nullable = false)
    private String currencyName; // "Euro", "Japanese Yen"

    @Column(name = "rate_to_usd", nullable = false)
    private BigDecimal rateToUsd; // Price of 1 unit in USD

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    // --- Getters and Setters ---

    public int getRateId() {
        return rateId;
    }

    public void setRateId(int rateId) {
        this.rateId = rateId;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public void setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public BigDecimal getRateToUsd() {
        return rateToUsd;
    }

    public void setRateToUsd(BigDecimal rateToUsd) {
        this.rateToUsd = rateToUsd;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
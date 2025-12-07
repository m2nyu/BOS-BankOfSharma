package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_fx_holdings") // Binds it to our 'user_fx_holdings' table
public class UserFxHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int holdingId;

    @Column(name = "trading_account_id")
    private int tradingAccountId;

    @Column(name = "currency_code")
    private String currencyCode; // "EUR", "JPY"

    @Column(name = "units_held")
    private BigDecimal unitsHeld; // How many units they own

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    // --- Getters and Setters ---

    public int getHoldingId() {
        return holdingId;
    }

    public void setHoldingId(int holdingId) {
        this.holdingId = holdingId;
    }

    public int getTradingAccountId() {
        return tradingAccountId;
    }

    public void setTradingAccountId(int tradingAccountId) {
        this.tradingAccountId = tradingAccountId;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public BigDecimal getUnitsHeld() {
        return unitsHeld;
    }

    public void setUnitsHeld(BigDecimal unitsHeld) {
        this.unitsHeld = unitsHeld;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_mutual_fund_holdings") // Binds it to our 'user_mutual_fund_holdings' table
public class UserMutualFundHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int holdingId;

    @Column(name = "trading_account_id")
    private int tradingAccountId;

    @Column(name = "fund_id")
    private int fundId;

    @Column(name = "units_held")
    private BigDecimal unitsHeld;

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

    public int getFundId() {
        return fundId;
    }

    public void setFundId(int fundId) {
        this.fundId = fundId;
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
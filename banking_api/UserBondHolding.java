package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_bond_holdings") // Binds it to our 'user_bond_holdings' table
public class UserBondHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int holdingId;

    @Column(name = "trading_account_id")
    private int tradingAccountId;

    @Column(name = "bond_id")
    private int bondId;

    @Column(name = "units_held")
    private int unitsHeld; // How many units they own

    @Column(name = "purchase_date")
    private LocalDateTime purchaseDate;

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

    public int getBondId() {
        return bondId;
    }

    public void setBondId(int bondId) {
        this.bondId = bondId;
    }

    public int getUnitsHeld() {
        return unitsHeld;
    }

    public void setUnitsHeld(int unitsHeld) {
        this.unitsHeld = unitsHeld;
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDateTime purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
}
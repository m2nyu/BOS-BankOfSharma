package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "share_trading_accounts") // Binds it to our 'share_trading_accounts' table
public class ShareTradingAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int tradingAccountId;

    @Column(name = "account_id")
    private int accountId;

    @Column(name = "trading_account_number")
    private String tradingAccountNumber;

    @Column(name = "cash_balance")
    private BigDecimal cashBalance;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // --- Getters and Setters ---

    public int getTradingAccountId() {
        return tradingAccountId;
    }

    public void setTradingAccountId(int tradingAccountId) {
        this.tradingAccountId = tradingAccountId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getTradingAccountNumber() {
        return tradingAccountNumber;
    }

    public void setTradingAccountNumber(String tradingAccountNumber) {
        this.tradingAccountNumber = tradingAccountNumber;
    }

    public BigDecimal getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(BigDecimal cashBalance) {
        this.cashBalance = cashBalance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
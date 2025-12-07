package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bonds") // Binds it to our 'bonds' table
public class Bond {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bondId;

    @Column(name = "bond_name")
    private String bondName;

    @Column(name = "ticker_symbol")
    private String tickerSymbol;

    @Column(name = "face_value")
    private BigDecimal faceValue; // Price

    @Column(name = "coupon_rate")
    private BigDecimal couponRate; // Interest rate

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    @Column(name = "category")
    private String category;

    // --- Getters and Setters ---

    public int getBondId() {
        return bondId;
    }

    public void setBondId(int bondId) {
        this.bondId = bondId;
    }

    public String getBondName() {
        return bondName;
    }

    public void setBondName(String bondName) {
        this.bondName = bondName;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public BigDecimal getFaceValue() {
        return faceValue;
    }

    public void setFaceValue(BigDecimal faceValue) {
        this.faceValue = faceValue;
    }

    public BigDecimal getCouponRate() {
        return couponRate;
    }

    public void setCouponRate(BigDecimal couponRate) {
        this.couponRate = couponRate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
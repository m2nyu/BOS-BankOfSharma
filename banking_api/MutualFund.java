package com.abhimanyu.banking_api;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "mutual_funds") // Binds it to our 'mutual_funds' table
public class MutualFund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int fundId;

    @Column(name = "fund_name")
    private String fundName;

    @Column(name = "ticker_symbol")
    private String tickerSymbol;

    @Column(name = "nav")
    private BigDecimal nav; // Net Asset Value (price)

    @Column(name = "category")
    private String category;

    // --- Getters and Setters ---

    public int getFundId() {
        return fundId;
    }

    public void setFundId(int fundId) {
        this.fundId = fundId;
    }

    public String getFundName() {
        return fundName;
    }

    public void setFundName(String fundName) {
        this.fundName = fundName;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public BigDecimal getNav() {
        return nav;
    }

    public void setNav(BigDecimal nav) {
        this.nav = nav;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
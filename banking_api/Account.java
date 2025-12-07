// Account.java
package com.abhimanyu.banking_api; // Make sure this package name matches yours

import jakarta.persistence.*; 
import java.math.BigDecimal; // Use BigDecimal for money, it's safer than double

@Entity // Tells Spring this is an entity
@Table(name = "accounts") // Maps to the "accounts" table
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private int accountId;

    @Column(name = "user_id") // This just stores the ID of the user
    private int userId;

    @Column(name = "account_type")
    private String accountType;

    @Column(name = "balance")
    private BigDecimal balance; // Use BigDecimal for currency

    // --- Getters and Setters ---
    // (Generate these just like you did for the User class)

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
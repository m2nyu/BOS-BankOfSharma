// User.java
package com.abhimanyu.banking_api; // Make sure this package name matches yours

import jakarta.persistence.*; // Imports @Entity, @Table, @Id, etc.

@Entity // Tells Spring this is a database entity
@Table(name = "users") // Maps this class to the "users" table
public class User {

    @Id // Marks this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tells Spring the DB auto-generates this (SERIAL)
    @Column(name = "user_id") // Maps this field to the "user_id" column
    private int userId;

    @Column(name = "username") // Maps to the "username" column
    private String username;

    @Column(name = "password") // Maps to the "password" column
    private String password;

    // --- Getters and Setters ---
    // Spring needs these to access the private fields.
    // (You can auto-generate these in IntelliJ: Right-click -> Generate -> Getters and Setters)

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
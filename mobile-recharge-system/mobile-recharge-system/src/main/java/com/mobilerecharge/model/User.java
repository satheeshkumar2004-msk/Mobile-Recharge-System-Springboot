package com.mobilerecharge.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * User Entity — same fields as original User.java
 * Replaced file-based storage with JPA/database persistence.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(name = "user_id", unique = true, nullable = false)
    private String userId;

    @NotBlank(message = "Name is required")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(message = "Phone number is required")
    @Column(name = "phone_number", unique = true, nullable = false)
    private String phoneNumber;

    @Min(value = 0, message = "Balance cannot be negative")
    @Column(name = "balance", nullable = false)
    private double balance;

    // Default constructor required by JPA
    public User() {}

    public User(String userId, String name, String phoneNumber, double balance) {
        this.userId = userId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    // --- Getters & Setters (same as original) ---

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return String.format("User[ID: %s, Name: %s, Phone: %s, Balance: $%.2f]",
                userId, name, phoneNumber, balance);
    }
}

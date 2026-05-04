package com.mobilerecharge.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Recharge Entity — same fields as original Recharge.java
 * Replaced file-based storage with JPA/database persistence.
 */
@Entity
@Table(name = "recharges")
public class Recharge {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Id
    @Column(name = "transaction_id", unique = true, nullable = false)
    private String transactionId;

    @NotBlank(message = "Phone number is required")
    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @Min(value = 1, message = "Recharge amount must be at least 1")
    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "timestamp", nullable = false)
    private String timestamp;

    // Default constructor required by JPA
    public Recharge() {}

    // Same constructor as original — auto-generates timestamp
    public Recharge(String transactionId, String phoneNumber, double amount) {
        this.transactionId = transactionId;
        this.phoneNumber = phoneNumber;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(FORMATTER);
    }

    // Constructor with explicit timestamp (same as original)
    public Recharge(String transactionId, String phoneNumber, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.phoneNumber = phoneNumber;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    // --- Getters (same as original — Recharge is immutable after creation) ---

    public String getTransactionId() {
        return transactionId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("Recharge[TXN: %s, Phone: %s, Amount: $%.2f, Date: %s]",
                transactionId, phoneNumber, amount, timestamp);
    }
}

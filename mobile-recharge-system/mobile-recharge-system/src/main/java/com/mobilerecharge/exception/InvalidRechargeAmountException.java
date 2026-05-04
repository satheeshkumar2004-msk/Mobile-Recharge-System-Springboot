package com.mobilerecharge.exception;

/**
 * Thrown when a recharge amount is invalid (zero or negative).
 * Adds proper validation that original had only partially (via Scanner).
 */
public class InvalidRechargeAmountException extends RuntimeException {
    public InvalidRechargeAmountException(double amount) {
        super("Invalid recharge amount: " + amount + ". Amount must be greater than 0.");
    }
}

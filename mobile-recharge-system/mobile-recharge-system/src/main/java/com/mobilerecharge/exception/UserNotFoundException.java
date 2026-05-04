package com.mobilerecharge.exception;

/**
 * Thrown when a user is not found by phone number or user ID.
 * Replaces: System.out.println("Error: User not found.")
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String identifier) {
        super("User not found for: " + identifier);
    }
}

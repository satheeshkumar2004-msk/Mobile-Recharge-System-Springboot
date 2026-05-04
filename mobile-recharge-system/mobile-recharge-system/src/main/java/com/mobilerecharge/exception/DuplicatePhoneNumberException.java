package com.mobilerecharge.exception;

/**
 * Thrown when a phone number is already registered.
 * Replaces: System.out.println("Error: Phone number already exists.")
 */
public class DuplicatePhoneNumberException extends RuntimeException {
    public DuplicatePhoneNumberException(String phoneNumber) {
        super("Phone number already exists: " + phoneNumber);
    }
}

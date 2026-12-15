package com.studenttracker.exception;

/**
 * Checked exception thrown when user input fails business validation
 * (e.g., invalid phone format, empty name, invalid email).
 */
public class ValidationException extends Exception {
    private final String fieldName;

    public ValidationException(String fieldName, String message) {
        super(String.format("Validation error on [%s]: %s", fieldName, message));
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}

package com.studenttracker.exception;

/**
 * Checked exception wrapping low-level SQLException and database connectivity/query failures.
 * Demonstrates exception wrapping and propagation.
 */
public class DatabaseOperationException extends Exception {
    public DatabaseOperationException(String message) {
        super(message);
    }

    public DatabaseOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}

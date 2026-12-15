package com.studenttracker.exception;

/**
 * Base custom unchecked exception for the Student Performance Tracker application.
 */
public class StudentTrackerException extends RuntimeException {
    public StudentTrackerException(String message) {
        super(message);
    }

    public StudentTrackerException(String message, Throwable cause) {
        super(message, cause);
    }
}

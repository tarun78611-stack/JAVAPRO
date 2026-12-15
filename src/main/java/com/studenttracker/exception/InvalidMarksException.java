package com.studenttracker.exception;

/**
 * Checked exception thrown when marks entered violate domain rules
 * (e.g., negative score, or score exceeding maximum marks).
 */
public class InvalidMarksException extends Exception {
    private final double attemptedMarks;
    private final double maxAllowed;

    public InvalidMarksException(String message, double attemptedMarks, double maxAllowed) {
        super(message);
        this.attemptedMarks = attemptedMarks;
        this.maxAllowed = maxAllowed;
    }

    public double getAttemptedMarks() {
        return attemptedMarks;
    }

    public double getMaxAllowed() {
        return maxAllowed;
    }
}

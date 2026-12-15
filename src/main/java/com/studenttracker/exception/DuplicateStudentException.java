package com.studenttracker.exception;

/**
 * Checked exception thrown when attempting to insert a student with an already existing roll number.
 */
public class DuplicateStudentException extends Exception {
    private final String rollNumber;

    public DuplicateStudentException(String rollNumber) {
        super("A student with Roll Number '" + rollNumber + "' already exists.");
        this.rollNumber = rollNumber;
    }

    public String getRollNumber() {
        return rollNumber;
    }
}

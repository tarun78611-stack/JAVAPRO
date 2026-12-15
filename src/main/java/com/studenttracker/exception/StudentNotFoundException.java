package com.studenttracker.exception;

/**
 * Checked exception thrown when a requested student is not found in database or collections.
 */
public class StudentNotFoundException extends Exception {
    private final String searchKey;

    public StudentNotFoundException(String searchKey) {
        super("Student not found with identifier: " + searchKey);
        this.searchKey = searchKey;
    }

    public StudentNotFoundException(String message, String searchKey) {
        super(message);
        this.searchKey = searchKey;
    }

    public String getSearchKey() {
        return searchKey;
    }
}

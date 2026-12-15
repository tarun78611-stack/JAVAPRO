package com.studenttracker.model;

import java.io.Serializable;

/**
 * Abstract class representing a Person.
 * Demonstrates:
 * 1. Abstraction (cannot be instantiated directly)
 * 2. Encapsulation (private/protected attributes with getters & setters)
 * 3. Inheritance (base class for Student, Faculty, User)
 * 4. 'this' keyword usage for field qualification and constructor delegation
 */
public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String fullName;
    protected String email;
    protected String phoneNumber;

    // Default constructor
    public Person() {
        this("Unknown", "unknown@domain.com", "0000000000");
    }

    // Parameterized constructor demonstrating 'this' keyword
    public Person(String fullName, String email, String phoneNumber) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Abstract method to be overridden by subclasses (Polymorphism)
    public abstract String getRoleDescription();

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | Email: %s | Phone: %s", fullName, email, phoneNumber);
    }
}

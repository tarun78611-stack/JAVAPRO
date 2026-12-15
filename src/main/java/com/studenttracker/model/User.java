package com.studenttracker.model;

/**
 * User model representing an operator / administrator of the application.
 */
public class User extends Person {
    private static final long serialVersionUID = 1L;

    private int userId;
    private String username;
    private String role; // "ADMIN", "FACULTY", "MENTOR"

    public User(int userId, String username, String fullName, String email, String phone, String role) {
        super(fullName, email, phone);
        this.userId = userId;
        this.username = username;
        this.role = role;
    }

    @Override
    public String getRoleDescription() {
        return "System Operator with Role: " + role;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}

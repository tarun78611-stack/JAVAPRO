package com.studenttracker.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Subject model representing an academic course/subject.
 * Demonstrates encapsulation, validation, and Collections equality contract.
 */
public class Subject implements Serializable {
    private static final long serialVersionUID = 1L;

    private int subjectId;
    private String subjectCode;
    private String subjectName;
    private double maxMarks;
    private double passMarks;
    private int credits;

    public Subject() {
        this.maxMarks = 100.0;
        this.passMarks = 40.0;
        this.credits = 3;
    }

    public Subject(int subjectId, String subjectCode, String subjectName, double maxMarks, double passMarks, int credits) {
        this.subjectId = subjectId;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.maxMarks = maxMarks;
        this.passMarks = passMarks;
        this.credits = credits;
    }

    public Subject(String subjectCode, String subjectName, double maxMarks, double passMarks, int credits) {
        this(0, subjectCode, subjectName, maxMarks, passMarks, credits);
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public double getMaxMarks() {
        return maxMarks;
    }

    public void setMaxMarks(double maxMarks) {
        this.maxMarks = maxMarks;
    }

    public double getPassMarks() {
        return passMarks;
    }

    public void setPassMarks(double passMarks) {
        this.passMarks = passMarks;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subject)) return false;
        Subject subject = (Subject) o;
        return Objects.equals(subjectCode, subject.subjectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjectCode);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Credits: %d, Max: %.1f, Pass: %.1f)", 
                subjectCode, subjectName, credits, maxMarks, passMarks);
    }
}

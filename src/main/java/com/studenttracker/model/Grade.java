package com.studenttracker.model;

/**
 * Grade enumeration demonstrating enum types, fields, constructors, 
 * methods, and configurable grading criteria according to academic standards.
 */
public enum Grade {
    A_PLUS("A+", 90.0, 100.0, 10.0, "Outstanding"),
    A("A", 80.0, 89.99, 9.0, "Excellent"),
    B_PLUS("B+", 70.0, 79.99, 8.0, "Very Good"),
    B("B", 60.0, 69.99, 7.0, "Good"),
    C("C", 50.0, 59.99, 6.0, "Average"),
    D("D", 40.0, 49.99, 5.0, "Pass"),
    F("F", 0.0, 39.99, 0.0, "Fail");

    private final String label;
    private final double minPercentage;
    private final double maxPercentage;
    private final double gradePoint;
    private final String description;

    Grade(String label, double minPercentage, double maxPercentage, double gradePoint, String description) {
        this.label = label;
        this.minPercentage = minPercentage;
        this.maxPercentage = maxPercentage;
        this.gradePoint = gradePoint;
        this.description = description;
    }

    public String getLabel() {
        return label;
    }

    public double getMinPercentage() {
        return minPercentage;
    }

    public double getMaxPercentage() {
        return maxPercentage;
    }

    public double getGradePoint() {
        return gradePoint;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines the appropriate grade based on scored percentage.
     */
    public static Grade fromPercentage(double percentage) {
        for (Grade g : values()) {
            if (percentage >= g.minPercentage && percentage <= g.maxPercentage + 0.001) {
                return g;
            }
        }
        return (percentage > 100.0) ? A_PLUS : F;
    }
}

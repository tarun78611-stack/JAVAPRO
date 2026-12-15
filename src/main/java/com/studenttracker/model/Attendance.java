package com.studenttracker.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Attendance model tracking classes attended vs total conducted classes.
 */
public class Attendance implements Serializable {
    private static final long serialVersionUID = 1L;

    private int attendanceId;
    private int studentId;
    private int totalClasses;
    private int attendedClasses;
    private double attendancePercentage;
    private LocalDateTime lastUpdated;

    public Attendance() {
        this.totalClasses = 0;
        this.attendedClasses = 0;
        this.attendancePercentage = 0.0;
        this.lastUpdated = LocalDateTime.now();
    }

    public Attendance(int attendanceId, int studentId, int totalClasses, int attendedClasses) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        recalculatePercentage();
        this.lastUpdated = LocalDateTime.now();
    }

    public Attendance(int studentId, int totalClasses, int attendedClasses) {
        this(0, studentId, totalClasses, attendedClasses);
    }

    public void recalculatePercentage() {
        if (totalClasses <= 0) {
            this.attendancePercentage = 0.0;
        } else {
            this.attendancePercentage = Math.round(((double) attendedClasses / totalClasses) * 10000.0) / 100.0;
        }
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(int totalClasses) {
        this.totalClasses = totalClasses;
        recalculatePercentage();
    }

    public int getAttendedClasses() {
        return attendedClasses;
    }

    public void setAttendedClasses(int attendedClasses) {
        this.attendedClasses = attendedClasses;
        recalculatePercentage();
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public boolean isEligible(double threshold) {
        return this.attendancePercentage >= threshold;
    }

    @Override
    public String toString() {
        return String.format("Attendance: %d/%d (%.2f%%)", attendedClasses, totalClasses, attendancePercentage);
    }
}

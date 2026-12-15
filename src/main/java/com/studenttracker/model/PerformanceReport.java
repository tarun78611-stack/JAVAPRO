package com.studenttracker.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Comprehensive performance report model synthesizing student information,
 * subject-wise marks, overall totals, percentage, grade, attendance, and rank.
 */
public class PerformanceReport implements Serializable, Comparable<PerformanceReport> {
    private static final long serialVersionUID = 1L;

    private Student student;
    private List<Marks> marksList;
    private Attendance attendance;
    private double totalMarksObtained;
    private double maxPossibleMarks;
    private double overallPercentage;
    private Grade overallGrade;
    private boolean passedAllSubjects;
    private int classRank;

    public PerformanceReport(Student student) {
        this.student = student;
        this.marksList = new ArrayList<>();
        this.attendance = new Attendance(student.getStudentId(), 0, 0);
        this.totalMarksObtained = 0.0;
        this.maxPossibleMarks = 0.0;
        this.overallPercentage = 0.0;
        this.overallGrade = Grade.F;
        this.passedAllSubjects = false;
        this.classRank = 0;
    }

    public void recalculate() {
        this.totalMarksObtained = 0.0;
        this.maxPossibleMarks = 0.0;
        this.passedAllSubjects = !marksList.isEmpty();

        for (Marks m : marksList) {
            this.totalMarksObtained += m.getMarksObtained();
            this.maxPossibleMarks += m.getMaxMarks();
            if (!m.isPassed()) {
                this.passedAllSubjects = false;
            }
        }

        if (this.maxPossibleMarks > 0) {
            this.overallPercentage = Math.round((this.totalMarksObtained / this.maxPossibleMarks) * 10000.0) / 100.0;
        } else {
            this.overallPercentage = 0.0;
        }

        this.overallGrade = Grade.fromPercentage(this.overallPercentage);
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public List<Marks> getMarksList() {
        return Collections.unmodifiableList(marksList);
    }

    public void setMarksList(List<Marks> marksList) {
        this.marksList = new ArrayList<>(marksList);
        recalculate();
    }

    public void addMarks(Marks marks) {
        this.marksList.add(marks);
        recalculate();
    }

    public Attendance getAttendance() {
        return attendance;
    }

    public void setAttendance(Attendance attendance) {
        this.attendance = attendance;
    }

    public double getTotalMarksObtained() {
        return totalMarksObtained;
    }

    public double getMaxPossibleMarks() {
        return maxPossibleMarks;
    }

    public double getOverallPercentage() {
        return overallPercentage;
    }

    public Grade getOverallGrade() {
        return overallGrade;
    }

    public boolean isPassedAllSubjects() {
        return passedAllSubjects;
    }

    public int getClassRank() {
        return classRank;
    }

    public void setClassRank(int classRank) {
        this.classRank = classRank;
    }

    /**
     * Natural ranking: descending by overall percentage.
     */
    @Override
    public int compareTo(PerformanceReport other) {
        if (other == null) return -1;
        // Descending order of percentage
        return Double.compare(other.overallPercentage, this.overallPercentage);
    }
}

package com.studenttracker.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Marks model representing the academic score of a student in a specific subject.
 */
public class Marks implements Serializable {
    private static final long serialVersionUID = 1L;

    private int markId;
    private int studentId;
    private int subjectId;
    private double marksObtained;
    private String grade;
    private LocalDate examDate;

    // Transient or joined attributes for UI representation
    private String subjectCode;
    private String subjectName;
    private double maxMarks = 100.0;
    private double passMarks = 40.0;

    public Marks() {
        this.examDate = LocalDate.now();
    }

    public Marks(int markId, int studentId, int subjectId, double marksObtained, String grade, LocalDate examDate) {
        this.markId = markId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.marksObtained = marksObtained;
        this.grade = grade;
        this.examDate = (examDate != null) ? examDate : LocalDate.now();
    }

    public Marks(int studentId, int subjectId, double marksObtained, String grade) {
        this(0, studentId, subjectId, marksObtained, grade, LocalDate.now());
    }

    public int getMarkId() {
        return markId;
    }

    public void setMarkId(int markId) {
        this.markId = markId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public double getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(double marksObtained) {
        this.marksObtained = marksObtained;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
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

    public boolean isPassed() {
        return marksObtained >= passMarks;
    }

    @Override
    public String toString() {
        return String.format("Marks [Sub: %s, Score: %.2f/%.2f, Grade: %s, Status: %s]",
                subjectCode != null ? subjectCode : ("ID:" + subjectId),
                marksObtained, maxMarks, grade, isPassed() ? "PASS" : "FAIL");
    }
}

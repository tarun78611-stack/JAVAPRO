package com.studenttracker.model;

import java.util.Objects;

/**
 * Concrete Student model extending Person.
 * Demonstrates:
 * 1. Inheritance (extends Person)
 * 2. Polymorphism and Method Overriding (getRoleDescription(), toString())
 * 3. Static variable and static method (total student instance counter)
 * 4. Comparable interface implementation for natural ordering (by Roll Number)
 * 5. equals() and hashCode() contract for Collections (HashSet, HashMap)
 */
public class Student extends Person implements Comparable<Student> {
    private static final long serialVersionUID = 1L;

    // Static counter tracking number of Student objects created in memory
    private static int studentInstanceCounter = 0;

    private int studentId;
    private String rollNumber;
    private String course;
    private int semester;
    private String section;

    public Student() {
        super();
        this.studentId = 0;
        this.rollNumber = "";
        this.course = "B.E. CSE";
        this.semester = 3;
        this.section = "A";
        incrementInstanceCount();
    }

    public Student(int studentId, String rollNumber, String fullName, String email, 
                   String phoneNumber, String course, int semester, String section) {
        super(fullName, email, phoneNumber); // Calling superclass constructor
        this.studentId = studentId;
        this.rollNumber = rollNumber;
        this.course = course;
        this.semester = semester;
        this.section = section;
        incrementInstanceCount();
    }

    public Student(String rollNumber, String fullName, String email, 
                   String phoneNumber, String course, int semester, String section) {
        this(0, rollNumber, fullName, email, phoneNumber, course, semester, section);
    }

    private static synchronized void incrementInstanceCount() {
        studentInstanceCounter++;
    }

    public static int getStudentInstanceCounter() {
        return studentInstanceCounter;
    }

    @Override
    public String getRoleDescription() {
        return "Student enrolled in " + course + " (Semester " + semester + ", Section " + section + ")";
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    /**
     * Comparable implementation: natural ordering by Roll Number.
     */
    @Override
    public int compareTo(Student other) {
        if (other == null) return 1;
        return this.rollNumber.compareToIgnoreCase(other.rollNumber);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(rollNumber, student.rollNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNumber);
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] Roll: %s | %s | %s | Sem: %d | Sec: %s",
                studentId, rollNumber, fullName, course, semester, section);
    }
}

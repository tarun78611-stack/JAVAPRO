package com.studenttracker.menu;

import com.studenttracker.exception.InvalidMarksException;
import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.model.Marks;
import com.studenttracker.model.Student;
import com.studenttracker.model.Subject;
import com.studenttracker.service.MarksService;
import com.studenttracker.service.StudentService;
import com.studenttracker.service.SubjectService;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.InputValidator;

import java.util.List;

/**
 * Console Menu for Marks Management (Score entry, grade calculation, and reviews).
 */
public class MarksMenu {

    private final MarksService marksService;
    private final StudentService studentService;
    private final SubjectService subjectService;

    public MarksMenu(MarksService marksService, StudentService studentService, SubjectService subjectService) {
        this.marksService = marksService;
        this.studentService = studentService;
        this.subjectService = subjectService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("           MARKS MANAGEMENT MENU          ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Enter / Update Student Marks");
            System.out.println(" 2. View Marks for a Student");
            System.out.println(" 3. Remove Student Subject Score");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 3);
            switch (choice) {
                case 1:
                    handleEnterMarks();
                    break;
                case 2:
                    handleViewMarks();
                    break;
                case 3:
                    handleRemoveMarks();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleEnterMarks() {
        System.out.println("\n--- Enter / Update Marks ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        String code = InputValidator.readString("Enter Subject Code");

        try {
            Student student = studentService.getStudentByRollNumber(roll);
            Subject subject = subjectService.getSubjectByCode(code);
            if (subject == null) {
                System.out.println("[Error] Subject not found: " + code);
                InputValidator.pressEnterToContinue();
                return;
            }

            System.out.printf("Student: %s | Subject: %s (Max: %.1f)%n",
                    student.getFullName(), subject.getSubjectName(), subject.getMaxMarks());

            double score = InputValidator.readDouble("Enter Marks Obtained");

            marksService.recordMarks(student.getStudentId(), subject.getSubjectId(), score);
            System.out.println("\n[Success] Marks saved and Grade dynamically calculated!");
        } catch (StudentNotFoundException e) {
            System.out.println("\n[Error] " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("\n[Invalid Score Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewMarks() {
        System.out.println("\n--- View Student Marks ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            List<Marks> marks = marksService.getMarksForStudent(student.getStudentId());

            System.out.printf("Marks record for: %s (Roll: %s)%n", student.getFullName(), student.getRollNumber());
            ConsoleTable table = new ConsoleTable("Subject Code", "Subject Name", "Max Marks", "Marks Scored", "Grade", "Status");
            for (Marks m : marks) {
                table.addRow(
                        m.getSubjectCode(),
                        m.getSubjectName(),
                        String.format("%.1f", m.getMaxMarks()),
                        String.format("%.2f", m.getMarksObtained()),
                        m.getGrade(),
                        m.isPassed() ? "PASS" : "FAIL"
                );
            }
            table.print();
        } catch (StudentNotFoundException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleRemoveMarks() {
        System.out.println("\n--- Remove Marks Entry ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        String code = InputValidator.readString("Enter Subject Code");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            Subject subject = subjectService.getSubjectByCode(code);
            if (subject != null) {
                marksService.removeMarks(student.getStudentId(), subject.getSubjectId());
                System.out.println("[Success] Marks entry removed.");
            }
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }
}

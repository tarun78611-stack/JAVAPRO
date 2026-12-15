package com.studenttracker.menu;

import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.model.Student;
import com.studenttracker.model.Subject;
import com.studenttracker.service.StudentService;
import com.studenttracker.service.SubjectService;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.InputValidator;

import java.util.List;

/**
 * Console Menu for Subject Management and Student Enrollment.
 */
public class SubjectMenu {

    private final SubjectService subjectService;
    private final StudentService studentService;

    public SubjectMenu(SubjectService subjectService, StudentService studentService) {
        this.subjectService = subjectService;
        this.studentService = studentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("          SUBJECT MANAGEMENT MENU         ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Add New Subject");
            System.out.println(" 2. View All Subjects");
            System.out.println(" 3. Update Subject Details");
            System.out.println(" 4. Delete Subject");
            System.out.println(" 5. Assign Subject to Student");
            System.out.println(" 6. View Assigned Subjects for a Student");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 6);
            switch (choice) {
                case 1:
                    handleAddSubject();
                    break;
                case 2:
                    handleViewAllSubjects();
                    break;
                case 3:
                    handleUpdateSubject();
                    break;
                case 4:
                    handleDeleteSubject();
                    break;
                case 5:
                    handleAssignSubject();
                    break;
                case 6:
                    handleViewStudentSubjects();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleAddSubject() {
        System.out.println("\n--- Add Subject ---");
        String code = InputValidator.readString("Enter Subject Code (e.g. 25CSE0202)");
        String name = InputValidator.readString("Enter Subject Name");
        double maxMarks = InputValidator.readDoubleRange("Enter Max Marks (e.g. 100)", 1.0, 1000.0);
        double passMarks = InputValidator.readDoubleRange("Enter Passing Marks (e.g. 40)", 0.0, maxMarks);
        int credits = InputValidator.readIntRange("Enter Credits (1-6)", 1, 6);

        try {
            Subject sub = subjectService.registerSubject(code, name, maxMarks, passMarks, credits);
            System.out.println("\n[Success] Subject registered with ID: " + sub.getSubjectId());
        } catch (Exception e) {
            System.out.println("\n[Error] Failed to add subject: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewAllSubjects() {
        System.out.println("\n--- All Configured Subjects ---");
        try {
            List<Subject> subjects = subjectService.getAllSubjects();
            displaySubjectsTable(subjects);
        } catch (Exception e) {
            System.out.println("[Error] Failed to fetch subjects: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleUpdateSubject() {
        System.out.println("\n--- Update Subject ---");
        String code = InputValidator.readString("Enter Subject Code to edit");
        try {
            Subject subject = subjectService.getSubjectByCode(code);
            if (subject == null) {
                System.out.println("[Error] No subject found with code: " + code);
                InputValidator.pressEnterToContinue();
                return;
            }

            String name = InputValidator.readOptionalString("New Subject Name", subject.getSubjectName());
            double maxMarks = InputValidator.readDoubleRange("New Max Marks", 1.0, 1000.0);
            double passMarks = InputValidator.readDoubleRange("New Passing Marks", 0.0, maxMarks);
            int credits = InputValidator.readIntRange("New Credits", 1, 6);

            subject.setSubjectName(name);
            subject.setMaxMarks(maxMarks);
            subject.setPassMarks(passMarks);
            subject.setCredits(credits);

            subjectService.updateSubject(subject);
            System.out.println("\n[Success] Subject updated successfully.");
        } catch (Exception e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleDeleteSubject() {
        System.out.println("\n--- Delete Subject ---");
        String code = InputValidator.readString("Enter Subject Code to delete");
        try {
            Subject subject = subjectService.getSubjectByCode(code);
            if (subject == null) {
                System.out.println("[Error] Subject code not found: " + code);
                InputValidator.pressEnterToContinue();
                return;
            }

            boolean confirm = InputValidator.readConfirmation("Are you sure you want to delete subject " + subject.getSubjectName() + "?");
            if (confirm) {
                subjectService.deleteSubject(subject.getSubjectId());
                System.out.println("\n[Success] Subject deleted.");
            }
        } catch (Exception e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleAssignSubject() {
        System.out.println("\n--- Assign Subject to Student ---");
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

            subjectService.assignSubjectToStudent(student.getStudentId(), subject.getSubjectId());
            System.out.printf("[Success] Assigned '%s' to student '%s' (Roll: %s)%n",
                    subject.getSubjectName(), student.getFullName(), student.getRollNumber());
        } catch (StudentNotFoundException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[Error] Assignment failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewStudentSubjects() {
        System.out.println("\n--- View Assigned Subjects for Student ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            List<Subject> subjects = subjectService.getSubjectsForStudent(student.getStudentId());
            System.out.println("Subjects assigned to " + student.getFullName() + ":");
            displaySubjectsTable(subjects);
        } catch (StudentNotFoundException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void displaySubjectsTable(List<Subject> subjects) {
        ConsoleTable table = new ConsoleTable("ID", "Subject Code", "Subject Name", "Max Marks", "Pass Marks", "Credits");
        for (Subject s : subjects) {
            table.addRow(
                    String.valueOf(s.getSubjectId()),
                    s.getSubjectCode(),
                    s.getSubjectName(),
                    String.format("%.1f", s.getMaxMarks()),
                    String.format("%.1f", s.getPassMarks()),
                    String.valueOf(s.getCredits())
            );
        }
        table.print();
    }
}

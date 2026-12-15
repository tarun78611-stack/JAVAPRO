package com.studenttracker.menu;

import com.studenttracker.exception.DuplicateStudentException;
import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.exception.ValidationException;
import com.studenttracker.model.Student;
import com.studenttracker.service.StudentService;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.InputValidator;

import java.util.List;

/**
 * Console Menu for Student Management CRUD operations.
 */
public class StudentMenu {

    private final StudentService studentService;

    public StudentMenu(StudentService studentService) {
        this.studentService = studentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("          STUDENT MANAGEMENT MENU         ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Add New Student");
            System.out.println(" 2. View All Students");
            System.out.println(" 3. Search Student by ID, Roll or Name");
            System.out.println(" 4. Update Student Information");
            System.out.println(" 5. Delete Student Record");
            System.out.println(" 6. View Total Student Instances Created (Static Demo)");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 6);
            switch (choice) {
                case 1:
                    handleAddStudent();
                    break;
                case 2:
                    handleViewAllStudents();
                    break;
                case 3:
                    handleSearchStudent();
                    break;
                case 4:
                    handleUpdateStudent();
                    break;
                case 5:
                    handleDeleteStudent();
                    break;
                case 6:
                    System.out.println("\nTotal Student Object instances created in memory: " 
                            + Student.getStudentInstanceCounter());
                    InputValidator.pressEnterToContinue();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleAddStudent() {
        System.out.println("\n--- Add New Student ---");
        String roll = InputValidator.readString("Enter Roll Number (e.g. 2310990010)");
        String name = InputValidator.readString("Enter Full Name");
        String email = InputValidator.readString("Enter Email");
        String phone = InputValidator.readString("Enter Phone Number");
        String course = InputValidator.readOptionalString("Enter Course", "B.E. CSE");
        int sem = InputValidator.readIntRange("Enter Semester (1-12)", 1, 12);
        String sec = InputValidator.readString("Enter Section (e.g. CSE-A)");

        try {
            Student saved = studentService.registerStudent(roll, name, email, phone, course, sem, sec);
            System.out.println("\n[Success] Student successfully registered with Database ID: " + saved.getStudentId());
        } catch (DuplicateStudentException e) {
            System.out.println("\n[Error] Duplicate Entry: " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("\n[Validation Failed] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[Error] Database error: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewAllStudents() {
        System.out.println("\n--- All Enrolled Students ---");
        try {
            List<Student> students = studentService.getAllStudents();
            displayStudentsTable(students);
        } catch (Exception e) {
            System.out.println("[Error] Failed to fetch students: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleSearchStudent() {
        System.out.println("\n--- Search Student ---");
        String keyword = InputValidator.readString("Enter Roll Number or Name to search");
        try {
            List<Student> results = studentService.searchStudents(keyword);
            displayStudentsTable(results);
        } catch (Exception e) {
            System.out.println("[Error] Search failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleUpdateStudent() {
        System.out.println("\n--- Update Student Details ---");
        String roll = InputValidator.readString("Enter Roll Number of the student to update");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            System.out.println("Found: " + student.getFullName() + " (ID: " + student.getStudentId() + ")");

            String name = InputValidator.readOptionalString("New Full Name", student.getFullName());
            String email = InputValidator.readOptionalString("New Email", student.getEmail());
            String phone = InputValidator.readOptionalString("New Phone", student.getPhoneNumber());
            String course = InputValidator.readOptionalString("New Course", student.getCourse());
            int sem = InputValidator.readIntRange("New Semester (1-12)", 1, 12);
            String sec = InputValidator.readOptionalString("New Section", student.getSection());

            student.setFullName(name);
            student.setEmail(email);
            student.setPhoneNumber(phone);
            student.setCourse(course);
            student.setSemester(sem);
            student.setSection(sec);

            studentService.updateStudent(student);
            System.out.println("\n[Success] Student record updated successfully.");
        } catch (StudentNotFoundException e) {
            System.out.println("\n[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[Error] Update failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleDeleteStudent() {
        System.out.println("\n--- Delete Student Record ---");
        String roll = InputValidator.readString("Enter Roll Number of the student to delete");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            System.out.println("Identified: " + student.getFullName() + " | " + student.getCourse());
            boolean confirm = InputValidator.readConfirmation("Are you sure you want to PERMANENTLY delete this record?");
            if (confirm) {
                studentService.deleteStudent(student.getStudentId());
                System.out.println("\n[Success] Student record deleted successfully.");
            } else {
                System.out.println("Operation cancelled.");
            }
        } catch (StudentNotFoundException e) {
            System.out.println("\n[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[Error] Deletion failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    public static void displayStudentsTable(List<Student> students) {
        ConsoleTable table = new ConsoleTable("ID", "Roll Number", "Full Name", "Email", "Phone", "Course", "Sem", "Sec");
        for (Student s : students) {
            table.addRow(
                    String.valueOf(s.getStudentId()),
                    s.getRollNumber(),
                    s.getFullName(),
                    s.getEmail(),
                    s.getPhoneNumber(),
                    s.getCourse(),
                    String.valueOf(s.getSemester()),
                    s.getSection()
            );
        }
        table.print();
    }
}

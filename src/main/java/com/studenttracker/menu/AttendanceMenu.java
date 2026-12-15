package com.studenttracker.menu;

import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.model.Attendance;
import com.studenttracker.model.Student;
import com.studenttracker.service.AttendanceService;
import com.studenttracker.service.StudentService;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.InputValidator;

import java.util.List;
import java.util.Map;

/**
 * Console Menu for Attendance Management.
 */
public class AttendanceMenu {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    public AttendanceMenu(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("        ATTENDANCE MANAGEMENT MENU        ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Record / Update Attendance for Student");
            System.out.println(" 2. View Attendance for a Student");
            System.out.println(" 3. View All Students Attendance");
            System.out.println(" 4. Attendance Shortage Report (< " + attendanceService.getAttendanceThreshold() + "%)");
            System.out.println(" 5. Configure Attendance Threshold");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 5);
            switch (choice) {
                case 1:
                    handleRecordAttendance();
                    break;
                case 2:
                    handleViewStudentAttendance();
                    break;
                case 3:
                    handleViewAllAttendance();
                    break;
                case 4:
                    handleShortageReport();
                    break;
                case 5:
                    double newThreshold = InputValidator.readDoubleRange("Enter new attendance threshold percentage (0-100)", 0.0, 100.0);
                    attendanceService.setAttendanceThreshold(newThreshold);
                    System.out.println("[Success] Attendance threshold updated to: " + newThreshold + "%");
                    InputValidator.pressEnterToContinue();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleRecordAttendance() {
        System.out.println("\n--- Record Attendance ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            int total = InputValidator.readIntRange("Enter Total Classes Conducted", 1, 500);
            int attended = InputValidator.readIntRange("Enter Attended Classes", 0, total);

            attendanceService.recordAttendance(student.getStudentId(), total, attended);
            double pct = Math.round(((double) attended / total) * 10000.0) / 100.0;
            System.out.printf("[Success] Attendance recorded for %s: %d/%d (%.2f%%)%n",
                    student.getFullName(), attended, total, pct);
        } catch (StudentNotFoundException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewStudentAttendance() {
        System.out.println("\n--- View Student Attendance ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            Student student = studentService.getStudentByRollNumber(roll);
            Attendance att = attendanceService.getAttendanceForStudent(student.getStudentId());

            System.out.println("Student: " + student.getFullName() + " | Roll: " + student.getRollNumber());
            System.out.printf("Total Classes: %d | Attended: %d | Percentage: %.2f%%%n",
                    att.getTotalClasses(), att.getAttendedClasses(), att.getAttendancePercentage());
            System.out.println("Eligibility: " + (attendanceService.isEligible(att) ? "ELIGIBLE" : "SHORTAGE"));
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleViewAllAttendance() {
        System.out.println("\n--- Class Attendance Summary ---");
        try {
            List<Student> students = studentService.getAllStudents();
            Map<Integer, Attendance> map = attendanceService.getAllAttendance();

            ConsoleTable table = new ConsoleTable("Roll Number", "Full Name", "Total Classes", "Attended", "Percentage", "Eligibility");
            for (Student s : students) {
                Attendance att = map.getOrDefault(s.getStudentId(), new Attendance(s.getStudentId(), 0, 0));
                table.addRow(
                        s.getRollNumber(),
                        s.getFullName(),
                        String.valueOf(att.getTotalClasses()),
                        String.valueOf(att.getAttendedClasses()),
                        String.format("%.2f%%", att.getAttendancePercentage()),
                        attendanceService.isEligible(att) ? "ELIGIBLE" : "SHORTAGE"
                );
            }
            table.print();
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleShortageReport() {
        System.out.println("\n--- Attendance Shortage Alert (< " + attendanceService.getAttendanceThreshold() + "%) ---");
        try {
            List<Student> students = studentService.getAllStudents();
            Map<Integer, Attendance> map = attendanceService.getAllAttendance();

            ConsoleTable table = new ConsoleTable("Roll Number", "Full Name", "Total", "Attended", "Percentage", "Shortage Status");
            for (Student s : students) {
                Attendance att = map.getOrDefault(s.getStudentId(), new Attendance(s.getStudentId(), 0, 0));
                if (!attendanceService.isEligible(att)) {
                    table.addRow(
                            s.getRollNumber(),
                            s.getFullName(),
                            String.valueOf(att.getTotalClasses()),
                            String.valueOf(att.getAttendedClasses()),
                            String.format("%.2f%%", att.getAttendancePercentage()),
                            "WARNING: Detained Risk"
                    );
                }
            }
            table.print();
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }
}

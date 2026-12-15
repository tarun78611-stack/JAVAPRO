package com.studenttracker.menu;

import com.studenttracker.model.PerformanceReport;
import com.studenttracker.service.PerformanceService;
import com.studenttracker.service.ReportService;
import com.studenttracker.service.StudentService;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.InputValidator;

import java.util.List;
import java.util.Map;

/**
 * Console Menu for Academic Performance Analysis and Class Statistics.
 */
public class PerformanceMenu {

    private final PerformanceService performanceService;
    private final StudentService studentService;
    private final ReportService reportService;

    public PerformanceMenu(PerformanceService performanceService, StudentService studentService, ReportService reportService) {
        this.performanceService = performanceService;
        this.studentService = studentService;
        this.reportService = reportService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("        PERFORMANCE ANALYSIS MENU         ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. View Individual Student Performance Card");
            System.out.println(" 2. Class Academic Summary & Statistics");
            System.out.println(" 3. Filter Students Scoring Above X% (Stream API)");
            System.out.println(" 4. View Attendance Shortage Students (Stream API)");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 4);
            switch (choice) {
                case 1:
                    handleIndividualReport();
                    break;
                case 2:
                    handleClassStatistics();
                    break;
                case 3:
                    handleFilterAbovePercentage();
                    break;
                case 4:
                    handleAttendanceShortageFilter();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleIndividualReport() {
        System.out.println("\n--- Individual Student Performance Card ---");
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            var student = studentService.getStudentByRollNumber(roll);
            PerformanceReport report = performanceService.generateStudentReport(student.getStudentId());
            reportService.printReportCard(report);
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleClassStatistics() {
        System.out.println("\n--- Class Academic Statistics ---");
        try {
            Map<String, Object> stats = performanceService.getClassStatistics();
            System.out.println("+--------------------------------------------------+");
            System.out.println("| METRIC                                | VALUE    |");
            System.out.println("+--------------------------------------------------+");
            System.out.printf("| Total Registered Students             | %-8s |%n", stats.get("totalStudents"));
            System.out.printf("| Evaluated Students (with marks)       | %-8s |%n", stats.get("evaluatedStudents"));
            System.out.printf("| Class Average Percentage              | %-8s |%n", stats.get("classAveragePercentage") + "%");
            System.out.printf("| Highest Percentage Scored             | %-8s |%n", stats.get("highestPercentage") + "%");
            System.out.printf("| Lowest Percentage Scored              | %-8s |%n", stats.get("lowestPercentage") + "%");
            System.out.printf("| Passed Students Count                 | %-8s |%n", stats.get("passCount"));
            System.out.printf("| Backlog / Failed Students Count       | %-8s |%n", stats.get("failCount"));
            System.out.println("+--------------------------------------------------+");
        } catch (Exception e) {
            System.out.println("[Error] Failed to calculate statistics: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleFilterAbovePercentage() {
        System.out.println("\n--- Filter High Achievers (Stream API) ---");
        double threshold = InputValidator.readDoubleRange("Enter minimum percentage (e.g. 80.0)", 0.0, 100.0);
        try {
            List<PerformanceReport> filtered = performanceService.getStudentsAbovePercentage(threshold);
            System.out.printf("Found %d students scoring >= %.2f%%%n", filtered.size(), threshold);
            displayReportsTable(filtered);
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleAttendanceShortageFilter() {
        System.out.println("\n--- Shortage Students Filter (Stream API) ---");
        double threshold = InputValidator.readDoubleRange("Enter threshold percentage (e.g. 75.0)", 0.0, 100.0);
        try {
            List<PerformanceReport> list = performanceService.getAttendanceShortageStudents(threshold);
            displayReportsTable(list);
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    public static void displayReportsTable(List<PerformanceReport> reports) {
        ConsoleTable table = new ConsoleTable("Rank", "Roll No", "Full Name", "Total Marks", "Percent", "Grade", "Att %", "Status");
        for (PerformanceReport r : reports) {
            table.addRow(
                    String.valueOf(r.getClassRank()),
                    r.getStudent().getRollNumber(),
                    r.getStudent().getFullName(),
                    String.format("%.1f/%.1f", r.getTotalMarksObtained(), r.getMaxPossibleMarks()),
                    String.format("%.2f%%", r.getOverallPercentage()),
                    r.getOverallGrade().getLabel(),
                    String.format("%.1f%%", r.getAttendance().getAttendancePercentage()),
                    r.isPassedAllSubjects() ? "PASS" : "FAIL"
            );
        }
        table.print();
    }
}

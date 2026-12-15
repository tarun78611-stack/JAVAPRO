package com.studenttracker.menu;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.service.*;
import com.studenttracker.util.ConceptDemoRunner;
import com.studenttracker.util.InputValidator;

/**
 * Main Interactive Command-Line Menu for Student Performance Tracker.
 * Implements the 11-option structure prescribed in the project specification.
 */
public class MainMenu {

    private final StudentService studentService;
    private final SubjectService subjectService;
    private final MarksService marksService;
    private final AttendanceService attendanceService;
    private final PerformanceService performanceService;
    private final ReportService reportService;

    private final StudentMenu studentMenu;
    private final SubjectMenu subjectMenu;
    private final MarksMenu marksMenu;
    private final AttendanceMenu attendanceMenu;
    private final PerformanceMenu performanceMenu;
    private final RankingMenu rankingMenu;
    private final ReportMenu reportMenu;
    private final ImportExportMenu importExportMenu;

    public MainMenu() {
        this.studentService = new StudentService();
        this.subjectService = new SubjectService();
        this.marksService = new MarksService();
        this.attendanceService = new AttendanceService();
        this.performanceService = new PerformanceService();
        this.reportService = new ReportService(performanceService);

        this.studentMenu = new StudentMenu(studentService);
        this.subjectMenu = new SubjectMenu(subjectService, studentService);
        this.marksMenu = new MarksMenu(marksService, studentService, subjectService);
        this.attendanceMenu = new AttendanceMenu(attendanceService, studentService);
        this.performanceMenu = new PerformanceMenu(performanceService, studentService, reportService);
        this.rankingMenu = new RankingMenu(performanceService);
        this.reportMenu = new ReportMenu(reportService, performanceService, studentService);
        this.importExportMenu = new ImportExportMenu(studentService, reportService);
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            printBanner();
            printMenuOptions();

            int choice = InputValidator.readIntRange("Enter Option (1-11)", 1, 11);
            switch (choice) {
                case 1:
                    studentMenu.show();
                    break;
                case 2:
                    subjectMenu.show();
                    break;
                case 3:
                    marksMenu.show();
                    break;
                case 4:
                    attendanceMenu.show();
                    break;
                case 5:
                    performanceMenu.show();
                    break;
                case 6:
                    rankingMenu.show();
                    break;
                case 7:
                    reportMenu.show();
                    break;
                case 8:
                    // Search Student shortcut
                    System.out.println("\n--- Search Student ---");
                    String kw = InputValidator.readString("Enter Roll Number or Name");
                    try {
                        var res = studentService.searchStudents(kw);
                        StudentMenu.displayStudentsTable(res);
                    } catch (Exception e) {
                        System.out.println("[Error] " + e.getMessage());
                    }
                    InputValidator.pressEnterToContinue();
                    break;
                case 9:
                    importExportMenu.show();
                    break;
                case 10:
                    // CE3 Java Concepts Demonstration
                    ConceptDemoRunner.runAllDemos();
                    InputValidator.pressEnterToContinue();
                    break;
                case 11:
                    boolean confirm = InputValidator.readConfirmation("Are you sure you want to exit the application?");
                    if (confirm) {
                        System.out.println("\n============================================================");
                        System.out.println("  Thank you for using Student Performance Tracker (CE3)!    ");
                        System.out.println("============================================================\n");
                        exit = true;
                    }
                    break;
            }
        }
    }

    private void printBanner() {
        System.out.println("\n============================================================");
        System.out.println("               STUDENT PERFORMANCE TRACKER                  ");
        System.out.println("          Java + MySQL + JDBC | CE3 Project Milestone       ");
        System.out.println("============================================================");
        boolean dbStatus = DatabaseConnection.isConnected();
        System.out.println(" Database Status: [" + (dbStatus ? "CONNECTED (MySQL 3306)" : "NOT CONNECTED") + "]");
        System.out.println("============================================================");
    }

    private void printMenuOptions() {
        System.out.println(" 1.  Student Management");
        System.out.println(" 2.  Subject Management");
        System.out.println(" 3.  Marks Management");
        System.out.println(" 4.  Attendance Management");
        System.out.println(" 5.  Performance Analysis");
        System.out.println(" 6.  Student Ranking");
        System.out.println(" 7.  Generate Academic Reports");
        System.out.println(" 8.  Search Student");
        System.out.println(" 9.  Import / Export Records");
        System.out.println(" 10. Java Concepts Demonstration");
        System.out.println(" 11. Exit");
        System.out.println("============================================================");
    }
}

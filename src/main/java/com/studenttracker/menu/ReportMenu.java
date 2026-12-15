package com.studenttracker.menu;

import com.studenttracker.concurrency.ConcurrentReportGenerator;
import com.studenttracker.model.PerformanceReport;
import com.studenttracker.service.PerformanceService;
import com.studenttracker.service.ReportService;
import com.studenttracker.service.StudentService;
import com.studenttracker.util.InputValidator;

import java.io.File;

/**
 * Console Menu for Generating and Exporting Academic Reports.
 */
public class ReportMenu {

    private final ReportService reportService;
    private final PerformanceService performanceService;
    private final StudentService studentService;

    public ReportMenu(ReportService reportService, PerformanceService performanceService, StudentService studentService) {
        this.reportService = reportService;
        this.performanceService = performanceService;
        this.studentService = studentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("          ACADEMIC REPORTS MENU           ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Generate Individual Student Report Card");
            System.out.println(" 2. Export Student Report Card to Text (.txt)");
            System.out.println(" 3. Export Class Performance Master to CSV");
            System.out.println(" 4. Launch Multithreaded Background Report Worker");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 4);
            switch (choice) {
                case 1:
                    handleGenerateReportCard();
                    break;
                case 2:
                    handleExportReportCardText();
                    break;
                case 3:
                    handleExportClassCSV();
                    break;
                case 4:
                    handleConcurrentReportGeneration();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleGenerateReportCard() {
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

    private void handleExportReportCardText() {
        String roll = InputValidator.readString("Enter Student Roll Number");
        try {
            var student = studentService.getStudentByRollNumber(roll);
            PerformanceReport report = performanceService.generateStudentReport(student.getStudentId());
            File exported = reportService.exportReportCardToText(report);
            System.out.println("\n[Success] Report Card exported to text file:");
            System.out.println("Path: " + exported.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("[Error] Export failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleExportClassCSV() {
        System.out.println("\n--- Exporting Class Performance to CSV ---");
        try {
            File csv = reportService.exportAllReportsToCSV();
            System.out.println("\n[Success] Master CSV Report successfully generated:");
            System.out.println("Path: " + csv.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("[Error] CSV export failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleConcurrentReportGeneration() {
        System.out.println("\n--- Concurrency Demo: Background Report Generator Thread ---");
        try {
            File exportDir = new File("exports");
            ConcurrentReportGenerator worker = new ConcurrentReportGenerator(performanceService, exportDir);
            
            System.out.println("Starting Background Thread via Runnable interface...");
            worker.startAsync(false);

            System.out.println("Worker Thread State: " + worker.getWorkerState());
            while (worker.isRunning()) {
                System.out.printf("  [Worker Status]: %s%n", worker.getStatusMessage());
                Thread.sleep(120);
            }
            worker.waitForCompletion(5000);
            System.out.println("[Success] Background Thread Status: " + worker.getStatusMessage());
        } catch (Exception e) {
            System.out.println("[Error] Concurrent execution error: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }
}

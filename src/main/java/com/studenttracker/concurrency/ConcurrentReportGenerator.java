package com.studenttracker.concurrency;

import com.studenttracker.model.PerformanceReport;
import com.studenttracker.service.PerformanceService;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

/**
 * Background multi-threaded task for compiling and exporting batch reports.
 * Demonstrates:
 * 1. Thread creation via Runnable interface
 * 2. Thread lifecycle states: NEW, RUNNABLE, TIMED_WAITING, TERMINATED
 * 3. start(), run(), sleep(), join(), interrupt()
 * 4. Daemon thread configuration and thread priorities
 * 5. Thread safety and progress tracking
 */
public class ConcurrentReportGenerator implements Runnable {

    private final PerformanceService performanceService;
    private final File targetDirectory;
    private volatile boolean isRunning = false;
    private volatile int progress = 0;
    private volatile int totalRecords = 0;
    private volatile String statusMessage = "Idle";
    private Thread workerThread;

    public ConcurrentReportGenerator(PerformanceService performanceService, File targetDirectory) {
        this.performanceService = performanceService;
        this.targetDirectory = targetDirectory;
    }

    public void startAsync(boolean asDaemon) {
        workerThread = new Thread(this, "AcademicReportWorker-Thread");
        if (asDaemon) {
            workerThread.setDaemon(true);
        }
        workerThread.setPriority(Thread.NORM_PRIORITY + 1); // Demonstrating thread priorities
        workerThread.start();
    }

    public void waitForCompletion(long timeoutMillis) throws InterruptedException {
        if (workerThread != null) {
            workerThread.join(timeoutMillis);
        }
    }

    public void cancel() {
        if (workerThread != null && workerThread.isAlive()) {
            workerThread.interrupt();
        }
    }

    @Override
    public void run() {
        isRunning = true;
        statusMessage = "Starting concurrent performance calculation...";

        try {
            if (!targetDirectory.exists()) {
                targetDirectory.mkdirs();
            }

            List<PerformanceReport> reports = performanceService.generateAllReports();
            totalRecords = reports.size();

            File reportFile = new File(targetDirectory, "Academic_Master_Report_" + System.currentTimeMillis() + ".txt");
            try (PrintWriter writer = new PrintWriter(new FileWriter(reportFile))) {
                writer.println("==========================================================================");
                writer.println("               BATCH ACADEMIC PERFORMANCE MASTER REPORT                   ");
                writer.println("==========================================================================");
                writer.printf("%-6s | %-12s | %-20s | %-8s | %-8s | %-6s | %-8s%n",
                        "Rank", "Roll No", "Full Name", "Total", "Percent", "Grade", "Status");
                writer.println("--------------------------------------------------------------------------");

                for (int i = 0; i < reports.size(); i++) {
                    if (Thread.currentThread().isInterrupted()) {
                        statusMessage = "Report generation interrupted!";
                        return;
                    }

                    PerformanceReport r = reports.get(i);
                    writer.printf("%-6d | %-12s | %-20s | %-8.1f | %6.2f%% | %-6s | %-8s%n",
                            r.getClassRank(),
                            r.getStudent().getRollNumber(),
                            r.getStudent().getFullName(),
                            r.getTotalMarksObtained(),
                            r.getOverallPercentage(),
                            r.getOverallGrade().getLabel(),
                            r.isPassedAllSubjects() ? "PASSED" : "FAILED"
                    );

                    progress = i + 1;
                    statusMessage = String.format("Processed %d of %d records...", progress, totalRecords);

                    // Simulated concurrent processing delay to demonstrate thread scheduling
                    Thread.sleep(50);
                }

                writer.println("==========================================================================");
                writer.println("Report generated successfully by Background Worker Thread.");
            }

            statusMessage = "Complete! Report saved to: " + reportFile.getName();
        } catch (InterruptedException e) {
            statusMessage = "Worker Thread interrupted cleanly.";
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            statusMessage = "Error during report generation: " + e.getMessage();
        } finally {
            isRunning = false;
        }
    }

    public boolean isRunning() {
        return isRunning;
    }

    public int getProgress() {
        return progress;
    }

    public int getTotalRecords() {
        return totalRecords;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public Thread.State getWorkerState() {
        return (workerThread != null) ? workerThread.getState() : Thread.State.NEW;
    }
}

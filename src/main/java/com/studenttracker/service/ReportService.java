package com.studenttracker.service;

import com.studenttracker.model.Marks;
import com.studenttracker.model.PerformanceReport;
import com.studenttracker.model.Student;
import com.studenttracker.util.ConsoleTable;
import com.studenttracker.util.FileHandler;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Service formatting printable report cards and coordinating exports.
 */
public class ReportService {

    private final PerformanceService performanceService;
    private final File exportDirectory;

    public ReportService(PerformanceService performanceService) {
        this.performanceService = performanceService;
        this.exportDirectory = new File("exports");
        if (!exportDirectory.exists()) {
            exportDirectory.mkdirs();
        }
    }

    /**
     * Prints an individual student report card to console.
     */
    public void printReportCard(PerformanceReport report) {
        Student s = report.getStudent();
        System.out.println("==========================================================================");
        System.out.println("                       OFFICIAL ACADEMIC REPORT CARD                      ");
        System.out.println("==========================================================================");
        System.out.printf(" Roll Number : %-20s | Full Name : %s%n", s.getRollNumber(), s.getFullName());
        System.out.printf(" Course      : %-20s | Semester  : %d (%s)%n", s.getCourse(), s.getSemester(), s.getSection());
        System.out.printf(" Email       : %-20s | Phone     : %s%n", s.getEmail(), s.getPhoneNumber());
        System.out.println("--------------------------------------------------------------------------");

        ConsoleTable table = new ConsoleTable("Subject Code", "Subject Name", "Max Marks", "Marks Scored", "Grade", "Status");
        for (Marks m : report.getMarksList()) {
            table.addRow(
                    m.getSubjectCode() != null ? m.getSubjectCode() : "-",
                    m.getSubjectName() != null ? m.getSubjectName() : "-",
                    String.format("%.1f", m.getMaxMarks()),
                    String.format("%.2f", m.getMarksObtained()),
                    m.getGrade(),
                    m.isPassed() ? "PASS" : "FAIL"
            );
        }
        table.print();

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf(" Total Marks Obtained : %.2f / %.2f%n", report.getTotalMarksObtained(), report.getMaxPossibleMarks());
        System.out.printf(" Overall Percentage   : %.2f%%%n", report.getOverallPercentage());
        System.out.printf(" Final Grade          : %s (%s)%n", report.getOverallGrade().getLabel(), report.getOverallGrade().getDescription());
        System.out.printf(" Attendance           : %d / %d classes (%.2f%%) - %s%n",
                report.getAttendance().getAttendedClasses(),
                report.getAttendance().getTotalClasses(),
                report.getAttendance().getAttendancePercentage(),
                report.getAttendance().isEligible(75.0) ? "ELIGIBLE" : "SHORTAGE WARNING");
        System.out.printf(" Academic Result      : %s%n", report.isPassedAllSubjects() ? "PASSED" : "FAILED / BACKLOG");
        System.out.printf(" Class Rank           : #%d%n", report.getClassRank() > 0 ? report.getClassRank() : 1);
        System.out.println("==========================================================================\n");
    }

    /**
     * Exports a student report card to a text file.
     */
    public File exportReportCardToText(PerformanceReport report) throws Exception {
        Student s = report.getStudent();
        String filename = "ReportCard_" + s.getRollNumber() + "_" + System.currentTimeMillis() + ".txt";
        File file = new File(exportDirectory, filename);

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("==========================================================================");
            pw.println("                       OFFICIAL ACADEMIC REPORT CARD                      ");
            pw.println("==========================================================================");
            pw.printf(" Roll Number : %-20s | Full Name : %s%n", s.getRollNumber(), s.getFullName());
            pw.printf(" Course      : %-20s | Semester  : %d (%s)%n", s.getCourse(), s.getSemester(), s.getSection());
            pw.printf(" Email       : %-20s | Phone     : %s%n", s.getEmail(), s.getPhoneNumber());
            pw.println("--------------------------------------------------------------------------");
            pw.printf("%-12s | %-28s | %-8s | %-8s | %-6s | %-8s%n",
                    "Code", "Subject Name", "Max", "Scored", "Grade", "Status");
            pw.println("--------------------------------------------------------------------------");

            for (Marks m : report.getMarksList()) {
                pw.printf("%-12s | %-28s | %-8.1f | %-8.2f | %-6s | %-8s%n",
                        m.getSubjectCode(), m.getSubjectName(), m.getMaxMarks(),
                        m.getMarksObtained(), m.getGrade(), m.isPassed() ? "PASS" : "FAIL");
            }
            pw.println("--------------------------------------------------------------------------");
            pw.printf(" Total Marks Scored : %.2f / %.2f%n", report.getTotalMarksObtained(), report.getMaxPossibleMarks());
            pw.printf(" Overall Percentage : %.2f%%%n", report.getOverallPercentage());
            pw.printf(" Overall Grade      : %s (%s)%n", report.getOverallGrade().getLabel(), report.getOverallGrade().getDescription());
            pw.printf(" Attendance         : %d/%d (%.2f%%)%n",
                    report.getAttendance().getAttendedClasses(),
                    report.getAttendance().getTotalClasses(),
                    report.getAttendance().getAttendancePercentage());
            pw.printf(" Class Rank         : #%d%n", report.getClassRank());
            pw.println("==========================================================================");
        }
        return file;
    }

    /**
     * Exports all reports to CSV file.
     */
    public File exportAllReportsToCSV() throws Exception {
        List<PerformanceReport> reports = performanceService.generateAllReports();
        File file = new File(exportDirectory, "Class_Academic_Performance_" + System.currentTimeMillis() + ".csv");
        return FileHandler.exportPerformanceToCSV(reports, file);
    }
}

package com.studenttracker.menu;

import com.studenttracker.model.Student;
import com.studenttracker.service.ReportService;
import com.studenttracker.service.StudentService;
import com.studenttracker.util.FileHandler;
import com.studenttracker.util.InputValidator;

import java.io.File;
import java.io.PrintWriter;
import java.util.List;

/**
 * Console Menu for CSV Import/Export and File Handling Streams Demonstration.
 */
public class ImportExportMenu {

    private final StudentService studentService;
    private final ReportService reportService;

    public ImportExportMenu(StudentService studentService, ReportService reportService) {
        this.studentService = studentService;
        this.reportService = reportService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("        IMPORT / EXPORT RECORDS MENU      ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Export All Performance Records to CSV");
            System.out.println(" 2. Import Students from CSV File");
            System.out.println(" 3. Generate Sample CSV Template for Import");
            System.out.println(" 4. Byte Streams (FileInputStream/FileOutputStream) Demo");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 4);
            switch (choice) {
                case 1:
                    try {
                        File exported = reportService.exportAllReportsToCSV();
                        System.out.println("\n[Success] Records exported to: " + exported.getAbsolutePath());
                    } catch (Exception e) {
                        System.out.println("[Error] " + e.getMessage());
                    }
                    InputValidator.pressEnterToContinue();
                    break;
                case 2:
                    handleImportCsv();
                    break;
                case 3:
                    handleGenerateSampleTemplate();
                    break;
                case 4:
                    handleByteStreamCopyDemo();
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleImportCsv() {
        System.out.println("\n--- Import Students from CSV ---");
        String path = InputValidator.readOptionalString("Enter CSV File Path", "exports/sample_students.csv");
        File file = new File(path);

        try {
            List<Student> imported = FileHandler.importStudentsFromCSV(file);
            System.out.println("Read " + imported.size() + " valid student records from CSV.");
            
            int addedCount = 0;
            int duplicateCount = 0;

            for (Student s : imported) {
                try {
                    studentService.registerStudent(
                            s.getRollNumber(), s.getFullName(), s.getEmail(),
                            s.getPhoneNumber(), s.getCourse(), s.getSemester(), s.getSection()
                    );
                    addedCount++;
                } catch (Exception ex) {
                    duplicateCount++;
                }
            }
            System.out.printf("[Import Result] Successfully Added: %d | Skipped/Duplicate: %d%n", 
                    addedCount, duplicateCount);
        } catch (Exception e) {
            System.out.println("[Error] CSV Import failed: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleGenerateSampleTemplate() {
        try {
            File sample = new File("exports", "sample_students.csv");
            if (!sample.getParentFile().exists()) sample.getParentFile().mkdirs();

            try (PrintWriter pw = new PrintWriter(sample)) {
                pw.println("RollNumber,FullName,Email,Phone,Course,Semester,Section");
                pw.println("2310990021,Tarun Joshi,tarun.j@chitkara.edu.in,9812345670,B.E. CSE,3,CSE-A");
                pw.println("2310990022,Pooja Sharma,pooja.s@chitkara.edu.in,9812345671,B.E. CSE,3,CSE-B");
            }
            System.out.println("\n[Success] Sample CSV template generated at: " + sample.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("[Error] " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleByteStreamCopyDemo() {
        System.out.println("\n--- Byte Stream Copy Demo (FileInputStream / FileOutputStream) ---");
        try {
            File source = new File("exports", "sample_students.csv");
            if (!source.exists()) {
                handleGenerateSampleTemplate();
            }
            File backup = new File("exports", "sample_students_backup.bin");
            FileHandler.copyFileByteStreams(source, backup);
            System.out.printf("[Success] Byte Stream copied %d bytes from '%s' to '%s'%n",
                    source.length(), source.getName(), backup.getName());
        } catch (Exception e) {
            System.out.println("[Error] Byte stream error: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }
}

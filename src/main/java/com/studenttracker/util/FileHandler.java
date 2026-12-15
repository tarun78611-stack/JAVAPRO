package com.studenttracker.util;

import com.studenttracker.model.PerformanceReport;
import com.studenttracker.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * File Handling Utility demonstrating the CE3 official syllabus:
 * 1. Byte streams: FileInputStream, FileOutputStream
 * 2. Character streams: FileReader, FileWriter, BufferedReader, PrintWriter
 * 3. StreamTokenizer usage for parsing token-based inputs
 * 4. Text/CSV read-write, data validation, and exception-safe resource handling (try-with-resources)
 */
public class FileHandler {

    /**
     * Exports student academic performance records to CSV file using FileWriter and PrintWriter.
     */
    public static File exportPerformanceToCSV(List<PerformanceReport> reports, File outputFile) throws IOException {
        if (outputFile.getParentFile() != null && !outputFile.getParentFile().exists()) {
            outputFile.getParentFile().mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(outputFile)))) {
            // Write CSV Header
            writer.println("Rank,RollNumber,FullName,Email,Phone,Course,Semester,Section,TotalMarks,OverallPercentage,Grade,AttendancePercentage,Status");

            for (PerformanceReport r : reports) {
                Student s = r.getStudent();
                writer.printf("%d,\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",%d,\"%s\",%.2f,%.2f,\"%s\",%.2f,\"%s\"%n",
                        r.getClassRank(),
                        escapeCsv(s.getRollNumber()),
                        escapeCsv(s.getFullName()),
                        escapeCsv(s.getEmail()),
                        escapeCsv(s.getPhoneNumber()),
                        escapeCsv(s.getCourse()),
                        s.getSemester(),
                        escapeCsv(s.getSection()),
                        r.getTotalMarksObtained(),
                        r.getOverallPercentage(),
                        r.getOverallGrade().getLabel(),
                        r.getAttendance().getAttendancePercentage(),
                        r.isPassedAllSubjects() ? "PASSED" : "FAILED"
                );
            }
        }
        return outputFile;
    }

    /**
     * Imports students from a CSV file into a list of Student objects.
     * Uses BufferedReader and validates records.
     */
    public static List<Student> importStudentsFromCSV(File csvFile) throws IOException {
        List<Student> students = new ArrayList<>();

        if (!csvFile.exists()) {
            throw new FileNotFoundException("CSV file does not exist: " + csvFile.getAbsolutePath());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            String line;
            boolean isFirstLine = true;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) continue;

                // Check and skip header line
                if (isFirstLine && (line.toLowerCase().contains("roll") || line.toLowerCase().contains("name"))) {
                    isFirstLine = false;
                    continue;
                }
                isFirstLine = false;

                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                if (parts.length >= 7) {
                    try {
                        String roll = unescapeCsv(parts[0]);
                        String name = unescapeCsv(parts[1]);
                        String email = unescapeCsv(parts[2]);
                        String phone = unescapeCsv(parts[3]);
                        String course = unescapeCsv(parts[4]);
                        int sem = Integer.parseInt(unescapeCsv(parts[5]).trim());
                        String sec = unescapeCsv(parts[6]);

                        Student student = new Student(roll, name, email, phone, course, sem, sec);
                        students.add(student);
                    } catch (Exception ex) {
                        System.err.printf("[FileHandler] Skipping invalid CSV line #%d: %s (%s)%n", 
                                lineNumber, line, ex.getMessage());
                    }
                }
            }
        }
        return students;
    }

    /**
     * Demonstrates Byte Streams (FileInputStream and FileOutputStream)
     * by creating an exact binary backup copy of an exported file.
     */
    public static void copyFileByteStreams(File source, File destination) throws IOException {
        if (!source.exists()) {
            throw new FileNotFoundException("Source file not found: " + source.getAbsolutePath());
        }

        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(destination)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        }
    }

    /**
     * Demonstrates StreamTokenizer by parsing numeric marks from a raw space/comma delimited file.
     */
    public static List<Double> parseScoresUsingStreamTokenizer(File textFile) throws IOException {
        List<Double> scores = new ArrayList<>();
        try (FileReader reader = new FileReader(textFile)) {
            StreamTokenizer tokenizer = new StreamTokenizer(reader);
            tokenizer.eolIsSignificant(false);
            tokenizer.parseNumbers();

            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                    scores.add(tokenizer.nval);
                }
            }
        }
        return scores;
    }

    private static String escapeCsv(String val) {
        if (val == null) return "";
        return val.replace("\"", "\"\"");
    }

    private static String unescapeCsv(String val) {
        if (val == null) return "";
        val = val.trim();
        if (val.startsWith("\"") && val.endsWith("\"") && val.length() >= 2) {
            val = val.substring(1, val.length() - 1);
        }
        return val.replace("\"\"", "\"").trim();
    }
}

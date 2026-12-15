package com.studenttracker.database;

import com.studenttracker.exception.DatabaseOperationException;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Initializes the database schema automatically if tables are not yet present.
 * Uses Statement and executes DDL and initial sample seeds.
 */
public class DatabaseInitializer {

    public static boolean initializeDatabase() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            
            // Check if students table exists
            boolean tablesExist = false;
            try (ResultSet rs = meta.getTables(null, null, "students", null)) {
                if (rs.next()) {
                    tablesExist = true;
                }
            }

            if (!tablesExist) {
                System.out.println("[DatabaseInitializer] Initializing schema from schema.sql...");
                executeSqlScript(conn, "database/schema.sql");
                System.out.println("[DatabaseInitializer] Populating sample data from sample_data.sql...");
                executeSqlScript(conn, "database/sample_data.sql");
                System.out.println("[DatabaseInitializer] Database initialization complete.");
            }
            return true;
        } catch (Exception e) {
            System.err.println("[DatabaseInitializer] Notice: Automatic schema check/init skipped: " + e.getMessage());
            return false;
        }
    }

    public static void executeSqlScript(Connection conn, String scriptPath) throws DatabaseOperationException {
        try (InputStream in = DatabaseInitializer.class.getClassLoader().getResourceAsStream(scriptPath)) {
            InputStream streamToUse = in;
            if (streamToUse == null) {
                // Try from project directory
                java.io.File file = new java.io.File(scriptPath);
                if (file.exists()) {
                    streamToUse = new java.io.FileInputStream(file);
                }
            }

            if (streamToUse == null) {
                System.out.println("[DatabaseInitializer] Script file not found: " + scriptPath);
                return;
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(streamToUse));
                 Statement stmt = conn.createStatement()) {
                
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("--") || line.startsWith("/*")) {
                        continue;
                    }
                    sb.append(line).append(" ");
                    if (line.endsWith(";")) {
                        String sql = sb.toString().replace(";", "").trim();
                        if (!sql.isEmpty() && !sql.toLowerCase().startsWith("create database") 
                                && !sql.toLowerCase().startsWith("use ")) {
                            try {
                                stmt.execute(sql);
                            } catch (Exception ex) {
                                // Ignore non-critical warnings
                            }
                        }
                        sb = new StringBuilder();
                    }
                }
            }
        } catch (Exception e) {
            throw new DatabaseOperationException("Failed to execute SQL script: " + scriptPath, e);
        }
    }
}

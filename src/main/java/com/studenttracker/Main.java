package com.studenttracker;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.database.DatabaseInitializer;
import com.studenttracker.menu.MainMenu;

/**
 * Application Entry Point for Student Performance Tracker.
 * Demonstrates:
 * 1. Application bootstrapping
 * 2. JDBC connectivity check and automatic schema seeding
 * 3. Graceful fallback & descriptive troubleshooting in case of MySQL setup needs
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("\n========================================================");
        System.out.println("   Initializing Student Performance Tracker System...  ");
        System.out.println("========================================================");

        // Check and initialize database connection
        String configuredUser = DatabaseConnection.getProperties().getProperty("db.user", "unknown");
        boolean connected = DatabaseConnection.isConnected();
        if (connected) {
            System.out.println("[Database] Successfully connected to MySQL database as '" + configuredUser + "'.");
            DatabaseInitializer.initializeDatabase();
        } else {
            System.out.println("[Database Notice] Could not establish connection to MySQL on localhost:3306.");
            System.out.println("  - To enable database persistence, ensure MySQL/MariaDB service is running.");
            System.out.println("  - Check credentials in 'src/main/resources/application.properties'");
            System.out.println("  - Run 'database/schema.sql' and 'database/sample_data.sql'");
            System.out.println("  - All in-memory Java syllabus demonstrations (Option 10) are fully functional!");
        }

        // Launch interactive terminal user interface
        MainMenu menu = new MainMenu();
        menu.run();
    }
}

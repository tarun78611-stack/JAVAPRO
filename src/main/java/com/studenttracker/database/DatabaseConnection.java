package com.studenttracker.database;

import com.studenttracker.exception.DatabaseOperationException;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Database connection manager implementing the Singleton design pattern.
 * Demonstrates:
 * 1. JDBC Architecture: Driver, DriverManager, Connection, URL
 * 2. Resource configuration loading from application.properties
 * 3. Exception translation and propagation
 * 4. Graceful handling of connection states
 */
public class DatabaseConnection {

    private static volatile DatabaseConnection instance;
    private static Properties properties = new Properties();
    private static boolean driverLoaded = false;
    private static boolean databaseAvailable = false;

    static {
        loadProperties();
        loadDriver();
    }

    private DatabaseConnection() {
        // Private constructor for Singleton pattern
    }

    private static void loadProperties() {
        java.io.File diskConfig = new java.io.File("src/main/resources/application.properties");
        if (diskConfig.exists() && diskConfig.isFile()) {
            try (InputStream input = new java.io.FileInputStream(diskConfig)) {
                properties.load(input);
                return;
            } catch (Exception e) {
                System.err.println("[DatabaseConnection] Warning: Could not read " + diskConfig.getPath() + ": " + e.getMessage());
            }
        }

        try (InputStream input = DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                // Sane defaults if file is missing
                properties.setProperty("db.driver", "com.mysql.cj.jdbc.Driver");
                properties.setProperty("db.url", "jdbc:mysql://localhost:3306/student_performance_tracker?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&createDatabaseIfNotExist=true");
                properties.setProperty("db.user", "student_app");
                properties.setProperty("db.password", "SptApp2026#Secure99!");
            }
        } catch (Exception e) {
            System.err.println("[DatabaseConnection] Warning: Could not read application.properties, using defaults.");
        }
    }

    private static void loadDriver() {
        try {
            String driverClass = properties.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
            Class.forName(driverClass);
            driverLoaded = true;
        } catch (ClassNotFoundException e) {
            driverLoaded = false;
            System.err.println("[DatabaseConnection] MySQL Driver not found on classpath: " + e.getMessage());
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    /**
     * Obtains a new JDBC database connection.
     * @return active java.sql.Connection
     * @throws DatabaseOperationException if connection fails
     */
    public Connection getConnection() throws DatabaseOperationException {
        if (!driverLoaded) {
            loadDriver();
        }

        String url = properties.getProperty("db.url", "").trim();
        String user = properties.getProperty("db.user", "student_app").trim();
        String password = properties.getProperty("db.password", "").trim();

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            databaseAvailable = true;
            return conn;
        } catch (SQLException e) {
            databaseAvailable = false;
            throw new DatabaseOperationException("Failed to establish JDBC connection to MySQL database at '" 
                    + url + "' (User: '" + user + "'). Error: " + e.getMessage(), e);
        }
    }

    /**
     * Checks if MySQL database connection is currently operational.
     */
    public static boolean isConnected() {
        try {
            DatabaseConnection dbConn = getInstance();
            try (Connection conn = dbConn.getConnection()) {
                return conn != null && !conn.isClosed();
            }
        } catch (Exception e) {
            return false;
        }
    }

    public static Properties getProperties() {
        return properties;
    }

    public static void updateCredentials(String url, String user, String password) {
        properties.setProperty("db.url", url);
        properties.setProperty("db.user", user);
        properties.setProperty("db.password", password);
    }
}

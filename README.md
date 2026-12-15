# Student Performance Tracker (CE3 Java Milestone Project)
### Java 17 + MySQL + JDBC | Console-Based Academic Application | No Maven Required

A complete, professional, console-based student management and academic performance tracking system built with **Java JDK 17**, **MySQL 8.x**, and **JDBC**.

Designed and implemented specifically for **Chitkara University B.E. (CSE 3rd Sem) CE3 Milestone (Course Code: 25CSE0202 Programming in Java)**.

> **Note on Build Tools:** This project does **NOT** require Apache Maven to be installed. It uses native `javac` and `java` commands along with the bundled `lib/mysql-connector-j-8.3.0.jar` JDBC driver and one-click Windows `.bat` scripts.

---

## 1. Quick Start Guide (Windows)

### Prerequisites:
- **Java JDK 17 or higher** installed (`javac -version` and `java -version` working in terminal).
- **MySQL Server** (8.x or MariaDB) running on `localhost:3306`.

### Two-Step Execution:
1. **Double-click `setup.bat`** (or run `.\setup.bat` in CMD):
   - Verifies your Java JDK 17 environment.
   - Verifies the `lib/mysql-connector-j-8.3.0.jar` JDBC library.
   - Compiles all Java source code using `javac`.
2. **Double-click `run.bat`** (or run `.\run.bat` in CMD):
   - Starts the application immediately in your terminal!

---

## 2. Project Architecture & Folder Structure

```
StudentPerformanceTracker/
│
├── setup.bat                                 # One-click environment check & compilation (No Maven needed)
├── run.bat                                   # One-click Windows CMD execution script
├── test.bat                                  # Automated test suite runner (7/7 tests passing)
├── run.ps1                                   # PowerShell execution script
├── pom.xml                                   # Optional Maven config (only if Maven is desired)
├── README.md                                 # Complete documentation & user guide
├── JAVA_CONCEPT_MAPPING.md                   # Full syllabus-to-code mapping matrix
│
├── lib/
│   └── mysql-connector-j-8.3.0.jar           # Official MySQL 8.3 JDBC Driver JAR (External Library)
│
├── database/
│   ├── schema.sql                            # Relational schema DDL (Students, Subjects, Marks, Attendance)
│   └── sample_data.sql                       # Seed data for immediate evaluation & testing
│
├── exports/                                  # Exported CSV, TXT report cards & binary backups
│
└── src/
    ├── main/
    │   ├── resources/
    │   │   └── application.properties        # Database credentials & academic thresholds
    │   └── java/com/studenttracker/
    │       ├── Main.java                     # Application bootstrap & entry point
    │       ├── model/                        # Domain models & entities
    │       │   ├── Person.java               # Abstract class (Abstraction & Inheritance)
    │       │   ├── Student.java              # Concrete subclass (Comparable, Static counter)
    │       │   ├── Subject.java              # Subject entity (Credits, Max/Pass marks)
    │       │   ├── Marks.java                # Score details & Grade mapping
    │       │   ├── Attendance.java           # Attendance tracking & percentage logic
    │       │   ├── PerformanceReport.java    # Academic summary model (Comparable, Rank calculation)
    │       │   ├── User.java                 # Operator entity extending Person
    │       │   └── Grade.java                # Enum defining academic grading criteria
    │       ├── exception/                    # Custom exception hierarchy
    │       │   ├── StudentTrackerException.java     # Base unchecked exception
    │       │   ├── StudentNotFoundException.java    # Checked exception
    │       │   ├── InvalidMarksException.java       # Checked domain exception
    │       │   ├── DuplicateStudentException.java   # Checked duplicate constraint exception
    │       │   ├── DatabaseOperationException.java  # Checked exception wrapping SQLException
    │       │   └── ValidationException.java         # Checked input validation exception
    │       ├── database/                     # JDBC connection & auto-seeder
    │       │   ├── DatabaseConnection.java   # Singleton connection manager (JDBC Driver, DriverManager)
    │       │   └── DatabaseInitializer.java  # Auto-schema validator & seeder
    │       ├── dao/                          # Data Access Objects (JDBC PreparedStatement)
    │       │   ├── StudentDAO.java           # Student CRUD with PreparedStatement & typed getters
    │       │   ├── SubjectDAO.java           # Subject CRUD & student enrollment mappings
    │       │   ├── MarksDAO.java             # Marks UPSERT (ON DUPLICATE KEY UPDATE) & JOIN queries
    │       │   └── AttendanceDAO.java        # Attendance persistence & retrieval
    │       ├── service/                      # Business logic layer
    │       │   ├── StudentService.java       # Business rules, regex validation & student logic
    │       │   ├── SubjectService.java       # Subject registration & enrollment
    │       │   ├── MarksService.java         # Marks validation (0 <= score <= max) & grade mapping
    │       │   ├── AttendanceService.java    # Attendance threshold evaluation
    │       │   ├── PerformanceService.java   # Ranking, class statistics & Stream API pipelines
    │       │   └── ReportService.java        # Report card generation & export coordination
    │       ├── concurrency/                  # Multithreading & synchronization
    │       │   ├── ProducerConsumerBuffer.java # wait(), notifyAll(), intrinsic locks & guarded blocks
    │       │   └── ConcurrentReportGenerator.java # Background worker Thread, Runnable, lifecycle tracking
    │       ├── util/                         # Generics, File I/O, UI formatting
    │       │   ├── ConsoleTable.java         # Dynamic, bordered ASCII table formatter for CLI
    │       │   ├── InputValidator.java       # Crash-proof console input helper
    │       │   ├── RecordContainer.java      # Generics (<T extends Comparable<T>>, ? extends Person)
    │       │   ├── FileHandler.java          # Byte streams, Character streams, StreamTokenizer, CSV I/O
    │       │   └── ConceptDemoRunner.java    # Live interactive CE3 syllabus demonstrator
    │       └── menu/                         # Interactive CLI menu system
    │           ├── MainMenu.java             # 11-option master interactive menu
    │           ├── StudentMenu.java          # Student CRUD UI
    │           ├── SubjectMenu.java          # Subject UI
    │           ├── MarksMenu.java            # Marks Entry UI
    │           ├── AttendanceMenu.java       # Attendance UI
    │           ├── PerformanceMenu.java      # Performance & Class stats UI
    │           ├── RankingMenu.java          # Leaderboard & Top-N UI
    │           ├── ReportMenu.java           # Formatted report cards & exports UI
    │           └── ImportExportMenu.java     # CSV / Byte Stream UI
    │
    └── test/java/com/studenttracker/
        └── AppTest.java                      # Comprehensive automated test suite (7/7 tests passing)
```

---

## 3. Manual Compilation and Execution (Without Scripts)

If you prefer running commands manually from Command Prompt or PowerShell:

### Step 1: Create Directories & Copy Properties
```cmd
mkdir target\classes
mkdir exports
copy /Y "src\main\resources\application.properties" "target\classes\"
```

### Step 2: Compile with `javac`
```cmd
javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes src\main\java\com\studenttracker\model\*.java src\main\java\com\studenttracker\exception\*.java src\main\java\com\studenttracker\database\*.java src\main\java\com\studenttracker\dao\*.java src\main\java\com\studenttracker\service\*.java src\main\java\com\studenttracker\concurrency\*.java src\main\java\com\studenttracker\util\*.java src\main\java\com\studenttracker\menu\*.java src\main\java\com\studenttracker\Main.java
```

### Step 3: Run with `java`
```cmd
java -cp "target\classes;lib\mysql-connector-j-8.3.0.jar" com.studenttracker.Main
```

### Step 4: Run the Automated Test Suite
```cmd
javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes src\main\java\com\studenttracker\model\*.java src\main\java\com\studenttracker\exception\*.java src\main\java\com\studenttracker\database\*.java src\main\java\com\studenttracker\dao\*.java src\main\java\com\studenttracker\service\*.java src\main\java\com\studenttracker\concurrency\*.java src\main\java\com\studenttracker\util\*.java src\main\java\com\studenttracker\menu\*.java src\main\java\com\studenttracker\Main.java src\test\java\com\studenttracker\AppTest.java
java -cp "target\classes;lib\mysql-connector-j-8.3.0.jar" com.studenttracker.AppTest
```

---

## 4. MySQL Database Configuration

1. **Start MySQL Server** (via MySQL Workbench, Services, or XAMPP).
2. **Import Database Schema & Sample Data**:
   ```sql
   source database/schema.sql;
   source database/sample_data.sql;
   ```
3. **Configure Credentials in `src/main/resources/application.properties`**:
   ```properties
   db.driver=com.mysql.cj.jdbc.Driver
   db.url=jdbc:mysql://localhost:3306/student_performance_tracker?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&createDatabaseIfNotExist=true
   db.user=root
   db.password=YOUR_MYSQL_PASSWORD
   ```
   *(If MySQL is not running or credentials differ, the application displays a clear connection notification upon launch and allows running in-memory Java syllabus demonstrations seamlessly).*

---

## 5. Main Menu Overview (11 Functional Options)

```
============================================================
               STUDENT PERFORMANCE TRACKER                  
          Java + MySQL + JDBC | CE3 Project Milestone       
============================================================
 Database Status: [CONNECTED (MySQL 3306)]
============================================================
 1.  Student Management
 2.  Subject Management
 3.  Marks Management
 4.  Attendance Management
 5.  Performance Analysis
 6.  Student Ranking
 7.  Generate Academic Reports
 8.  Search Student
 9.  Import / Export Records
 10. Java Concepts Demonstration
 11. Exit
============================================================
```

---

## 6. Official CE3 Syllabus Mapping

See [JAVA_CONCEPT_MAPPING.md](file:///c:/Users/pande/OneDrive/Desktop/Java%20Project/JAVA_CONCEPT_MAPPING.md) for the complete line-by-line mapping of all topics (OOP, Inheritance, Polymorphism, Multi-dimensional arrays, String Pool, Exception handling, Collections Framework, Multithreading, Inter-thread Communication `wait()`/`notifyAll()`, JDBC PreparedStatement, Stream API, Generics, and File Handling).
#   J A V A P R O  
 
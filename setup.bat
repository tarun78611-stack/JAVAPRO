@echo off
REM ====================================================================
REM SETUP SCRIPT: Student Performance Tracker
REM Chitkara University CE3 Project Milestone (Java 17 + MySQL JDBC)
REM Direct JDK 17 Compilation - Space-Safe & No Maven Required
REM ====================================================================

echo ====================================================================
echo        Setting Up Student Performance Tracker (CE3 Project)
echo ====================================================================
echo.

REM 1. Check Java JDK installation
echo [1/5] Checking Java Development Kit (JDK)...
where javac >nul 2>&1
if errorlevel 1 (
    echo [ERROR] 'javac' compiler was not found in your system PATH.
    echo Please install Java JDK 17 or higher and ensure it is added to your Environment Variables PATH.
    pause
    exit /b 1
)

javac -version
java -version
echo [OK] Java JDK is available and ready.
echo.

REM 2. Create required project directories
echo [2/5] Creating application directories...
if not exist "target\classes" mkdir target\classes
if not exist "exports" mkdir exports
if not exist "lib" mkdir lib
echo [OK] Directories verified (target\classes, exports, lib).
echo.

REM 3. Verify MySQL JDBC Connector Library
echo [3/5] Verifying MySQL JDBC Driver...
if not exist "lib\mysql-connector-j-8.3.0.jar" (
    echo [WARNING] lib\mysql-connector-j-8.3.0.jar not found!
    echo Attempting to download MySQL Connector/J...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar' -OutFile 'lib\mysql-connector-j-8.3.0.jar'"
    if errorlevel 1 (
        echo [ERROR] Failed to download MySQL Connector JAR. Please place mysql-connector-j-8.3.0.jar in the lib folder.
        pause
        exit /b 1
    )
)
echo [OK] MySQL Connector/J JDBC library found: lib\mysql-connector-j-8.3.0.jar
echo.

REM 4. Copy configuration file to classes output
echo [4/5] Syncing application configuration...
if exist "src\main\resources\application.properties" (
    copy /Y "src\main\resources\application.properties" "target\classes\" >nul
    echo [OK] application.properties loaded into target\classes.
) else (
    echo [WARNING] src\main\resources\application.properties not found.
)
echo.

REM 5. Compile all Java source files (Space-safe package-wildcard compilation)
echo [5/5] Compiling all Java source files with javac...
javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes src\main\java\com\studenttracker\model\*.java src\main\java\com\studenttracker\exception\*.java src\main\java\com\studenttracker\database\*.java src\main\java\com\studenttracker\dao\*.java src\main\java\com\studenttracker\service\*.java src\main\java\com\studenttracker\concurrency\*.java src\main\java\com\studenttracker\util\*.java src\main\java\com\studenttracker\menu\*.java src\main\java\com\studenttracker\Main.java
set COMPILE_STATUS=%errorlevel%

if %COMPILE_STATUS% neq 0 (
    echo [ERROR] Compilation failed. Please resolve the errors above.
    pause
    exit /b %COMPILE_STATUS%
)

echo [OK] Compilation successful! Zero errors.
echo.
echo ====================================================================
echo   SETUP COMPLETED SUCCESSFULLY!
echo   You can now launch the application by running: run.bat
echo ====================================================================
echo.
pause

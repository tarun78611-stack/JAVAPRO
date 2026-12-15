@echo off
REM ====================================================================
REM TEST SCRIPT: Run Automated Test Suite
REM Verifies all CE3 Java Concepts & Modules (JDK 17)
REM ====================================================================

title Student Performance Tracker - Test Suite

if not exist "target\classes" mkdir target\classes
if exist "src\main\resources\application.properties" (
    copy /Y "src\main\resources\application.properties" "target\classes\" >nul
)

echo Compiling source and test classes...
javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes src\main\java\com\studenttracker\model\*.java src\main\java\com\studenttracker\exception\*.java src\main\java\com\studenttracker\database\*.java src\main\java\com\studenttracker\dao\*.java src\main\java\com\studenttracker\service\*.java src\main\java\com\studenttracker\concurrency\*.java src\main\java\com\studenttracker\util\*.java src\main\java\com\studenttracker\menu\*.java src\main\java\com\studenttracker\Main.java src\test\java\com\studenttracker\AppTest.java

if errorlevel 1 (
    echo [ERROR] Test compilation failed.
    pause
    exit /b 1
)

echo Running Automated Test Suite...
java -cp "target\classes;lib\mysql-connector-j-8.3.0.jar" com.studenttracker.AppTest
pause

@echo off
REM ====================================================================
REM RUN SCRIPT: Student Performance Tracker
REM Chitkara University CE3 Project Milestone (Java 17 + MySQL JDBC)
REM Direct JDK execution without Maven
REM ====================================================================

title Student Performance Tracker - CE3 Project

REM Check if compilation is needed
if not exist "target\classes\com\studenttracker\Main.class" (
    echo Compiled classes not found. Running compilation first...
    if not exist "target\classes" mkdir target\classes
    if not exist "exports" mkdir exports
    if exist "src\main\resources\application.properties" (
        copy /Y "src\main\resources\application.properties" "target\classes\" >nul
    )
    javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes src\main\java\com\studenttracker\model\*.java src\main\java\com\studenttracker\exception\*.java src\main\java\com\studenttracker\database\*.java src\main\java\com\studenttracker\dao\*.java src\main\java\com\studenttracker\service\*.java src\main\java\com\studenttracker\concurrency\*.java src\main\java\com\studenttracker\util\*.java src\main\java\com\studenttracker\menu\*.java src\main\java\com\studenttracker\Main.java
    if errorlevel 1 (
        echo [ERROR] Compilation failed!
        pause
        exit /b 1
    )
)

REM Make sure latest properties are synced
if exist "src\main\resources\application.properties" (
    copy /Y "src\main\resources\application.properties" "target\classes\" >nul
)

REM Launch the console application
cls
java -cp "target\classes;lib\mysql-connector-j-8.3.0.jar" com.studenttracker.Main

if errorlevel 1 (
    echo.
    echo Application exited with an error.
    pause
)

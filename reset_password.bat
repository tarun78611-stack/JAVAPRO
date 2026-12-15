@echo off
REM ====================================================================
REM AUDITED & HARDENED MYSQL ROOT PASSWORD RESET (WINDOWS)
REM Invokes audited PowerShell recovery script with Administrator Rights
REM ====================================================================

title MySQL Root Password Reset - Audited
cd /d "%~dp0"

REM 1. Verify administrator privileges
net session >nul 2>&1
if errorlevel 1 (
    echo ====================================================================
    echo [ERROR] Administrator privileges are required to manage MySQL80 service.
    echo.
    echo Please right-click this file "reset_password.bat" and select:
    echo        "Run as administrator"
    echo ====================================================================
    echo.
    pause
    exit /b 1
)

REM 2. Run the audited PowerShell recovery script
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0reset_mysql_root.ps1"

echo.
pause

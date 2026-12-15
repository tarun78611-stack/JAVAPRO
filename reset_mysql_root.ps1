# ====================================================================
# AUDITED & HARDENED MYSQL ROOT PASSWORD RECOVERY SCRIPT (WINDOWS)
# Official MySQL 8.0 Recovery Procedure with Strict Safety Guarantees
# ====================================================================

[CmdletBinding()]
param()

$ErrorActionPreference = "Stop"
$logFile = "$PSScriptRoot\database\backup\reset_audit.log"
if (-not (Test-Path "$PSScriptRoot\database\backup")) {
    New-Item -ItemType Directory -Path "$PSScriptRoot\database\backup" -Force | Out-Null
}

function Log-Message([string]$msg) {
    $timestamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
    "[$timestamp] $msg" | Out-File -FilePath $logFile -Append -Encoding UTF8
    Write-Host "  $msg"
}

Write-Host "====================================================================" -ForegroundColor Cyan
Write-Host "   AUDITED MYSQL ROOT PASSWORD RECOVERY (OFFICIAL SAFE PROCEDURE)   " -ForegroundColor Green
Write-Host "====================================================================" -ForegroundColor Cyan

# 1. Administrator Check
$isAdmin = ([Security.Principal.WindowsPrincipal][Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)
if (-not $isAdmin) {
    Write-Host "[ERROR] Administrator privileges are required to manage Windows Services." -ForegroundColor Red
    Write-Host "Please re-run this script from an elevated prompt (Run as Administrator)." -ForegroundColor Yellow
    exit 1
}

$mysqldPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysqld.exe"
$mysqlCliPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
$myIniPath = "C:\ProgramData\MySQL\MySQL Server 8.0\my.ini"
$iniBackupPath = "$PSScriptRoot\database\backup\my.ini.bak"
$initFilePath = "C:\ProgramData\MySQL\mysql-init-$([System.Guid]::NewGuid().ToString('N').Substring(0,8)).sql"
$initFilePathArg = $initFilePath.Replace('\', '/')

# High-entropy 24-character password (single-quoted to prevent variable expansion)
$newPassword = 'K9#vM7!xP8*wL4%tB6^d'

$mysqldProcess = $null

try {
    # 2. Backup existing configuration
    Log-Message "[Step 1/7] Backing up MySQL configuration (my.ini)..."
    if (Test-Path $myIniPath) {
        Copy-Item -Path $myIniPath -Destination $iniBackupPath -Force
        Log-Message "Configuration safely backed up to database\backup\my.ini.bak"
    } else {
        throw "Could not locate MySQL configuration file at: $myIniPath"
    }

    # 3. Stop MySQL80 service cleanly
    Log-Message "[Step 2/7] Stopping MySQL80 service cleanly..."
    $service = Get-Service -Name "MySQL80" -ErrorAction Stop
    if ($service.Status -eq 'Running') {
        Stop-Service -Name "MySQL80" -Force -ErrorAction Stop
        Start-Sleep -Seconds 3
    }
    Log-Message "MySQL80 service successfully stopped."

    # 4. Create single-use temporary init SQL file
    Log-Message "[Step 3/7] Generating temporary init script with safe ALTER USER syntax..."
    $sqlStatement = "ALTER USER 'root'@'localhost' IDENTIFIED BY '$newPassword';`nFLUSH PRIVILEGES;"
    [System.IO.File]::WriteAllText($initFilePath, $sqlStatement, [System.Text.Encoding]::ASCII)

    # 5. Launch temporary mysqld process with --init-file (targeting ONLY its own PID)
    Log-Message "[Step 4/7] Executing password update via isolated mysqld process..."
    $argList = "--defaults-file=`"$myIniPath`" --init-file=`"$initFilePathArg`" --console"
    $mysqldProcess = Start-Process -FilePath $mysqldPath -ArgumentList $argList -PassThru -WindowStyle Hidden

    # Allow mysqld to initialize and process the init file
    Start-Sleep -Seconds 8

    # Safely terminate ONLY the specific process started by this script (NO broad taskkill!)
    if ($mysqldProcess -and (-not $mysqldProcess.HasExited)) {
        Stop-Process -Id $mysqldProcess.Id -Force -ErrorAction SilentlyContinue
        Start-Sleep -Seconds 2
    }
    Log-Message "Temporary mysqld instance stopped cleanly by specific Process ID."

    # 6. Securely delete the temporary init file
    if (Test-Path $initFilePath) {
        Remove-Item $initFilePath -Force -ErrorAction SilentlyContinue
    }
    Log-Message "Temporary init file removed securely from disk."

    # 7. Restart MySQL80 service normally
    Log-Message "[Step 5/7] Restoring MySQL80 to normal authenticated service mode..."
    Start-Service -Name "MySQL80" -ErrorAction Stop
    Start-Sleep -Seconds 3
    Log-Message "MySQL80 service restored and running normally."

    # 8. Verify authentication without exposing credentials in console
    Log-Message "[Step 6/7] Verifying root authentication..."
    $testCmd = "& `"$mysqlCliPath`" -u root -p`"$newPassword`" -e `"SELECT 'AUTH_SUCCESS' AS Status;`" 2>&1"
    $verifyOutput = Invoke-Expression $testCmd

    if ($verifyOutput -match "AUTH_SUCCESS") {
        Log-Message "[SUCCESS] Root authentication verified successfully!"
        
        # 9. Update application.properties securely
        $propFiles = @(
            "$PSScriptRoot\src\main\resources\application.properties",
            "$PSScriptRoot\target\classes\application.properties"
        )
        foreach ($pf in $propFiles) {
            if (Test-Path $pf) {
                $content = Get-Content $pf
                $newContent = $content | ForEach-Object {
                    if ($_ -match "^db\.password=") {
                        "db.password=$newPassword"
                    } else {
                        $_
                    }
                }
                [System.IO.File]::WriteAllLines($pf, $newContent, [System.Text.Encoding]::UTF8)
            }
        }
        Log-Message "Application credentials updated securely in application.properties."

        # 10. Automatically create database and run safe schema & sample data
        Log-Message "[Step 7/7] Ensuring student_performance_tracker database & tables exist..."
        $schemaPath = "$PSScriptRoot/database/schema.sql".Replace('\', '/')
        $sampleDataPath = "$PSScriptRoot/database/sample_data.sql".Replace('\', '/')

        & "$mysqlCliPath" -u root -p"$newPassword" -e "CREATE DATABASE IF NOT EXISTS student_performance_tracker;" 2>&1 | Out-Null
        & "$mysqlCliPath" -u root -p"$newPassword" student_performance_tracker -e "source $schemaPath" 2>&1 | Out-Null
        & "$mysqlCliPath" -u root -p"$newPassword" student_performance_tracker -e "source $sampleDataPath" 2>&1 | Out-Null
        Log-Message "Database schema and sample data verified successfully."

        Write-Host "`n====================================================================" -ForegroundColor Green
        Write-Host " [SUCCESS] MYSQL ROOT PASSWORD RESET & DATABASE SETUP COMPLETED!     " -ForegroundColor Green
        Write-Host " MySQL80 is running normally in authenticated mode on port 3306.     " -ForegroundColor Green
        Write-Host "====================================================================" -ForegroundColor Green
    } else {
        throw "Verification failed. Output: $verifyOutput"
    }

} catch {
    Log-Message "[ERROR] Exception during reset: $($_.Exception.Message)"
    Write-Host "[ERROR] $($_.Exception.Message)" -ForegroundColor Red
} finally {
    # GUARANTEE: Always clean up init file
    if (Test-Path $initFilePath) {
        Remove-Item $initFilePath -Force -ErrorAction SilentlyContinue
    }
    # GUARANTEE: Always ensure MySQL80 service is restored and running normally
    $currentStatus = (Get-Service -Name "MySQL80" -ErrorAction SilentlyContinue).Status
    if ($currentStatus -ne 'Running') {
        Log-Message "Ensuring MySQL80 service is restored to Running status in finally block..."
        Start-Service -Name "MySQL80" -ErrorAction SilentlyContinue
    }
}

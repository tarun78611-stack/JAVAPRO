# ============================================================
# One-Click PowerShell Runner for Student Performance Tracker
# ============================================================

Write-Host "============================================================" -ForegroundColor Cyan
Write-Host "  Building & Running Student Performance Tracker (CE3)      " -ForegroundColor Green
Write-Host "============================================================" -ForegroundColor Cyan

if (-not (Test-Path "target\classes")) { New-Item -ItemType Directory -Path "target\classes" | Out-Null }
if (-not (Test-Path "exports")) { New-Item -ItemType Directory -Path "exports" | Out-Null }

Write-Host "Compiling Java Sources..." -ForegroundColor Yellow
$sources = Get-ChildItem -Path src\main\java -Filter "*.java" -Recurse | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp "lib\mysql-connector-j-8.3.0.jar" -d target\classes $sources

if ($LASTEXITCODE -ne 0) {
    Write-Host "[ERROR] Compilation failed. Please verify JDK 17 installation." -ForegroundColor Red
    exit $LASTEXITCODE
}

Copy-Item -Path "src\main\resources\*" -Destination "target\classes\" -Recurse -Force
Write-Host "Starting Interactive Terminal Application..." -ForegroundColor Green
java -cp "target\classes;lib\mysql-connector-j-8.3.0.jar" com.studenttracker.Main

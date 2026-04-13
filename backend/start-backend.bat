@echo off
echo Starting E-Commerce Backend...
echo.
echo Prerequisites:
echo 1. MySQL should be running on localhost:3306
echo 2. Database 'ecommerce' should exist
echo 3. Maven should be installed and in PATH
echo.
echo If you see errors, please check the above requirements.
echo.

REM Try to find Maven
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Maven not found in PATH. Please install Maven or add it to your PATH.
    echo Download from: https://maven.apache.org/download.cgi
    echo.
    pause
    exit /b 1
)

echo Maven found. Starting backend...
mvn spring-boot:run

pause

@echo off
REM Robot Simulator - Windows Run Script
REM Usage: run.bat <input-file>
REM Example: run.bat examples\example1.txt

if not exist "target\robot-simulator-1.0.0.jar" (
    echo Building project...
    call mvn clean package -q
    if errorlevel 1 (
        echo Build failed. Please ensure Maven and Java 17+ are installed.
        exit /b 1
    )
)

if "%~1"=="" (
    java -jar target\robot-simulator-1.0.0.jar
) else (
    java -jar target\robot-simulator-1.0.0.jar "%~1"
)

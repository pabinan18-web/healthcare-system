@echo off
setlocal enabledelayedexpansion
set LOGFILE=app_log.txt

echo ========================================== > "%LOGFILE%"
echo NHS Healthcare Management System Launcher >> "%LOGFILE%"
echo ========================================== >> "%LOGFILE%"
echo. >> "%LOGFILE%"

echo Compiling...
echo Compiling... >> "%LOGFILE%"
javac -d bin -sourcepath src src/view/MainFrame.java >> "%LOGFILE%" 2>&1
if %errorlevel% neq 0 (
    echo Compilation failed! See %LOGFILE% for details.
    echo Compilation failed! See %LOGFILE% >> "%LOGFILE%"
    pause
    exit /b
)

echo. >> "%LOGFILE%"
echo Starting Application...
echo Starting Application... >> "%LOGFILE%"
java -cp bin view.MainFrame >> "%LOGFILE%" 2>&1

echo Application exited. >> "%LOGFILE%"
echo Full output saved to %LOGFILE%
pause

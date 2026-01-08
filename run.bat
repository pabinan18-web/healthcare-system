@echo off
echo Starting NHS Healthcare Management System...
echo.

if not exist bin (
    echo Compiled classes not found! Please run compile.bat first.
    pause
    exit
)

java -cp bin view.MainFrame

pause

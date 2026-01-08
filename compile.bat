@echo off
echo Compiling NHS Healthcare Management System...
echo.

if not exist bin mkdir bin

javac -d bin -sourcepath src src/model/*.java src/controller/*.java src/util/*.java src/view/*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation successful!
    echo.
    echo To run the application, execute: run.bat
) else (
    echo.
    echo Compilation failed! Please check the error messages above.
)

pause

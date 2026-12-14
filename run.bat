@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out @src\sources.txt
if errorlevel 1 (
    echo.
    echo Compilation failed. Check the Java error messages above.
    pause
    exit /b 1
)
java -cp out app.NexLibApp
pause

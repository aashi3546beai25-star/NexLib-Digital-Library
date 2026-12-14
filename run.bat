@echo off
setlocal EnableDelayedExpansion
cd /d "%~dp0"
if not exist out mkdir out
if exist out\sources.tmp del out\sources.tmp
for /R src %%f in (*.java) do (
    set "SOURCE=%%f"
    set "SOURCE=!SOURCE:\=/!"
    echo "!SOURCE!">>out\sources.tmp
)
javac -d out @out\sources.tmp
if errorlevel 1 (
    del out\sources.tmp
    echo.
    echo Compilation failed. Check the Java error messages above.
    pause
    exit /b 1
)
del out\sources.tmp
java -cp "out;lib\mysql-connector-j.jar" app.NexLibApp
pause

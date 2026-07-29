@echo off
REM Compiles PetFinder with the database drivers on the classpath.
cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo.
    echo   javac was not found. You need a JDK ^(not just a JRE^) on your PATH.
    echo   Install one from https://adoptium.net and try again.
    echo.
    if not "%1"=="nopause" pause
    exit /b 1
)

echo Compiling...
javac -encoding UTF-8 -cp ".;ojdbc8.jar;h2.jar" Start.java Class\*.java Frame\*.java
if errorlevel 1 (
    echo.
    echo   Compilation failed. See the errors above.
    if not "%1"=="nopause" pause
    exit /b 1
)

echo Done.
if not "%1"=="nopause" pause

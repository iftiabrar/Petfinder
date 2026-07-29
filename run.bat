@echo off
REM Starts PetFinder.
REM
REM The classpath below is the important part. Running "java Start" on its own
REM leaves the driver jars out, and every database call then fails with
REM "No suitable driver found".
cd /d "%~dp0"

if not exist "h2.jar" if not exist "ojdbc8.jar" (
    echo.
    echo   No database driver found in this folder.
    echo   Run setup.bat first - it downloads the small H2 driver,
    echo   which lets PetFinder run without installing a database.
    echo.
    pause
    exit /b 1
)

if not exist "Start.class" (
    echo Not compiled yet - compiling first...
    call "%~dp0compile.bat" nopause
    if errorlevel 1 exit /b 1
)

java -cp ".;ojdbc8.jar;h2.jar" Start

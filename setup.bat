@echo off
REM Downloads the H2 database driver so PetFinder can run without installing
REM anything. Run this once after cloning. About 2.5 MB.
cd /d "%~dp0"

if exist "h2.jar" (
    echo h2.jar is already here - nothing to do.
    echo Run run.bat to start PetFinder.
    pause
    exit /b 0
)

set H2URL=https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar

echo Downloading the H2 database driver...
curl -L -o h2.jar "%H2URL%" 2>nul
if not exist "h2.jar" (
    echo curl unavailable, trying PowerShell...
    powershell -NoProfile -Command "try { Invoke-WebRequest -Uri '%H2URL%' -OutFile 'h2.jar' } catch { exit 1 }"
)

if not exist "h2.jar" (
    echo.
    echo   Could not download h2.jar automatically.
    echo   Download it yourself from:
    echo     %H2URL%
    echo   and save it in this folder as h2.jar
    echo.
    pause
    exit /b 1
)

echo.
echo Done. Now run run.bat to start PetFinder.
pause

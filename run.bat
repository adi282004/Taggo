@echo off
setlocal enabledelayedexpansion

echo ===================================================
echo           Starting TagGo Desktop Application       
echo ===================================================

:: 1. Validate or Find a Working JAVA_HOME
set "VALID_JAVA=0"
if defined JAVA_HOME (
    if exist "%JAVA_HOME%\bin\java.exe" (
        set "VALID_JAVA=1"
    )
)

if "!VALID_JAVA!"=="0" (
    if exist "%USERPROFILE%\.antigravity-ide\extensions\redhat.java-1.56.0-win32-x64\jre\21.0.12.1-win32-x86_64\bin\java.exe" (
        set "JAVA_HOME=%USERPROFILE%\.antigravity-ide\extensions\redhat.java-1.56.0-win32-x64\jre\21.0.12.1-win32-x86_64"
        set "VALID_JAVA=1"
    ) else if exist "%USERPROFILE%\.antigravity-ide\extensions\redhat.java-1.55.0-win32-x64\jre\21.0.11-win32-x86_64\bin\java.exe" (
        set "JAVA_HOME=%USERPROFILE%\.antigravity-ide\extensions\redhat.java-1.55.0-win32-x64\jre\21.0.11-win32-x86_64"
        set "VALID_JAVA=1"
    )
)

if "!VALID_JAVA!"=="0" (
    echo [ERROR] No valid Java JDK found!
    echo Please make sure Java is installed.
    pause
    exit /b 1
)

set "PATH=%JAVA_HOME%\bin;%PATH%"

:: 2. Find Maven executable
set "MVN_CMD="
if exist "%USERPROFILE%\.maven\maven-3.9.15\bin\mvn.cmd" (
    set "MVN_CMD=%USERPROFILE%\.maven\maven-3.9.15\bin\mvn.cmd"
) else if exist "..\apache-maven-3.9.6\bin\mvn.cmd" (
    set "MVN_CMD=..\apache-maven-3.9.6\bin\mvn.cmd"
) else (
    where mvn >nul 2>nul
    if !errorlevel! equ 0 (
        set "MVN_CMD=mvn"
    )
)

if not defined MVN_CMD (
    echo [ERROR] Maven executable not found!
    echo Please ensure Maven is installed at %USERPROFILE%\.maven\maven-3.9.15
    pause
    exit /b 1
)

cd /d "%~dp0"
echo Using Java from: !JAVA_HOME!
echo Using Maven: !MVN_CMD!
echo.
call "!MVN_CMD!" javafx:run

if %errorlevel% neq 0 (
    echo.
    echo [INFO] Application exited with code %errorlevel%
    pause
)

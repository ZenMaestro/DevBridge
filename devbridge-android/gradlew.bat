@echo off
rem Gradle wrapper bootstrap for Windows — downloads Gradle 8.6 if missing
setlocal enableextensions enabledelayedexpansion

set SCRIPT_DIR=%~dp0
set GRADLE_VERSION=8.6
set GRADLE_PARENT=%SCRIPT_DIR%\.gradle\gradle-%GRADLE_VERSION%
set ZIP_PATH=%SCRIPT_DIR%\.gradle\gradle-%GRADLE_VERSION%-bin.zip

if not exist "%GRADLE_PARENT%\bin\gradle.bat" (
    echo Gradle %GRADLE_VERSION% not found. Downloading...
    if not exist "%SCRIPT_DIR%\.gradle" mkdir "%SCRIPT_DIR%\.gradle"
    powershell -Command "Try { Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile '%ZIP_PATH%' -UseBasicParsing } Catch { Exit 1 }"
    if errorlevel 1 (
        echo Failed to download Gradle distribution. Ensure Internet access.
        exit /b 1
    )
    echo Extracting...
    powershell -Command "Expand-Archive -Path '%ZIP_PATH%' -DestinationPath '%SCRIPT_DIR%\.gradle' -Force"
    if errorlevel 1 (
        echo Failed to extract Gradle distribution.
        exit /b 1
    )
)

set GRADLE_BIN=%GRADLE_PARENT%\bin\gradle.bat
if not exist "%GRADLE_BIN%" (
    echo Gradle executable not found after extraction: %GRADLE_BIN%
    exit /b 1
)

"%GRADLE_BIN%" %*

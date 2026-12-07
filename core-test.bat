@echo off
setlocal
rem Runs the JVM data-layer tests (no Android device involved).
set "ROOT=%~dp0"
cd /d "%ROOT%"

set "JDK17=C:\Work\tools\jdk17\jdk-17.0.20.1+1"
if not exist "%JDK17%\bin\java.exe" (
    echo ERROR: JDK 17 not found at %JDK17%
    exit /b 1
)
set "JAVA_HOME=%JDK17%"
set "PATH=%JAVA_HOME%\bin;%PATH%"
if not defined ANDROID_SDK_ROOT if exist "C:\Work\tools\androidsdk" set "ANDROID_SDK_ROOT=C:\Work\tools\androidsdk"

set "GRADLE_LOG=%TEMP%\ylight-core-test.log"
call "%ROOT%gradlew.bat" :core:test --console=plain --no-daemon %* > "%GRADLE_LOG%" 2>&1
set "RC=%ERRORLEVEL%"
type "%GRADLE_LOG%"
if not "%RC%"=="0" (
    echo.
    echo CORE TESTS FAILED. Log: %GRADLE_LOG%
    exit /b %RC%
)
echo.
echo Core tests passed.
exit /b 0

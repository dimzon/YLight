@echo off
setlocal

rem Builds the YLight debug APK and copies it to YLight-debug.apk in the repo root.
rem Extra arguments are passed to Gradle (for example: build-debug.bat :app:lintDebug).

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

if not exist "%ROOT%gradlew.bat" (
    echo ERROR: gradlew.bat not found in %ROOT%
    exit /b 1
)

echo Building YLight debug APK with %JAVA_HOME%
set "GRADLE_LOG=%TEMP%\ylight-debug-build.log"
call "%ROOT%gradlew.bat" :app:assembleDebug --console=plain --no-daemon %* > "%GRADLE_LOG%" 2>&1
set "BUILD_RC=%ERRORLEVEL%"
type "%GRADLE_LOG%"

if not "%BUILD_RC%"=="0" (
    echo.
    echo BUILD FAILED. Log: %GRADLE_LOG%
    exit /b %BUILD_RC%
)

set "APK=%ROOT%app\build\outputs\apk\debug\app-debug.apk"
if not exist "%APK%" (
    echo ERROR: Debug APK not found at %APK%
    exit /b 1
)

copy /Y "%APK%" "%ROOT%YLight-debug.apk" >nul
if errorlevel 1 (
    echo ERROR: Failed to copy the APK to %ROOT%YLight-debug.apk
    exit /b 1
)

echo.
echo Debug APK: %ROOT%YLight-debug.apk
exit /b 0

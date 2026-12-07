@echo off
setlocal

rem Builds the R8-minified release APK and copies it to YLight-release.apk in the repo root.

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

echo Building YLight release APK with %JAVA_HOME%
set "GRADLE_LOG=%TEMP%\ylight-release-build.log"
call "%ROOT%gradlew.bat" :app:assembleRelease --console=plain --no-daemon %* > "%GRADLE_LOG%" 2>&1
set "BUILD_RC=%ERRORLEVEL%"
type "%GRADLE_LOG%"

if not "%BUILD_RC%"=="0" (
    echo.
    echo BUILD FAILED. Log: %GRADLE_LOG%
    exit /b %BUILD_RC%
)

set "APK=%ROOT%app\build\outputs\apk\release\app-release.apk"
if not exist "%APK%" set "APK=%ROOT%app\build\outputs\apk\release\app-release-unsigned.apk"
if not exist "%APK%" (
    echo ERROR: Release APK not found
    exit /b 1
)

copy /Y "%APK%" "%ROOT%YLight-release.apk" >nul
if errorlevel 1 (
    echo ERROR: Failed to copy the APK to %ROOT%YLight-release.apk
    exit /b 1
)

echo.
echo Release APK: %ROOT%YLight-release.apk
exit /b 0

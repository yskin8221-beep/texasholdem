@echo off
chcp 65001 >nul
setlocal EnableDelayedExpansion

rem ============================================================
rem  Holdem GTO - Desktop QA / Debugging launcher
rem  Verify everything on PC without a phone.
rem
rem  [1] Android JVM unit tests          :app:testDebugUnitTest
rem  [2] Desktop QA (headless)           :desktopApp:run --args="--qa"
rem  [3] Android debug APK build         :app:assembleDebug
rem  [4] (optional) install+launch on a connected device/emulator
rem
rem  To debug the glossary tab in a PC window:
rem    gradlew.bat :desktopApp:run
rem ============================================================

cd /d "%~dp0"

if not defined JAVA_HOME (
    if exist "D:\AndroidDev\jdk\17" set "JAVA_HOME=D:\AndroidDev\jdk\17"
)
if not defined ANDROID_HOME (
    if exist "D:\AndroidDev\sdk" set "ANDROID_HOME=D:\AndroidDev\sdk"
)
if not defined ANDROID_SDK_ROOT set "ANDROID_SDK_ROOT=%ANDROID_HOME%"

echo.
echo === [1/4] Android unit tests (JVM) ===
call gradlew.bat :app:testDebugUnitTest --console=plain
if errorlevel 1 goto :fail

echo.
echo === [2/4] Desktop QA (headless, no window) ===
call gradlew.bat :desktopApp:run --args="--qa" --console=plain
if errorlevel 1 goto :fail

echo.
echo === [3/4] Android debug APK ===
call gradlew.bat :app:assembleDebug --console=plain
if errorlevel 1 goto :fail

echo.
echo === [4/4] Device install + launch glossary tab (optional) ===
set "ADB=%ANDROID_HOME%\platform-tools\adb.exe"
if not exist "!ADB!" set "ADB=adb"
"!ADB!" get-state >nul 2>&1
if errorlevel 1 (
    echo  [SKIP] No device/emulator connected. Connect a phone with USB debugging
    echo         or start an emulator from Android Studio Device Manager, then re-run.
    echo         For GUI-only checks: gradlew.bat :desktopApp:run
    goto :success
)

set "APK=%~dp0app\build\outputs\apk\debug\app-debug.apk"
if not exist "!APK!" (
    echo  [SKIP] APK not found: !APK!
    goto :success
)

"!ADB!" install -r "!APK!"
if errorlevel 1 goto :fail

rem Launch directly on the glossary tab (index 4) - useful for QA screenshots
"!ADB!" shell am force-stop io.holdemgto.solver
"!ADB!" shell am start -n io.holdemgto.solver/com.holdemgto.app.MainActivity --ei start_tab 4
echo  [OK] Installed and launched on the glossary tab. Use adb logcat for logs.

:success
echo.
echo === Desktop QA PASSED ===
echo  GUI debugging : gradlew.bat :desktopApp:run
echo  Android app   : run :app debug in Android Studio, or use the adb path above
endlocal
exit /b 0

:fail
echo.
echo === Desktop QA FAILED ===
endlocal
exit /b 1

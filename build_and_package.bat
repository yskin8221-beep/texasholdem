@echo off
chcp 65001 > nul
title Holdem GTO - Play Store AAB & APK 빌드
echo ===================================================
echo   Holdem GTO v2.1.0 - Play Store AAB 및 APK 빌드
echo ===================================================
echo.

set "JAVA_HOME=D:\AndroidDev\jdk\17"
set "ANDROID_HOME=D:\AndroidDev\sdk"
set "ANDROID_SDK_ROOT=D:\AndroidDev\sdk"
set "GRADLE_USER_HOME=D:\AndroidDev\gradle-home"
set "TEMP=D:\AndroidDev\tmp"
set "TMP=D:\AndroidDev\tmp"
set "PATH=%JAVA_HOME%\bin;%PATH%"

cd /d D:\HoldemGTO

echo [1/4] 단위 테스트 실행 중...
call gradlew.bat testDebugUnitTest --no-daemon
if errorlevel 1 (
    echo [오류] 단위 테스트 실패
    pause
    exit /b 1
)

echo [2/4] Release AAB(Play Store) + Debug/Release APK 빌드 중...
call gradlew.bat assembleDebug assembleRelease bundleRelease --no-daemon
if errorlevel 1 (
    echo [오류] Gradle 빌드 실패
    pause
    exit /b 1
)

echo [3/4] 배포 파일 복사 중...
if not exist "D:\HoldemGTO\dist" mkdir "D:\HoldemGTO\dist"
if not exist "D:\HoldemGTO\playstore" mkdir "D:\HoldemGTO\playstore"
del /Q "D:\HoldemGTO\dist\*.apk" 2>nul
del /Q "D:\HoldemGTO\playstore\*.aab" 2>nul
copy /Y "app\build\outputs\apk\release\app-release.apk" "D:\HoldemGTO\dist\HoldemGTO-v2.1.0-release.apk" > nul
copy /Y "app\build\outputs\apk\debug\app-debug.apk" "D:\HoldemGTO\dist\HoldemGTO-v2.1.0-debug.apk" > nul
copy /Y "app\build\outputs\bundle\release\app-release.aab" "D:\HoldemGTO\playstore\HoldemGTO-v2.1.0-playstore.aab" > nul

echo [4/4] 완료!
dir "D:\HoldemGTO\playstore\HoldemGTO-v2.1.0-playstore.aab"
dir "D:\HoldemGTO\dist\*.apk"
pause

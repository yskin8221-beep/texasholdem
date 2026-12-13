@echo off
chcp 65001 > nul
title Holdem GTO - USB 설치 및 자동 실행
echo ===================================================
echo   Holdem GTO 안드로이드 설치 및 실행 배치파일
echo ===================================================
echo.

set "SCRIPT_DIR=%~dp0"
set "APK_PATH=%SCRIPT_DIR%HoldemGTO-v2.0.0-release.apk"
if not exist "%APK_PATH%" set "APK_PATH=%SCRIPT_DIR%HoldemGTO-v2.0.0-debug.apk"

if not exist "%APK_PATH%" (
    echo [오류] APK 파일을 찾을 수 없습니다: %APK_PATH%
    pause
    exit /b 1
)

set "ADB_EXE=D:\AndroidDev\sdk\platform-tools\adb.exe"
if not exist "%ADB_EXE%" (
    for /f "delims=" %%i in ('where adb 2^>nul') do set "ADB_EXE=%%i"
)

if not exist "%ADB_EXE%" (
    echo [오류] adb.exe 를 찾을 수 없습니다. Android SDK platform-tools 경로를 확인하세요.
    pause
    exit /b 1
)

echo [1/3] 연결된 안드로이드 기기 / 에뮬레이터 확인 중...
"%ADB_EXE%" devices
echo.
echo * 스마트폰이 연결되지 않았다면:
echo   1) 스마트폰 설정 ^> 휴대전화 정보 ^> 소프트웨어 정보 ^> '빌드번호' 7회 터치
echo   2) 설정 ^> 개발자 옵션 ^> 'USB 디버깅' 켜기
echo   3) USB 케이블 연결 후 폰 화면의 'USB 디버깅 허용' 누르기
echo.

"%ADB_EXE%" wait-for-device
echo [2/3] APK 설치 중: %APK_PATH%
"%ADB_EXE%" install -r -d "%APK_PATH%"
if errorlevel 1 (
    echo [오류] APK 설치에 실패했습니다.
    pause
    exit /b 1
)

echo [3/3] Holdem GTO 앱 실행 중...
"%ADB_EXE%" shell am start -n io.holdemgto.solver/com.holdemgto.app.MainActivity
echo.
echo 완료! 스마트폰 화면을 확인하세요.
pause

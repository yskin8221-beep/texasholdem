@echo off
chcp 65001 > nul
title Holdem GTO - GitHub Push
echo ===================================================
echo   Holdem GTO GitHub 원격 저장소 푸시
echo   Target: https://github.com/yskin8221-beep/texasholdem.git
echo ===================================================
echo.

set "GIT_EXE=D:\AndroidDev\git\cmd\git.exe"
cd /d D:\HoldemGTO

echo * 처음 실행 시 GitHub 로그인 팝업이 뜹니다. 브라우저에서 로그인/승인을 완료해 주세요.
echo.
"%GIT_EXE%" push -u origin main --tags
if errorlevel 1 (
    echo.
    echo [오류] 푸시에 실패했습니다. GitHub 로그인 상태를 확인해 주세요.
    pause
    exit /b 1
)

echo.
echo [완료] GitHub 저장소에 업로드되었습니다!
echo 링크: https://github.com/yskin8221-beep/texasholdem
pause

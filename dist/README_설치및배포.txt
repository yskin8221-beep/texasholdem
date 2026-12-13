[Holdem GTO v2.0.1 (rev2) 안드로이드 실행 및 배포 안내]

■ 배포 파일 위치: D:\HoldemGTO\dist\
1. HoldemGTO-v2.0.1-release.apk  -> 정식 서명된 배포용 APK (스마트폰 직접 설치/공유 권장)
2. HoldemGTO-v2.0.1-debug.apk    -> 개발/테스트용 디버그 APK
3. install_and_run.bat           -> PC에서 USB 연결된 폰/에뮬레이터에 원클릭 설치 및 실행

■ Play Store 업로드용 파일: D:\HoldemGTO\playstore\HoldemGTO-v2.0.1-playstore.aab

--------------------------------------------------
[방법 1] 스마트폰에 파일 전송 후 바로 설치 (가장 간단)
1. HoldemGTO-v2.0.1-release.apk 파일을 스마트폰으로 전송 후 터치하여 설치합니다.
2. "출처를 알 수 없는 앱 설치 허용" 후 설치하고 Holdem GTO 아이콘을 실행합니다.

[방법 2] PC에서 USB 연결로 원클릭 설치 및 자동 실행
1. 스마트폰 개발자 옵션 > 'USB 디버깅' 켜기
2. D:\HoldemGTO\dist\install_and_run.bat 더블클릭

[방법 3] 소스 수정 후 재빌드 및 배포 파일 갱신
- D:\HoldemGTO\build_and_package.bat 더블클릭

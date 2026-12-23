# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

PICO나 Meta 등의 VR 헤드셋 또는 Android 기기에서 PC의 앱이나 웹 브라우저를 제어할 수 있습니다.
데스크톱 전체가 아니라 개별 창을 조작할 수 있습니다.
PCwindow는 [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ko.md)에 내장된 PC Window Server와 PC Browser Server용 2D Android 클라이언트입니다. 선택한 Windows 앱 창이나 내장 브라우저를 화면에 표시하고 제어할 수 있습니다.

## 다운로드

[최신 APK 다운로드](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## PC 연결 조건
무선 LAN 연결이 필요합니다.  
Android 기기(PICO 및 Meta 헤드셋 포함)와 Windows PC는 동일한 Wi-Fi 라우터에 연결되어 있어야 합니다.  
Android 스마트폰과 태블릿은 Wi-Fi에 연결되어 있어야 합니다.  
PC는 광인터넷을 사용하고 Android 기기는 모바일 데이터 네트워크를 사용하는 경우 연결할 수 없습니다.

## 연결

1. [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ko.md)를 실행합니다.
2. ChatR800ZZ for Windows에서 **WebXR Server/PC Server** 체크박스를 선택합니다.
3. ChatR800ZZ for Windows에서 **PC Window Server** 또는 **PC Browser Server**를 클릭합니다.
4. VR 헤드셋이나 Android 기기의 **PCwindow-ChatR800ZZ**에서 ChatR800ZZ for Windows에 표시된 WebXR URL을 입력합니다. 예를 들어 `192.168.1.102:8443`을 입력합니다.

IP 주소는 바뀔 수 있습니다. Wi-Fi 공유기나 PC를 다시 시작하면 URL이 변경될 수 있습니다.

## 이 앱의 대안

웹 브라우저에서도 HTTPS 인증서 경고를 수락하면 ChatR800ZZ에 연결할 수 있습니다.  
APK 버전에서는 이 과정이 필요하지 않습니다.  
웹 브라우저에서는 `https://192.168.1.104:8443/b/`와 같이 `https://`와 `/b/`를 입력해야 합니다.  
APK 버전에서는 이를 생략하고 `192.168.1.104:8443`만 입력할 수 있습니다.  

## 빌드

JDK 21과 Android SDK 36.1을 설치하고 Android Studio에서 프로젝트를 열거나, Windows에서 `gradlew.bat assembleDebug`를 실행합니다. 앱은 Android 10(API 29) 이상에서 작동합니다.

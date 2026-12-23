# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

Control PC applications or PC web browsers using a VR headset (such as a PICO or Meta device) or an Android device.
You can interact with individual windows rather than the entire desktop.
PCwindow is a 2D Android client for the PC Window Server and PC Browser Server built into [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README.md). It displays and controls a selected Windows app window or the built-in browser.

## Download

[Download the latest APK](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## PC Connection Requirements
A wireless LAN connection is required.  
Your Android device (including PICO and Meta headsets) and Windows PC must be connected to the same Wi-Fi router.  
Android smartphones and tablets must be connected via Wi-Fi.  
You cannot connect if your PC uses a fiber-optic internet connection while your Android device uses a mobile data connection.

## Connect

1. Launch [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README.md).
2. In ChatR800ZZ for Windows, check **WebXR Server/PC Server**.
3. In ChatR800ZZ for Windows, click **PC Window Server** or **PC Browser Server**.
4. In **PCwindow-ChatR800ZZ** on your VR headset or Android device, enter the WebXR URL shown in ChatR800ZZ for Windows, such as `192.168.1.102:8443`.

The IP address can change. Restarting your Wi-Fi router or PC may change the URL.

## Alternative to This App

You can also connect to ChatR800ZZ using a web browser by accepting the HTTPS certificate warning.  
The APK version does not require this step.  
In a web browser, you must include `https://` and `/b/`, as in `https://192.168.1.104:8443/b/`.  
In the APK version, you can omit them and simply enter `192.168.1.104:8443`.  

## Build

Open the project in Android Studio with JDK 21 and Android SDK 36.1 installed, or run `gradlew.bat assembleDebug` on Windows. The app requires Android 10 (API 29) or later.

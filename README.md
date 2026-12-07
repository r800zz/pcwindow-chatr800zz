# PCwindow-ChatR800ZZ

PCwindow is a 2D Android client for the PC Window Server and PC Browser Server built into [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ). It displays and controls a selected Windows app window or the built-in browser.

## Connect

Start PC Window Server or PC Browser Server in ChatR800ZZ on your Windows PC. Enter the HTTPS **Viewer URL** shown by ChatR800ZZ in the Android app. If ChatR800ZZ uses its own HTTPS certificate authority, the Android device must trust the CA from that PC.

## Build

Open the project in Android Studio with JDK 21 and Android SDK 36.1 installed, or run `gradlew.bat assembleDebug` on Windows. The app requires Android 10 (API 29) or later.

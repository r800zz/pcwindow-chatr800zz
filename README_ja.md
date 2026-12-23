# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

PICOやMetaなどのVRヘッドセット、またはAndroid端末から、PCのアプリやウェブブラウザーを操作できます。
操作の対象はデスクトップ全体ではなく、個別のウィンドウです。
PCwindowは、[ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ja.md)に内蔵されたPC Window ServerとPC Browser Server向けの2D Androidクライアントです。選んだWindowsアプリのウィンドウや内蔵ブラウザーを表示し、操作できます。

## ダウンロード

[最新版のAPKをダウンロード](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## PCとの接続条件
無線LAN接続をします。  
Android系デバイス(PICO/Metaを含む)とWindows PCが同じWi-Fiルーターに接続されている必要があります。  
Androidスマートフォン及びAndroidタブレットはWi-Fi接続する必要があります。  
PCが光ファイバー回線、Android端末がモバイル回線という組み合わせでは接続できません。

## 接続

1. [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ja.md)を起動します。
2. ChatR800ZZ for Windowsで、**WebXR Server/PC Server** のチェックボックスをオンにします。
3. ChatR800ZZ for Windowsで、**PC Window Server** または **PC Browser Server** をクリックします。
4. VRヘッドセットまたはAndroid端末の **PCwindow-ChatR800ZZ** で、ChatR800ZZ for Windowsに表示されたWebXRのURL（例 `192.168.1.102:8443`）を入力します。

IPアドレスは変わることがあります。Wi-FiルーターやPCを再起動すると、URLが変わる場合があります。

## このアプリの代替

ウェブブラウザーでも、HTTPS証明書の警告を承認することでChatR800ZZに接続できます。  
APK版ではこの操作は不要です。  
ウェブブラウザーでは、`https://192.168.1.104:8443/b/` のように `https://` と `/b/` を入力する必要があります。  
APK版では、`192.168.1.104:8443` のように省略できます。  

## ビルド

JDK 21とAndroid SDK 36.1を用意し、Android Studioでプロジェクトを開くか、Windowsで `gradlew.bat assembleDebug` を実行します。アプリの動作にはAndroid 10（API 29）以降が必要です。

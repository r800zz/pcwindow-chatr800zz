# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

你可以使用 PICO 或 Meta 等 VR 头显，或使用 Android 设备，控制电脑上的应用程序或网页浏览器。
你可以操作单个窗口，而不是整个桌面。
PCwindow 是一个 2D Android 客户端，用于连接 [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_zh.md) 内置的 PC Window Server 和 PC Browser Server。你可以查看并控制选定的 Windows 应用窗口或内置浏览器。

## 下载

[下载最新版 APK](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## PC 连接条件
需要使用无线局域网连接。  
Android 设备（包括 PICO 和 Meta 头显）和 Windows PC 必须连接到同一个 Wi-Fi 路由器。  
Android 智能手机和平板电脑必须通过 Wi-Fi 连接。  
如果 PC 使用光纤宽带，而 Android 设备使用移动数据网络，则无法连接。

## 连接

1. 启动 [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_zh.md)。
2. 在 ChatR800ZZ for Windows 中，勾选 **WebXR Server/PC Server**。
3. 在 ChatR800ZZ for Windows 中，点击 **PC Window Server** 或 **PC Browser Server**。
4. 在 VR 头显或 Android 设备上打开 **PCwindow-ChatR800ZZ**，输入 ChatR800ZZ for Windows 显示的 WebXR URL，例如 `192.168.1.102:8443`。

IP 地址可能会变化。重启 Wi-Fi 路由器或电脑后，URL 可能会改变。

## 此应用的替代方案

您也可以使用网页浏览器，接受 HTTPS 证书警告后连接到 ChatR800ZZ。  
APK 版本无需此操作。  
在网页浏览器中，必须输入 `https://` 和 `/b/`，例如 `https://192.168.1.104:8443/b/`。  
在 APK 版本中，可以省略这两部分，直接输入 `192.168.1.104:8443`。  

## 构建

安装 JDK 21 和 Android SDK 36.1 后，在 Android Studio 中打开项目，或在 Windows 上运行 `gradlew.bat assembleDebug`。应用要求 Android 10（API 29）或更高版本。

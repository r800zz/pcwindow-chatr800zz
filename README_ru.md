# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

Управляйте приложениями и веб-браузерами на ПК с VR-гарнитуры, например PICO или Meta, либо с устройства Android.
Управление применяется к отдельным окнам, а не ко всему рабочему столу.
PCwindow — это 2D-клиент для Android, который подключается к PC Window Server и PC Browser Server, встроенным в [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ru.md). Он отображает выбранное окно приложения Windows или встроенный браузер и позволяет ими управлять.

## Скачать

[Скачать последнюю версию APK](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## Условия подключения к ПК
Требуется подключение по беспроводной локальной сети.  
Устройство Android (включая гарнитуры PICO и Meta) и ПК с Windows должны быть подключены к одному и тому же Wi-Fi-роутеру. Смартфоны и планшеты Android необходимо подключить по Wi-Fi.  
Подключение невозможно, если ПК использует оптоволоконный интернет, а устройство Android — мобильный интернет.

## Подключение

1. Запустите [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_ru.md).
2. В ChatR800ZZ for Windows установите флажок **WebXR Server/PC Server**.
3. В ChatR800ZZ for Windows нажмите **PC Window Server** или **PC Browser Server**.
4. В **PCwindow-ChatR800ZZ** на VR-гарнитуре или устройстве Android введите URL WebXR, который показывает ChatR800ZZ for Windows, например `192.168.1.102:8443`.

IP-адрес может меняться. После перезагрузки Wi-Fi-роутера или ПК URL может измениться.

## Альтернатива этому приложению

Вы также можете подключиться к ChatR800ZZ через веб-браузер, приняв предупреждение о сертификате HTTPS.  
В версии APK этот шаг не требуется.  
В веб-браузере необходимо указывать `https://` и `/b/`, например `https://192.168.1.104:8443/b/`.  
В версии APK их можно опустить и ввести только `192.168.1.104:8443`.  

## Сборка

Установите JDK 21 и Android SDK 36.1, затем откройте проект в Android Studio или выполните `gradlew.bat assembleDebug` в Windows. Для приложения требуется Android 10 (API 29) или более поздняя версия.

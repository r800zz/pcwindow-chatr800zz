# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

Puedes controlar aplicaciones o navegadores web del PC desde un visor de realidad virtual, como uno de PICO o Meta, o desde un dispositivo Android.
Puedes interactuar con ventanas individuales en lugar de controlar todo el escritorio.
PCwindow es un cliente 2D para Android que se conecta a PC Window Server y PC Browser Server, integrados en [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_es.md). Permite ver y controlar la ventana de una aplicación de Windows que elijas o el navegador integrado.

## Descarga

[Descargar el APK más reciente](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## Requisitos de conexión al PC
Se requiere una conexión de red local inalámbrica.  
El dispositivo Android (incluidos los visores PICO y Meta) y el PC con Windows deben estar conectados al mismo router Wi-Fi.  
Los teléfonos y las tabletas Android deben conectarse mediante Wi-Fi.  
No es posible establecer la conexión si el PC utiliza una conexión de fibra óptica y el dispositivo Android utiliza datos móviles.

## Conexión

1. Abre [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_es.md).
2. En ChatR800ZZ for Windows, marca la casilla **WebXR Server/PC Server**.
3. En ChatR800ZZ for Windows, haz clic en **PC Window Server** o **PC Browser Server**.
4. En **PCwindow-ChatR800ZZ**, desde el visor de realidad virtual o dispositivo Android, introduce la URL de WebXR que muestra ChatR800ZZ for Windows, por ejemplo, `192.168.1.102:8443`.

La dirección IP puede cambiar. Si reinicias el router Wi-Fi o el PC, es posible que cambie la URL.

## Alternativa a esta aplicación

También puede conectarse a ChatR800ZZ mediante un navegador web aceptando la advertencia del certificado HTTPS.  
La versión APK no requiere este paso.  
En un navegador web, debe incluir `https://` y `/b/`, como en `https://192.168.1.104:8443/b/`.  
En la versión APK, puede omitirlos e introducir solo `192.168.1.104:8443`.  

## Compilación

Con JDK 21 y Android SDK 36.1 instalados, abre el proyecto en Android Studio o ejecuta `gradlew.bat assembleDebug` en Windows. La aplicación requiere Android 10 (API 29) o una versión posterior.

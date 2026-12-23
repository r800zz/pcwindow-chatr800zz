# PCwindow-ChatR800ZZ for PICO/Meta/Android

[English](README.md) | [Русский](README_ru.md) | [Español](README_es.md) | [ภาษาไทย](README_th.md) | [中文](README_zh.md) | [한국어](README_ko.md) | [日本語](README_ja.md)

ควบคุมแอปพลิเคชันหรือเว็บเบราว์เซอร์บนพีซีจากแว่น VR เช่น อุปกรณ์ของ PICO หรือ Meta หรือจากอุปกรณ์ Android
คุณสามารถโต้ตอบกับหน้าต่างแต่ละหน้าต่างได้ แทนที่จะโต้ตอบกับเดสก์ท็อปทั้งหมด
PCwindow เป็นไคลเอนต์ Android แบบ 2D สำหรับ PC Window Server และ PC Browser Server ที่มีอยู่ใน [ChatR800ZZ](https://github.com/r800zz/ChatR800ZZ/blob/main/README_th.md) ใช้ดูและควบคุมหน้าต่างแอป Windows ที่เลือกหรือเว็บเบราว์เซอร์ในตัวได้

## ดาวน์โหลด

[ดาวน์โหลด APK เวอร์ชันล่าสุด](https://github.com/r800zz/pcwindow-chatr800zz/releases/latest)

## เงื่อนไขการเชื่อมต่อกับพีซี
ต้องใช้การเชื่อมต่อผ่านเครือข่าย LAN ไร้สาย  
อุปกรณ์ Android (รวมถึงแว่น VR ของ PICO และ Meta) และพีซี Windows ต้องเชื่อมต่อกับเราเตอร์ Wi-Fi ตัวเดียวกัน  
สมาร์ทโฟนและแท็บเล็ต Android ต้องเชื่อมต่อผ่าน Wi-Fi  
ไม่สามารถเชื่อมต่อได้หากพีซีใช้อินเทอร์เน็ตผ่านใยแก้วนำแสง แต่อุปกรณ์ Android ใช้อินเทอร์เน็ตผ่านเครือข่ายมือถือ

## การเชื่อมต่อ

1. เปิด [ChatR800ZZ for Windows](https://github.com/r800zz/ChatR800ZZ/blob/main/README_th.md)
2. ใน ChatR800ZZ for Windows ให้ทำเครื่องหมายในช่อง **WebXR Server/PC Server**
3. ใน ChatR800ZZ for Windows ให้คลิก **PC Window Server** หรือ **PC Browser Server**
4. ใน **PCwindow-ChatR800ZZ** บนแว่น VR หรืออุปกรณ์ Android ให้ป้อน URL ของ WebXR ที่แสดงใน ChatR800ZZ for Windows เช่น `192.168.1.102:8443`

ที่อยู่ IP อาจเปลี่ยนได้ เมื่อรีสตาร์ตเราเตอร์ Wi-Fi หรือพีซี URL อาจเปลี่ยน

## ทางเลือกนอกเหนือจากแอปนี้

คุณสามารถเชื่อมต่อกับ ChatR800ZZ ผ่านเว็บเบราว์เซอร์ได้เช่นกัน โดยยอมรับคำเตือนเกี่ยวกับใบรับรอง HTTPS  
เวอร์ชัน APK ไม่จำเป็นต้องทำขั้นตอนนี้  
เมื่อใช้เว็บเบราว์เซอร์ คุณต้องระบุ `https://` และ `/b/` เช่น `https://192.168.1.104:8443/b/`  
ในเวอร์ชัน APK คุณสามารถละส่วนเหล่านี้และป้อนเพียง `192.168.1.104:8443` ได้  

## การบิลด์

ติดตั้ง JDK 21 และ Android SDK 36.1 แล้วเปิดโปรเจกต์ใน Android Studio หรือรัน `gradlew.bat assembleDebug` บน Windows แอปต้องใช้ Android 10 (API 29) ขึ้นไป

<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.3.6</h1>
  <p><b>Fix thông báo Google Play Services, GPS/Find My Device liên tục & Tích hợp SetEdit cho Xiaomi (MIUI / HyperOS)</b><br/>
  <i>Google Play Services FCM diagnostics, continuous GPS/Find Hub keep-alive & built-in SetEdit for Xiaomi China ROMs</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.3.6-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/License-100%25%20Free-2EA043?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu
**FCM Zero v1.3.6** được thiết kế theo triết lý **tinh gọn chuẩn SetEdit**: không yêu cầu ADB/Shizuku, không kích hoạt khóa *Cài đặt bị hạn chế (Restricted settings)* khi cài file APK ngoài, không xung đột với ứng dụng Ngân hàng / VNeID và **0% hao pin nền**. Ứng dụng tập trung duy trì kết nối liên tục cho **Google Play Services (FCM)** và **định vị GPS / Trung tâm tìm thiết bị (Find My Device)** qua khóa hệ thống **`MILLET_NO_RESTRICT_APP`**, đồng thời tích hợp sẵn trình chỉnh sửa **SetEdit** ngay cạnh Trang chủ.

### ✨ Tính năng nổi bật (v1.3.6)
* **Không bị khóa quyền Sideload như SetEdit:** Loại bỏ toàn bộ quyền nhạy cảm gây chặn trên HyperOS; người dùng có thể cấp quyền *Sửa cài đặt hệ thống (Modify system settings)* ngay lần đầu mở app mà không bị làm mờ công tắc.
* **Mở Chẩn đoán FCM thật (`mtalk.google.com:5228`) & Fix GPS / Find My Device liên tục:**
  * Mở thẳng trang **FCM Diagnostics** ẩn bên trong Google Play Services để kiểm tra trực tiếp trạng thái kết nối máy chủ `mtalk.google.com`.
  * Tự động bảo vệ trọn bộ `com.google.android.gms`, `com.google.android.gms.persistent`, `com.google.android.gsf`, `com.google.android.location`, `com.android.location.fused` và `com.google.android.apps.adm` trong `MILLET_NO_RESTRICT_APP` giúp nhận full thông báo Google và chia sẻ vị trí liên tục 24/7 không bị ngắt quãng.
* **Quản lý danh sách `com.*` & Tích hợp sẵn SetEdit (4 Tab: Trang chủ | SetEdit | Thiết bị | Ủng hộ):**
  * Tick chọn các gói `com.*` trên **Trang chủ** để ghi đè ngay lập tức vào `MILLET_NO_RESTRICT_APP`, hoặc chạm vào từng app để mở nhanh trang cài đặt thủ công (Pin không hạn chế / Tự khởi chạy).
  * Chuyển sang tab **SetEdit** kế bên để xem, tìm kiếm, thêm mới và sửa trực tiếp các khóa trong bảng **`System` (`Settings.System`)**, **`Global`** và **`Secure`** ngay bên trong ứng dụng.
* **Đa ngôn ngữ & Hỗ trợ VietQR trực tiếp:** Tự động nhận diện 8 ngôn ngữ theo hệ thống (`system_locales`) và gửi thẳng mã QR vào MoMo, ZaloPay hoặc ứng dụng ngân hàng.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải & Cài đặt:** Vào mục **Releases** bên cột phải để tải file `FCM-Zero-v1.3.6.apk` và cài lên điện thoại.
2. **Cấp quyền cơ bản cho FCM Zero:** Mở app -> bật **Sửa cài đặt hệ thống (Modify system settings)**, **Không hạn chế pin** và **Tự khởi chạy**.
3. **Kiểm tra FCM & Quản lý ứng dụng:** Nhấn **Mở Chẩn đoán FCM (mtalk.google.com)** ở Trang chủ để xem trạng thái `Server: Connected`, tick chọn các gói `com.*` muốn giữ chạy nền, hoặc mở tab **SetEdit** để tinh chỉnh thủ công các khóa hệ thống.

---

## 🇬🇧 English

### 💡 Overview
**FCM Zero v1.3.6** follows **SetEdit's clean, non-restricted permission architecture**: zero ADB/Shizuku overhead, no Android sideload "Restricted settings" lock, 100% safe for Banking/e-ID apps, and **0% background battery drain**. It keeps **Google Play Services (FCM)** and **continuous GPS / Find My Device location sharing** alive via **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) while embedding a full **SetEdit** database editor right next to the Home tab.

### ✨ Key Features (v1.3.6)
* **Sideload-Friendly Permissions:** Uses clean `WRITE_SETTINGS` declarations so HyperOS never locks out the permission toggle on first install.
* **Native `mtalk.google.com:5228` FCM Diagnostics & Continuous GPS/Find Hub Protection:** Launches Google Play Services' native FCM Diagnostics screen and automatically protects `gms`, `gms.persistent`, `gsf`, `location.fused`, and `apps.adm` inside `MILLET_NO_RESTRICT_APP`.
* **Live `com.*` Whitelist & Built-in SetEdit (4 Tabs: Home | SetEdit | Device | Donate):** Toggle `com.*` packages directly into `MILLET_NO_RESTRICT_APP` on the Home tab, or browse and edit `System`, `Global`, and `Secure` tables in the built-in **SetEdit** tab.
* **8-Language Auto-Localization & Direct QR Sharing:** Automatically adapts to device `system_locales` across 8 languages and shares QR codes directly to Vietnamese banking apps and e-wallets.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.3.6.apk` from the **Releases** sidebar and install it on your Xiaomi device.
2. **Grant Core Permissions:** Enable **Modify system settings**, **No battery restrictions**, and **Autostart** for FCM Zero.
3. **Verify FCM & Edit System Settings:** Tap **Open FCM Diagnostics (mtalk.google.com)** on the Home tab to verify `Server: Connected`, check `com.*` apps to update `MILLET_NO_RESTRICT_APP`, or use the **SetEdit** tab to inspect and edit system settings.

---

### 🙏 Credits & License
* **Core Concept & Architecture Inspiration:** Inspired by **FCM Guard**, **HHTool** & **SetEdit**.
* **UI Design & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

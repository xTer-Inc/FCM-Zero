<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.1.0</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Quiet FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.1.0-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** được phát triển dựa trên ý tưởng cốt lõi từ **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại và tích hợp sẵn công cụ **Gỡ lỗi không dây (Wireless ADB)** trực tiếp bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy** và **không cần cài thêm ứng dụng trung gian (như Shizuku)**.

### ✨ Tính năng nổi bật (v1.1.0)
* **Ghép nối Gỡ lỗi không dây trực tiếp trên thông báo (Direct Reply):** Tự động dò tìm dịch vụ ghép nối mDNS và đẩy thông báo có sẵn ô nhập liệu ngay trên thanh trạng thái. Bạn chỉ cần nhập mã 6 số trực tiếp trên thông báo khi đang ở trong Cài đặt, loại bỏ hoàn toàn lỗi mã bị reset khi chuyển ứng dụng.
* **Fix cơ chế Millet (`millet_no_restrict`):** Tự động thêm Google Play Services (`com.google.android.gms`), CH Play (`com.android.vending`), FCM Zero và các ứng dụng bạn chọn vào danh sách trắng không bị hệ thống đóng băng.
* **Cấp Full Quyền 1 Chạm:** Tick chọn các ứng dụng cần fix (Messenger, Zalo, Telegram, Gmail...) và bấm 1 nút để tự động chạy lệnh gỡ giới hạn pin Doze, bật chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`) và mở full quyền thông báo.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Sau khi cấp quyền xong, ứng dụng tự động ngắt kết nối ADB và mở lối tắt để tắt **Gỡ lỗi không dây**. Nhờ giữ sẵn quyền `WRITE_SECURE_SETTINGS`, FCM Zero vẫn tự động duy trì danh sách trắng 24/7 mà không làm ảnh hưởng đến các ứng dụng ngân hàng hay VNeID.
* **Giám sát & Đánh thức FCM:** Theo dõi trạng thái bảo vệ theo thời gian thực, hỗ trợ gửi tín hiệu đánh thức nhịp tim FCM (`Wake FCM now`) và mở trình chẩn đoán hệ thống (`FCM Diagnostics`).

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.1.0.apk` và cài đặt lên điện thoại.
2. **Bật Gỡ lỗi không dây & Ghép nối qua thông báo:**
   * Mở **FCM Zero** -> cấp quyền hiển thị thông báo cho ứng dụng, sau đó nhấn vào thẻ **Kết nối Gỡ lỗi không dây** ở tab **Trang chủ (Fix)**.
   * Vào **Cài đặt -> Cài đặt bổ sung -> Tùy chọn nhà phát triển**, bật **Gỡ lỗi không dây (Wireless debugging)** và **Gỡ lỗi USB (Cài đặt bảo mật)**.
   * Nhấn vào dòng *Gỡ lỗi không dây* -> chọn **Ghép nối thiết bị bằng mã ghép nối**.
   * Kéo thanh thông báo xuống ngay tại màn hình Cài đặt, bấm **Nhập mã ghép nối** trên thông báo của FCM Zero, điền mã 6 số và bấm gửi (hệ thống tự nhận diện cổng Port).
3. **Chọn ứng dụng & Fix tự động:**
   * Quay lại **FCM Zero**, tick chọn các ứng dụng hay bị trễ thông báo và nhấn **Tự động cấp Full Quyền**.
   * Đảm bảo bật **Tự khởi chạy** và **Không hạn chế pin** cho chính ứng dụng FCM Zero.
4. **Tắt Gỡ lỗi không dây (Quan trọng):**
   * Ngay khi tiến trình báo hoàn tất 100%, nhấn nút trên hộp thoại cảnh báo để mở *Tùy chọn nhà phát triển* và **gạt TẮT Gỡ lỗi không dây** (cùng Tùy chọn nhà phát triển nếu cần) để sử dụng ứng dụng Ngân hàng và VNeID bình thường.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** is inspired by the core architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI and a built-in **Local Wireless ADB** engine.

It solves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access** or external helper apps like Shizuku.

### ✨ Key Features (v1.1.0)
* **Direct-Reply Notification Pairing:** Automatically detects `_adb-tls-pairing._tcp` via mDNS and posts an inline-reply notification. Enter the 6-digit pairing code directly from the notification shade while staying inside Android Developer Options so the pairing code never resets.
* **Xiaomi Millet Bypass (`millet_no_restrict`):** Automatically injects `com.google.android.gms`, `com.android.vending`, `com.xter.fcmzero`, and your selected apps into Xiaomi's system no-restrict whitelist.
* **1-Click Full Permissions:** Select the apps you want to fix and tap one button to automatically grant `POST_NOTIFICATIONS`, disable Doze battery optimization (`deviceidle whitelist`), and allow background execution (`RUN_IN_BACKGROUND`, `AUTO_START`).
* **Banking & e-ID Safe:** Once permissions are applied, FCM Zero immediately closes the local ADB socket and prompts you to turn off **Wireless Debugging**. By retaining `WRITE_SECURE_SETTINGS`, FCM Zero continues maintaining the whitelist silently via `ContentObserver` and `WorkManager` with Wireless Debugging turned OFF.
* **FCM Keep-Alive & Diagnostics:** Features a persistent foreground service, instant FCM heartbeat wake-up (`GTALK_HEARTBEAT` / `MCS`), and direct access to system `GcmDiagnostics`.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.1.0.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Wireless Debugging Pairing via Notification:**
   * Open **FCM Zero** -> allow notifications, then tap the Wireless ADB banner on the **Home** tab.
   * Go to **Settings -> Additional settings -> Developer options**, temporarily enable **Wireless debugging** and **USB debugging (Security settings)**.
   * Tap *Pair device with pairing code*, pull down the notification shade without leaving Settings, tap **Enter Pairing Code** on the FCM Zero notification, and submit the 6-digit code.
3. **Select Apps & Auto-Fix:**
   * Return to **FCM Zero**, check the apps experiencing delayed notifications, and tap **Apply Full Permissions & Fix Now**.
   * Ensure **Autostart** and **No battery restrictions** are enabled for FCM Zero itself.
4. **Disable Wireless Debugging (Important):**
   * As soon as the fix completes, tap the button on the security dialog to open *Developer options* and **turn OFF Wireless debugging** so banking apps and government e-ID apps function normally.

---

### 🙏 Credits & License
* **Core Concept & Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

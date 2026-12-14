<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.1.1</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Quiet FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.1.1-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** được phát triển dựa trên ý tưởng cốt lõi từ **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại và tích hợp sẵn công cụ **Gỡ lỗi không dây (Wireless ADB)** cùng tùy chọn dự phòng **Shizuku** ngay bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy**.

### ✨ Tính năng nổi bật (v1.1.1)
* **Ghép nối Gỡ lỗi không dây trực tiếp trên thông báo (Direct Reply):** Tự động dò tìm cổng mDNS mới nhất và đẩy thông báo có sẵn ô nhập liệu ngay trên thanh trạng thái. Bạn chỉ cần nhập mã 6 số trực tiếp trên thông báo khi đang ở trong Cài đặt, loại bỏ hoàn toàn lỗi mã bị reset khi chuyển ứng dụng.
* **Hỗ trợ dự phòng qua Shizuku 1 chạm:** Tích hợp sẵn kết nối Shizuku để cấp quyền tức thì nếu thiết bị đã kích hoạt sẵn Shizuku.
* **Fix cơ chế Millet (`millet_no_restrict`):** Tự động thêm Google Play Services (`com.google.android.gms`), CH Play (`com.android.vending`), FCM Zero và các ứng dụng bạn chọn vào danh sách trắng không bị hệ thống đóng băng.
* **Cấp Full Quyền 1 Chạm:** Tick chọn các ứng dụng cần fix (Messenger, Zalo, Telegram, Gmail...) và bấm 1 nút để tự động chạy lệnh gỡ giới hạn pin Doze, bật chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`) và mở full quyền thông báo.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Sau khi cấp quyền xong, ứng dụng tự động ngắt kết nối ADB và mở lối tắt để tắt **Gỡ lỗi không dây**. Nhờ giữ sẵn quyền `WRITE_SECURE_SETTINGS`, FCM Zero vẫn tự động duy trì danh sách trắng 24/7 mà không làm ảnh hưởng đến các ứng dụng ngân hàng hay VNeID.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.1.1.apk` và cài đặt lên điện thoại.
2. **Kết nối quyền hệ thống (Chọn 1 trong 2 cách):**
   * **Cách 1 – Dùng Gỡ lỗi không dây tích hợp:** Mở **FCM Zero** -> nhấn thẻ **Kết nối Gỡ lỗi không dây**. Vào **Cài đặt -> Cài đặt bổ sung -> Tùy chọn nhà phát triển**, bật **Gỡ lỗi không dây** và **Gỡ lỗi USB (Cài đặt bảo mật)** -> chọn *Ghép nối thiết bị bằng mã ghép nối* -> kéo thanh thông báo xuống nhập mã 6 số.
   * **Cách 2 – Dùng Shizuku dự phòng:** Nếu đã bật sẵn Shizuku trên máy, nhấn nút **Kết nối qua Shizuku** ngay trên màn hình chính và bấm Cho phép.
3. **Chọn ứng dụng & Fix tự động:**
   * Tick chọn các ứng dụng hay bị trễ thông báo và nhấn **Tự động cấp Full Quyền**.
   * Đảm bảo bật **Tự khởi chạy** và **Không hạn chế pin** cho chính ứng dụng FCM Zero.
4. **Tắt Gỡ lỗi không dây (Quan trọng):**
   * Ngay khi tiến trình báo hoàn tất 100%, nhấn nút trên hộp thoại cảnh báo để mở *Tùy chọn nhà phát triển* và **gạt TẮT Gỡ lỗi không dây** (cùng Tùy chọn nhà phát triển nếu cần) để sử dụng ứng dụng Ngân hàng và VNeID bình thường.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** is inspired by the core architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI, a built-in **Local Wireless ADB** engine, and a 1-tap **Shizuku** fallback option.

It solves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access**.

### ✨ Key Features (v1.1.1)
* **Direct-Reply Notification Pairing:** Automatically tracks the latest `_adb-tls-pairing._tcp` mDNS port and posts an inline-reply notification. Enter the 6-digit pairing code directly from the notification shade while staying inside Android Developer Options so the code never resets.
* **1-Tap Shizuku Fallback:** Seamlessly works with Shizuku as an instant alternative if Shizuku is already running on your device.
* **Xiaomi Millet Bypass (`millet_no_restrict`):** Automatically injects `com.google.android.gms`, `com.android.vending`, `com.xter.fcmzero`, and your selected apps into Xiaomi's system no-restrict whitelist.
* **1-Click Full Permissions:** Select the apps you want to fix and tap one button to automatically grant `POST_NOTIFICATIONS`, disable Doze battery optimization (`deviceidle whitelist`), and allow background execution (`RUN_IN_BACKGROUND`, `AUTO_START`).
* **Banking & e-ID Safe:** Once permissions are applied, FCM Zero immediately closes the local ADB socket and prompts you to turn off **Wireless Debugging**. By retaining `WRITE_SECURE_SETTINGS`, FCM Zero continues maintaining the whitelist silently via `ContentObserver` and `WorkManager` with Wireless Debugging turned OFF.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.1.1.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Grant Elevated Access (Choose either method):**
   * **Method 1 – Built-in Wireless ADB:** Open **FCM Zero** -> tap the Wireless ADB banner. Go to **Settings -> Additional settings -> Developer options**, temporarily enable **Wireless debugging** and **USB debugging (Security settings)** -> tap *Pair device with pairing code* -> pull down the notification shade and submit the 6-digit code.
   * **Method 2 – Shizuku Fallback:** Tap **Connect via Shizuku** on the Home screen if Shizuku is already active.
3. **Select Apps & Auto-Fix:**
   * Check the apps experiencing delayed notifications and tap **Apply Full Permissions & Fix Now**.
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

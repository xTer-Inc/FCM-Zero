<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.3.0</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Quiet FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.3.0-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** được phát triển dựa trên ý tưởng cốt lõi từ **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại, hỗ trợ tự động ghi đè khóa hệ thống **`MILLET_NO_RESTRICT_APP`** của HyperOS/MIUI và tích hợp công cụ **Gỡ lỗi không dây (Wireless ADB)** + **Shizuku** ngay bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy**.

### ✨ Tính năng nổi bật (v1.3.0)
* **Tự động gọi bảng Full Quyền HyperOS/MIUI:** Kích hoạt hộp thoại cấp quyền gộp ngay lần đầu mở app và hướng dẫn mở khóa *Cài đặt bị hạn chế* cho file APK cài ngoài.
* **Tự động ghi đè `MILLET_NO_RESTRICT_APP` ngay khi bật Không hạn chế nền:** Ngay sau khi cấp quyền chạy nền không hạn chế và sửa cài đặt hệ thống, FCM Zero tự động đọc toàn bộ gói `com.*` hiện có trong `Settings.System` và gộp thêm GMS + các app đã chọn mà không làm mất dữ liệu cũ.
* **Cấp Full Quyền 1 Chạm (Wireless ADB / Shizuku):** Gỡ giới hạn pin Doze, bật chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`) và mở full quyền thông báo cho hàng loạt app.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Tự động đóng phiên ADB và nhắc tắt **Gỡ lỗi không dây** ngay sau khi fix xong.
* **Ủng hộ nhanh qua VietQR:** Tự động nhận diện thiết bị tại Việt Nam (qua SIM, IP mạng, Ngôn ngữ hoặc GPS) và hỗ trợ mở thẳng ứng dụng Ngân hàng điền sẵn thông tin chuyển khoản.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.3.0.apk` và cài đặt lên điện thoại.
2. **Mở khóa quyền Sideload (Nếu HyperOS chặn):** Nhấn giữ icon **FCM Zero** -> **Thông tin ứng dụng** -> nhấn **3 chấm góc phải** -> chọn **Cho phép cài đặt bị hạn chế**.
3. **Kích hoạt tự động ghi đè Millet:** Mở **FCM Zero** -> bật **Không hạn chế nền (No restrictions)** và **Sửa cài đặt hệ thống (Modify system settings)** -> quay lại app để hệ thống tự cập nhật `MILLET_NO_RESTRICT_APP` và chuyển sang trạng thái xanh **Được bảo vệ**.
4. **Cấp Full Quyền cho app khác (Tùy chọn):** Kết nối qua **Shizuku** hoặc **Gỡ lỗi không dây** ở tab **Trang chủ (Fix)** -> chọn app -> nhấn **Tự động cấp Full Quyền**, sau đó **tắt Gỡ lỗi không dây** để dùng Ngân hàng và VNeID bình thường.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** is inspired by the core architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI, automated **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) overwriting, and integrated **Wireless ADB** / **Shizuku** batch permissions.

It resolves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access**.

### ✨ Key Features (v1.3.0)
* **HyperOS/MIUI Batch Permission Flow:** Triggers Xiaomi's unified permission prompt on startup with built-in guidance for unlocking sideloaded restricted settings.
* **Instant `MILLET_NO_RESTRICT_APP` Overwrite:** Automatically merges `com.google.android.gms`, `com.android.vending`, `com.xter.fcmzero`, and user-selected apps into `Settings.System` right after Unrestricted Background & `WRITE_SETTINGS` are granted, preserving all pre-existing packages.
* **1-Click Full Permissions (Wireless ADB / Shizuku):** Batch-applies Doze whitelist, background execution (`RUN_IN_BACKGROUND`, `AUTO_START`), and `POST_NOTIFICATIONS` to selected apps.
* **Banking & e-ID Safe:** Closes local ADB sockets immediately after applying permissions and prompts you to turn off **Wireless Debugging** afterward.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.3.0.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Unlock Restricted Settings (If prompted by HyperOS):** Long-press the **FCM Zero** icon -> **App info** -> tap the **top-right 3-dot menu** -> select **Allow restricted settings**.
3. **Enable Auto-Overwrite:** Open **FCM Zero** -> grant **No battery restrictions** and **Modify system settings** -> return to the app to automatically update `MILLET_NO_RESTRICT_APP`.
4. **Batch Fix Target Apps:** Connect via **Shizuku** or **Wireless ADB** on the **Home** tab -> select target apps -> tap **Apply Full Permissions & Fix Now**, then **turn OFF Wireless debugging** afterward.

---

### 🙏 Credits & License
* **Core Concept & Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

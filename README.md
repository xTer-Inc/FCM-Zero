<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.2.1</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Quiet FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.2.1-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** được phát triển dựa trên ý tưởng cốt lõi từ **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại, hỗ trợ ghi trực tiếp khóa hệ thống **`MILLET_NO_RESTRICT_APP`** của HyperOS/MIUI và tích hợp công cụ **Gỡ lỗi không dây (Wireless ADB)** + **Shizuku** ngay bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy**.

### ✨ Tính năng nổi bật (v1.2.1)
* **Tương thích chuẩn khóa `MILLET_NO_RESTRICT_APP` (`Settings.System`):** Đọc toàn bộ danh sách gói `com.*` đang được miễn trừ đóng băng trên máy và tự động gộp thêm Google Play Services (`com.google.android.gms`), CH Play (`com.android.vending`), FCM Zero cùng các ứng dụng bạn chọn mà không làm mất dữ liệu cũ.
* **Duy trì danh sách trắng 24/7 chỉ bằng quyền `Modify system settings`:** Không cần bật Gỡ lỗi không dây hay Shizuku liên tục; FCM Zero tự động bảo vệ khóa `MILLET_NO_RESTRICT_APP` ngầm qua `ContentObserver`.
* **Cấp Full Quyền 1 Chạm (Wireless ADB / Shizuku):** Tick chọn các ứng dụng cần fix (Messenger, Zalo, Telegram, Gmail...) để tự động chạy lệnh gỡ giới hạn pin Doze, bật chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`) và mở full quyền thông báo.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Sau khi cấp quyền xong, ứng dụng tự động ngắt kết nối ADB và mở lối tắt để tắt **Gỡ lỗi không dây** nhằm đảm bảo các ứng dụng ngân hàng và VNeID hoạt động bình thường.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.2.1.apk` và cài đặt lên điện thoại.
2. **Cấp quyền cho FCM Zero:** Mở app -> cấp quyền **Sửa cài đặt hệ thống (Modify system settings)**, **Tự khởi chạy (Autostart)** và **Không hạn chế pin**. Nhấn **Bảo vệ ngay** ở tab **Thiết bị** để hệ thống tự động thêm các thành phần GMS vào `MILLET_NO_RESTRICT_APP`.
3. **Cấp Full Quyền cho các app khác (Tùy chọn nâng cao):**
   * Kết nối qua **Shizuku** hoặc **Gỡ lỗi không dây** ở tab **Trang chủ (Fix)** -> tick chọn các ứng dụng hay bị trễ thông báo -> nhấn **Tự động cấp Full Quyền**.
   * Ngay khi hoàn tất, **gạt TẮT Gỡ lỗi không dây** (và Tùy chọn nhà phát triển nếu cần) để dùng app Ngân hàng và VNeID an toàn.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** is inspired by the core architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI, native **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) management, and integrated **Wireless ADB** / **Shizuku** automation.

It resolves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access**.

### ✨ Key Features (v1.2.1)
* **Exact `MILLET_NO_RESTRICT_APP` (`Settings.System`) Support:** Reads all existing whitelisted `com.*` packages on HyperOS/MIUI and safely merges `com.google.android.gms`, `com.android.vending`, `com.xter.fcmzero`, and user-selected apps without wiping existing entries.
* **Zero-ADB Background Maintenance:** Uses standard `WRITE_SETTINGS` (`Modify system settings`) to keep `MILLET_NO_RESTRICT_APP` intact 24/7 via `ContentObserver` without keeping Wireless Debugging enabled.
* **1-Click Full Permissions (Wireless ADB / Shizuku):** Batch-applies Doze whitelist, background execution (`RUN_IN_BACKGROUND`, `AUTO_START`), and `POST_NOTIFICATIONS` to selected apps.
* **Banking & e-ID Safe:** Closes local ADB sockets immediately after applying permissions and prompts you to turn off **Wireless Debugging** so banking apps and government e-ID apps function normally.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.2.1.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Grant App Permissions:** Open FCM Zero -> grant **Modify system settings**, **Autostart**, and **No battery restrictions**. Tap **Protect now** on the **Device** tab to inject required GMS packages into `MILLET_NO_RESTRICT_APP`.
3. **Batch Fix Target Apps:** Connect via **Shizuku** or **Wireless ADB** on the **Home** tab -> select target apps -> tap **Apply Full Permissions & Fix Now**, then **turn OFF Wireless debugging** afterward.

---

### 🙏 Credits & License
* **Core Concept & Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

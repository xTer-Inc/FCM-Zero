<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.3.5</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục siêu tiết kiệm pin & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Continuous zero-drain FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.3.5-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/License-100%25%20Free-2EA043?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu
**FCM Zero** là ứng dụng duy trì kết nối thông báo đẩy (Firebase Cloud Messaging - FCM) liên tục và miễn phí hoàn toàn dành cho các dòng máy Xiaomi nội địa chạy MIUI và HyperOS (Android 11 đến Android 17). Ứng dụng kết hợp giao diện **Liquid Glass (Kính lỏng)** trực quan, cơ chế duy trì nhịp tim FCM thông minh kèm khóa hệ thống **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) và công cụ cấp quyền 1 chạm qua **Wireless ADB** hoặc **Shizuku** mà **không cần Root máy**.

### ✨ Tính năng nổi bật (v1.3.5)
* **Giữ kết nối FCM liên tục & Siêu tiết kiệm pin:** Tích hợp cơ chế đánh thức nhịp tim GMS (`GTALK_HEARTBEAT` / `MCS`) kết hợp lắng nghe thụ động `ContentObserver` để giữ thông báo đến tức thì mà không nuôi dịch vụ nền nặng gây ấm máy.
* **Miễn phí 100% & Không giới hạn thiết bị:** Toàn bộ tính năng mở khóa sẵn sàng ngay khi cài đặt, không yêu cầu kích hoạt mã máy.
* **Ghi trực tiếp `MILLET_NO_RESTRICT_APP` chuẩn `Settings.System`:** Tự động gộp bộ gói cốt lõi của Google Play Services (`gms`, `gms.persistent`, `gsf`, `location.fused`), GitHub, SetEdit (`io.github.muntashirakon.setedit`) và các ứng dụng bạn chọn mà không làm mất danh sách có sẵn.
* **Cấp Full Quyền 1 Chạm & An toàn cho Ngân hàng / VNeID:** Tự động gỡ giới hạn pin Doze, mở chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`), mở full quyền thông báo và tự ngắt ADB ngay sau khi hoàn tất để đảm bảo an toàn cho ứng dụng Ngân hàng và VNeID.
* **Đa ngôn ngữ & Hỗ trợ VietQR trực tiếp:** Tự động nhận diện 8 ngôn ngữ theo hệ thống (`system_locales`) và hỗ trợ gửi thẳng mã QR vào MoMo, ZaloPay hoặc ứng dụng ngân hàng.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải để tải `FCM-Zero-v1.3.5.apk` và cài đặt lên điện thoại.
2. **Mở khóa quyền Sideload (Nếu HyperOS chặn):** Nhấn giữ icon **FCM Zero** -> **Thông tin ứng dụng** -> nhấn **3 chấm góc phải** -> chọn **Cho phép cài đặt bị hạn chế**.
3. **Kích hoạt tự động duy trì Millet:** Mở **FCM Zero** -> cấp quyền **Không hạn chế nền (No restrictions)** và **Sửa cài đặt hệ thống (Modify system settings)** -> quay lại app để hệ thống tự cập nhật `MILLET_NO_RESTRICT_APP`.
4. **Cấp Full Quyền hàng loạt (Tùy chọn):** Bật **Gỡ lỗi không dây** + **`Gỡ lỗi USB (Cài đặt bảo mật)`** (hoặc dùng **Shizuku**) -> chọn app cần fix -> nhấn **Tự động cấp Full Quyền**, sau đó **tắt Gỡ lỗi không dây** để sử dụng Ngân hàng và VNeID bình thường.

---

## 🇬🇧 English

### 💡 Overview
**FCM Zero** is a completely free continuous push notification (Firebase Cloud Messaging - FCM) keep-alive and optimization tool built for Xiaomi China ROM devices running MIUI and HyperOS (Android 11 through Android 17). It combines a sleek **Liquid Glass** UI, smart FCM heartbeat & **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) protection, and 1-tap **Wireless ADB** / **Shizuku** batch permissions **without requiring Root access**.

### ✨ Key Features (v1.3.5)
* **Continuous Zero-Drain FCM Keep-Alive:** Combines lightweight GMS heartbeat triggers (`GTALK_HEARTBEAT` / `MCS`) with passive `ContentObserver` monitoring so notifications arrive instantly with zero background warmth.
* **100% Free & Unlocked:** All features work out of the box with no device-ID locks or activation keys.
* **Direct `Settings.System` `MILLET_NO_RESTRICT_APP` Writer:** Safely merges essential Google Play Services (`gms`, `gms.persistent`, `gsf`, `location.fused`), GitHub, `io.github.muntashirakon.setedit`, and user-selected apps without wiping existing entries.
* **1-Click Batch Permissions & Banking/e-ID Safety:** Applies Doze whitelist, background execution (`RUN_IN_BACKGROUND`, `AUTO_START`), and `POST_NOTIFICATIONS`, then closes ADB sockets immediately so banking and e-ID apps function normally.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.3.5.apk` from the **Releases** sidebar and install it on your Xiaomi device.
2. **Unlock Restricted Settings (If prompted by HyperOS):** Long-press the **FCM Zero** icon -> **App info** -> tap the **top-right 3-dot menu** -> select **Allow restricted settings**.
3. **Enable Auto-Maintenance:** Open **FCM Zero** -> grant **No battery restrictions** and **Modify system settings** -> return to the app to update `MILLET_NO_RESTRICT_APP`.
4. **Batch Fix Target Apps:** Enable **Wireless debugging** AND **`USB debugging (Security settings)`** (or use **Shizuku**) -> select target apps -> tap **Apply Full Permissions & Fix Now**, then **turn OFF Wireless debugging** afterward.

---

### 🙏 Credits & License
* **Core Concept & Architecture Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

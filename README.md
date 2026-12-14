<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.2.0</h1>
  <p><b>Giải pháp giữ kết nối FCM liên tục & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Quiet FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.2.0-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** được phát triển dựa trên ý tưởng cốt lõi từ **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại và tích hợp sẵn công cụ **Gỡ lỗi không dây (Wireless ADB)** chuẩn `libadb-android` cùng tùy chọn dự phòng **Shizuku** ngay bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy**.

### ✨ Tính năng nổi bật (v1.2.0)
* **Tự động gọi bảng Full Quyền HyperOS/MIUI:** Khai báo đầy đủ các quyền đặc thù của Xiaomi để hệ thống tự bật hộp thoại cấp đồng loạt quyền (Hiển thị trên màn hình khóa, Mở cửa sổ mới khi chạy nền, Truy cập danh sách ứng dụng, Sửa cài đặt hệ thống...) ngay lần đầu mở app.
* **Lõi ghép nối Wireless ADB chuẩn `libadb-android` + Direct Reply:** Dò cổng mDNS tự động và nhập mã ghép nối 6 số trực tiếp trên thanh thông báo khi đang ở trong Cài đặt, loại bỏ hoàn toàn lỗi `BAD_DECRYPT` và lỗi reset mã.
* **Hỗ trợ dự phòng qua Shizuku 1 chạm:** Tích hợp sẵn kết nối Shizuku để cấp quyền tức thì nếu thiết bị đã kích hoạt sẵn Shizuku.
* **Fix cơ chế Millet (`millet_no_restrict`):** Tự động thêm Google Play Services (`com.google.android.gms`), CH Play (`com.android.vending`), FCM Zero và các ứng dụng bạn chọn vào danh sách trắng không bị hệ thống đóng băng.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Sau khi cấp quyền xong, ứng dụng tự động ngắt kết nối ADB và mở lối tắt để tắt **Gỡ lỗi không dây**. Nhờ giữ sẵn quyền `WRITE_SECURE_SETTINGS`, FCM Zero vẫn tự động duy trì danh sách trắng 24/7 mà không làm ảnh hưởng đến các ứng dụng ngân hàng hay VNeID.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.2.0.apk` và cài đặt lên điện thoại.
2. **Cấp quyền cho FCM Zero:** Mở app lần đầu -> bấm **OK** trên hộp thoại cấp quyền hệ thống Xiaomi và bật thêm **Tự khởi chạy (Autostart)** + **Không hạn chế pin**.
3. **Kết nối quyền hệ thống (Chọn 1 trong 2 cách):**
   * **Cách 1 – Dùng Gỡ lỗi không dây tích hợp:** Nhấn thẻ **Kết nối Gỡ lỗi không dây** trên trang chủ -> vào **Cài đặt -> Cài đặt bổ sung -> Tùy chọn nhà phát triển**, bật **Gỡ lỗi không dây** và **Gỡ lỗi USB (Cài đặt bảo mật)** -> chọn *Ghép nối thiết bị bằng mã ghép nối* -> kéo thanh thông báo xuống nhập mã 6 số.
   * **Cách 2 – Dùng Shizuku dự phòng:** Nếu đã bật sẵn Shizuku trên máy, nhấn nút **Kết nối qua Shizuku** ngay trên màn hình chính và bấm Cho phép.
4. **Chọn ứng dụng & Fix tự động:** Tick chọn các ứng dụng hay bị trễ thông báo (Messenger, Zalo, Telegram, Gmail...) và nhấn **Tự động cấp Full Quyền**.
5. **Tắt Gỡ lỗi không dây (Quan trọng):** Ngay khi tiến trình báo hoàn tất 100%, nhấn nút trên hộp thoại cảnh báo để mở *Tùy chọn nhà phát triển* và **gạt TẮT Gỡ lỗi không dây** (cùng Tùy chọn nhà phát triển nếu cần) để sử dụng ứng dụng Ngân hàng và VNeID bình thường.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** is inspired by the core architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI, a production-grade `libadb-android` **Wireless ADB** engine, and a 1-tap **Shizuku** fallback option.

It solves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access**.

### ✨ Key Features (v1.2.0)
* **Native Xiaomi HyperOS/MIUI Batch Permission Prompt:** Declares all required MIUI/HyperOS permissions so the system presents the unified multi-toggle permission dialog on first launch just like FCM Guard.
* **Production `libadb-android` Pairing + Direct-Reply Notification:** Uses AOSP-compliant TLS 1.3 / SPAKE2 pairing via `libadb-android` and inline notification reply so you can submit the 6-digit pairing code directly inside Developer Options without `BAD_DECRYPT` or code resets.
* **1-Tap Shizuku Fallback:** Seamlessly executes the batch permission & whitelist script via Shizuku if Shizuku is already active on the device.
* **Xiaomi Millet Bypass (`millet_no_restrict`):** Automatically injects `com.google.android.gms`, `com.android.vending`, `com.xter.fcmzero`, and your selected apps into Xiaomi's system no-restrict whitelist.
* **Banking & e-ID Safe:** Closes the local ADB socket immediately after applying permissions and prompts you to turn off **Wireless Debugging** while maintaining the whitelist silently via `WRITE_SECURE_SETTINGS`.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.2.0.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Grant App Permissions:** Open FCM Zero and approve the Xiaomi system permission popup, then enable **Autostart** and **No battery restrictions**.
3. **Grant Elevated Access (Choose either method):**
   * **Method 1 – Built-in Wireless ADB:** Tap the Wireless ADB banner -> go to **Settings -> Additional settings -> Developer options**, temporarily enable **Wireless debugging** and **USB debugging (Security settings)** -> tap *Pair device with pairing code* -> pull down the notification shade and submit the 6-digit code.
   * **Method 2 – Shizuku Fallback:** Tap **Connect via Shizuku** on the Home screen if Shizuku is already active.
4. **Select Apps & Auto-Fix:** Check the apps experiencing delayed notifications and tap **Apply Full Permissions & Fix Now**.
5. **Disable Wireless Debugging (Important):** Turn OFF **Wireless debugging** via the post-fix security dialog so banking apps and government e-ID apps work without restriction.

---

### 🙏 Credits & License
* **Core Concept & Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

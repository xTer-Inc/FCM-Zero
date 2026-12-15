<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="110" height="110" alt="FCM Zero Logo" />
  <h1>FCM Zero v1.3.3</h1>
  <p><b>Giải pháp giữ kết nối FCM siêu tiết kiệm pin & Fix trễ thông báo cho Xiaomi nội địa (MIUI / HyperOS)</b><br/>
  <i>Zero-drain FCM protection & instant push notification fix for Xiaomi China ROMs (MIUI / HyperOS)</i></p>

  <p>
    <img src="https://img.shields.io/badge/Version-1.3.3-00C6FF?style=for-the-badge" />
    <img src="https://img.shields.io/badge/Android-11%20~%2017-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
    <img src="https://img.shields.io/badge/ROM-HyperOS%20%2F%20MIUI%20China-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white" />
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  </p>

  <p><a href="#-tiếng-việt">🇻🇳 Tiếng Việt</a> • <a href="#-english">🇬🇧 English</a></p>
</div>

---

## 🇻🇳 Tiếng Việt

### 💡 Giới thiệu & Nguồn cảm hứng
**FCM Zero** kế thừa trọn vẹn kiến trúc hoạt động nhẹ nhàng, không hao pin của **FCM Guard**, kết hợp giao diện **Liquid Glass (Kính lỏng)** hiện đại, hỗ trợ ghi trực tiếp khóa hệ thống **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) của HyperOS/MIUI và tích hợp công cụ **Gỡ lỗi không dây (Wireless ADB)** + **Shizuku** ngay bên trong ứng dụng.

Ứng dụng giúp khắc phục triệt để tình trạng chậm hoặc mất thông báo đẩy (Firebase Cloud Messaging - FCM) trên các dòng máy Xiaomi xách tay nội địa (MIUI & HyperOS trên Android 11 đến Android 17) mà **không cần Root máy** và **không gây nóng máy hay hao pin nền**.

### ✨ Tính năng nổi bật (v1.3.3)
* **Kiến trúc Event-Driven siêu tiết kiệm pin chuẩn FCM Guard:** Không chạy dịch vụ nền liên tục, không giữ `WakeLock` gây nóng máy. Ứng dụng chỉ kích hoạt trong vài mili-giây thông qua `ContentObserver` khi HyperOS tự động đặt lại khóa hệ thống rồi lập tức đưa CPU về trạng thái ngủ.
* **Ghi trực tiếp `MILLET_NO_RESTRICT_APP` chuẩn API `Settings.System`:** Nạp sẵn bộ gói cốt lõi của Google Play Services, định vị (`gms`, `gms.persistent`, `gsf`, `location.fused`), GitHub, SetEdit (`io.github.muntashirakon.setedit`) và tự động gộp thêm các app bạn chọn mà không làm mất danh sách cũ.
* **Cấp Full Quyền 1 Chạm (Wireless ADB / Shizuku & Chế độ dẫn hướng):** Tự động gỡ giới hạn pin Doze, bật chạy nền (`RUN_IN_BACKGROUND`), tự khởi chạy (`AUTO_START`) và mở full quyền thông báo qua ADB/Shizuku, hoặc mở thẳng trang cài đặt pin/quyền của từng app nếu chưa bật ADB.
* **An toàn tuyệt đối cho Ngân hàng & VNeID:** Tự động đóng phiên ADB và nhắc tắt **Gỡ lỗi không dây** ngay sau khi fix xong.
* **Ủng hộ trực tiếp qua MoMo, ZaloPay & App Ngân hàng:** Tự động hiển thị khi thiết bị ở Việt Nam và gửi thẳng mã QR vào MoMo, ZaloPay hoặc ứng dụng ngân hàng trên máy để quét thanh toán ngay lập tức.

### 🚀 Hướng dẫn cài đặt & Sử dụng
1. **Tải file APK:** Vào mục **Releases** bên cột phải của kho lưu trữ này để tải file `FCM-Zero-v1.3.3.apk` và cài đặt lên điện thoại.
2. **Mở khóa quyền Sideload (Nếu HyperOS chặn):** Nhấn giữ icon **FCM Zero** -> **Thông tin ứng dụng** -> nhấn **3 chấm góc phải** -> chọn **Cho phép cài đặt bị hạn chế**.
3. **Kích hoạt tự động ghi đè Millet:** Mở **FCM Zero** -> bật **Không hạn chế nền (No restrictions)** và **Sửa cài đặt hệ thống (Modify system settings)** -> quay lại app để hệ thống tự cập nhật `MILLET_NO_RESTRICT_APP` và chuyển sang trạng thái xanh **Được bảo vệ**.
4. **Cấp Full Quyền cho app khác (Khi dùng ADB / Shizuku):**
   * Vào **Cài đặt -> Cài đặt bổ sung -> Tùy chọn nhà phát triển**, bật **Gỡ lỗi không dây** và bật thêm **`Gỡ lỗi USB (Cài đặt bảo mật)`**.
   * Kết nối qua **Gỡ lỗi không dây** hoặc **Shizuku** ở tab **Trang chủ (Fix)** -> chọn app -> nhấn **Tự động cấp Full Quyền**, sau đó **gạt TẮT Gỡ lỗi không dây** để dùng Ngân hàng và VNeID an toàn.

---

## 🇬🇧 English

### 💡 Overview & Inspiration
**FCM Zero** adopts the ultra-lightweight, zero-battery-drain architecture of **FCM Guard**, redesigned with a sleek **Liquid Glass** UI, native **`MILLET_NO_RESTRICT_APP`** (`Settings.System`) management, and integrated **Wireless ADB** / **Shizuku** batch permissions.

It resolves delayed or missed push notifications (Firebase Cloud Messaging) on Xiaomi China ROM devices (MIUI & HyperOS on Android 11 through Android 17) **without requiring Root access** and **without background CPU wakeups or device warmth**.

### ✨ Key Features (v1.3.3)
* **FCM Guard Event-Driven Zero-Drain Architecture:** Eliminates persistent background services and continuous `WakeLock`s. Uses a passive `ContentObserver` that wakes for milliseconds only when HyperOS resets system settings, keeping standby battery drain at 0%.
* **Direct `Settings.System` `MILLET_NO_RESTRICT_APP` Writer:** Pre-includes essential Google Play Services, location components (`gms`, `gms.persistent`, `gsf`, `location.fused`), GitHub, and `io.github.muntashirakon.setedit`, safely merging user-selected apps via native Android `Settings.System.putString` without wiping existing entries.
* **1-Click Full Permissions (Wireless ADB / Shizuku + Direct Settings Fallback):** Batch-applies Doze whitelist, background execution (`RUN_IN_BACKGROUND`, `AUTO_START`), and `POST_NOTIFICATIONS`, or opens each app's battery/permission settings directly when ADB is off.
* **Banking & e-ID Safe:** Closes local ADB sockets immediately after applying permissions and prompts you to turn off **Wireless Debugging** afterward.

### 🚀 How to Use
1. **Install APK:** Download `FCM-Zero-v1.3.3.apk` from the **Releases** section on the right sidebar and install it on your Xiaomi device.
2. **Unlock Restricted Settings (If prompted by HyperOS):** Long-press the **FCM Zero** icon -> **App info** -> tap the **top-right 3-dot menu** -> select **Allow restricted settings**.
3. **Enable Auto-Overwrite:** Open **FCM Zero** -> grant **No battery restrictions** and **Modify system settings** -> return to the app to automatically update `MILLET_NO_RESTRICT_APP`.
4. **Batch Fix Target Apps:** Enable **Wireless debugging** AND **`USB debugging (Security settings)`** in Developer Options -> connect via **Wireless ADB** or **Shizuku** on the **Home** tab -> select target apps -> tap **Apply Full Permissions & Fix Now**, then **turn OFF Wireless debugging** afterward.

---

### 🙏 Credits & License
* **Core Concept & Architecture Inspiration:** Inspired by **FCM Guard**.
* **UI Design, Wireless ADB Integration & Development:** Created by **xTer**.

<div align="center">
  <br/>
  <b>© 2026 xTer. All rights reserved.</b>
</div>

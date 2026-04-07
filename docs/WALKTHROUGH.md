# Chi Tiết Các Thay Đổi Kiến Trúc MVVM (Java)

Tài liệu này giải thích chi tiết các thành phần kỹ thuật đã được triển khai để xây dựng hệ thống MVVM vững chắc cho dự án Android Seminar.

## 1. Quản lý Thư viện (Dependency Management)

Chúng tôi đã chuyển sang sử dụng **Gradle Version Catalog (`libs.versions.toml`)** để quản lý thư viện tập trung.

### Thư viện đã thêm:
- **Firebase BOM (Bill of Materials):** Giúp quản lý phiên bản các thư viện Firebase đồng nhất mà không cần khai báo version lẻ.
- **Firebase Authentication & Firestore/Database:** Phục vụ quản lý người dùng và lưu trữ dữ liệu.
- **Android Lifecycle (ViewModel & LiveData):** Các thành phần cốt lõi của MVVM, giúp quản lý vòng đời và truyền dữ liệu reactive.

---

## 2. Các Lớp Cốt Lõi (Core Classes)

### [Resource.java](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/utils/Resource.java)
Đây là một **Wrapper Class** dùng để bao bọc dữ liệu trả về từ Repository. Nó giúp ViewModel biết được trạng thái hiện tại của yêu cầu dữ liệu mà không cần phải kiểm tra thủ công các biến boolean hay null.

- **Status.LOADING:** Hiển thị progress bar trên UI.
- **Status.SUCCESS:** Chứa dữ liệu thành công (`data`).
- **Status.ERROR:** Chứa thông báo lỗi (`message`) khi có sự cố.

### [Base Classes](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/data/repository/BaseRepository.java)
Cung cấp một "bộ khung" tiêu chuẩn. Trong tương lai, bạn có thể thêm các logic log dữ liệu hoặc xử lý token chung vào `BaseRepository` và `BaseViewModel`.

---

## 3. Quản lý Firebase (Data Layer)

### [FirebaseHelper.java](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/data/firebase/FirebaseHelper.java)
Sử dụng mô hình **Singleton** để đảm bảo ứng dụng chỉ có một điểm truy cập duy nhất vào các dịch vụ Firebase, giúp tối ưu bộ nhớ và tránh lỗi khởi tạo nhiều lần.

### [DataRepository.java](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/data/repository/DataRepository.java)
Đóng vai trò là "nguồn sự thật duy nhất" (Single Source of Truth). 
- **Cách hoạt động:** Khi ViewModel yêu cầu dữ liệu, Repository sẽ gọi Firebase -> Nhận callback -> Đóng gói kết quả vào `Resource` -> Đẩy vào `MutableLiveData`.

---

## 4. Giao diện & Logic UI (Presentation Layer)

### [MainViewModel.java](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/viewmodel/MainViewModel.java)
ViewModel không biết Firebase là gì. Nó chỉ biết gọi `DataRepository`. Điều này giúp code dễ test hơn; bạn có thể thay đổi Database từ Firebase sang MySQL mà không cần sửa một dòng code nào trong ViewModel.

### [MainActivity.java](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/java/com/example/seminar/ui/view/MainActivity.java)
- **Vị trí mới:** `com.example.seminar.ui.view.MainActivity`.
- **Logic:** Sử dụng `Observer` để lắng nghe sự thay đổi của LiveData từ ViewModel. UI sẽ tự động cập nhật mỗi khi dữ liệu từ Firebase thay đổi hoặc có lỗi xảy ra.

---

## 5. Cấu hình Hệ thống

### [AndroidManifest.xml](file:///f:/NAM3/HKII/Mobile/Seminar/Demo/app/src/main/AndroidManifest.xml)
Đã được cập nhật để chỉ định đúng đường dẫn mới cho `MainActivity`. Nếu thiếu bước này, ứng dụng sẽ bị crash ngay khi khởi động vì hệ thống không tìm thấy Activity chính.

---

## Hướng dẫn tiếp theo
1. **Sync Gradle:** Click vào biểu tượng con voi (Sync Project) trong Android Studio.
2. **Firebase Auth:** Bạn có thể tạo thêm `AuthRepository` và `AuthViewModel` dựa trên các lớp Base đã có để thực hiện tính năng Đăng nhập.
3. **Model Classes:** Tạo các lớp POJO trong package `data.model` để ánh xạ dữ liệu từ Firestore một cách chuyên nghiệp.

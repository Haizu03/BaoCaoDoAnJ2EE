# 🐾 HƯỚNG DẪN CHẠY DỰ ÁN UME PET SALON

## 📋 YÊU CẦU HỆ THỐNG

### 1. Phần mềm cần cài đặt

| Phần mềm | Phiên bản | Link tải |
|-----------|-----------|----------|
| **JDK** | 22 trở lên | https://jdk.java.net/22/ |
| **MySQL** | 8.0 trở lên | https://dev.mysql.com/downloads/installer/ |
| **Maven** | 3.9 trở lên | https://maven.apache.org/download.cgi |
| **VS Code** | Mới nhất | https://code.visualstudio.com/ |

### 2. Extension VS Code cần cài

Mở VS Code → vào tab **Extensions** (Ctrl+Shift+X) → tìm và cài:

- ✅ **Extension Pack for Java** (Microsoft)
- ✅ **Spring Boot Extension Pack** (VMware)
- ✅ **Lombok Annotations Support for VS Code** (Microsoft)

---

## 🚀 HƯỚNG DẪN CÀI ĐẶT TỪNG BƯỚC

### Bước 1: Cài đặt JDK 22

1. Tải JDK 22 từ: https://jdk.java.net/22/
2. Giải nén vào thư mục (ví dụ: `C:\Program Files\Java\jdk-22`)
3. Cấu hình biến môi trường:
   - Mở **System Properties** → **Environment Variables**
   - Thêm biến `JAVA_HOME` = `C:\Program Files\Java\jdk-22`
   - Thêm `%JAVA_HOME%\bin` vào biến **Path**
4. Kiểm tra: Mở **PowerShell** gõ:
   ```
   java -version
   ```
   → Phải hiện `java version "22.x.x"`

### Bước 2: Cài đặt MySQL 8.0

1. Tải MySQL Installer từ: https://dev.mysql.com/downloads/installer/
2. Chọn **Full** hoặc **Server only** khi cài
3. Trong quá trình cài đặt:
   - Đặt **root password** là: `@Yasuo123` *(hoặc mật khẩu tùy chọn, sẽ cấu hình lại sau)*
   - Port mặc định: `3306`
4. Kiểm tra: Mở **PowerShell** gõ:
   ```
   mysql -u root -p
   ```
   → Nhập mật khẩu → nếu vào được MySQL shell là thành công

### Bước 3: Cài đặt Maven

1. Tải Maven từ: https://maven.apache.org/download.cgi (chọn **Binary zip archive**)
2. Giải nén vào thư mục (ví dụ: `C:\Program Files\Apache\maven`)
3. Cấu hình biến môi trường:
   - Thêm biến `MAVEN_HOME` = `C:\Program Files\Apache\maven`
   - Thêm `%MAVEN_HOME%\bin` vào biến **Path**
4. Kiểm tra: Mở **PowerShell** gõ:
   ```
   mvn -version
   ```
   → Phải hiện version Maven và Java

### Bước 4: Tạo Database

Mở **PowerShell** hoặc **MySQL Workbench** và chạy:

```sql
mysql -u root -p
```

Nhập mật khẩu rồi gõ:

```sql
CREATE DATABASE IF NOT EXISTS ume_petsalon CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

> **Lưu ý:** Database sẽ tự tạo các bảng khi chạy ứng dụng lần đầu (nhờ `spring.jpa.hibernate.ddl-auto=update`).

### Bước 5: Cấu hình dự án

1. Mở VS Code
2. **File** → **Open Folder** → chọn thư mục `WepthucungV2/ume-spring`
3. Mở file `src/main/resources/application.properties`
4. **Sửa thông tin MySQL** nếu máy bạn khác:

```properties
# Sửa username và password MySQL của bạn
spring.datasource.username=root
spring.datasource.password=MẬT_KHẨU_MYSQL_CỦA_BẠN
```

> **Nếu mật khẩu MySQL của bạn là `@Yasuo123` thì không cần sửa gì.**

### Bước 6: Chạy dự án

#### Cách 1: Dùng Terminal trong VS Code

1. Mở Terminal: **Terminal** → **New Terminal** (hoặc `` Ctrl+` ``)
2. Gõ lệnh:

```powershell
mvn clean spring-boot:run
```

3. Đợi khoảng 20-30 giây cho đến khi thấy:
```
Started UmePetSalonApplication in XX seconds
```

#### Cách 2: Dùng nút Run của VS Code

1. Mở file `src/main/java/com/ume/petsalon/UmePetSalonApplication.java`
2. Nhấn nút **▶ Run** phía trên phương thức `main()`
3. Hoặc nhấn **F5** để chạy ở chế độ Debug

### Bước 7: Truy cập ứng dụng

Mở trình duyệt và truy cập:

| Trang | URL |
|-------|-----|
| **Trang chủ** | http://localhost:8080 |
| **Đăng nhập** | http://localhost:8080/login |
| **Đăng ký** | http://localhost:8080/register |
| **Admin** | http://localhost:8080/admin/dashboard |

---

## 👤 TÀI KHOẢN MẶC ĐỊNH

### Tài khoản Admin

Nếu chưa có tài khoản Admin, chạy SQL sau trong MySQL:

```sql
USE ume_petsalon;

INSERT INTO users (email, password, full_name, role, is_active, created_at, updated_at)
VALUES (
    'admin@petcare.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'Admin PetCare',
    'ADMIN',
    true,
    NOW(),
    NOW()
);
```

> **Đăng nhập Admin:**
> - Email: `admin@petcare.com`
> - Mật khẩu: `password`

*(Password đã được mã hóa BCrypt)*

---

## 🔧 CẤU TRÚC DỰ ÁN

```
ume-spring/
├── pom.xml                          # Cấu hình Maven dependencies
├── src/
│   ├── main/
│   │   ├── java/com/ume/petsalon/
│   │   │   ├── config/              # Cấu hình Security, OAuth2
│   │   │   ├── controller/          # Controller xử lý request
│   │   │   │   ├── admin/           # Controller trang admin
│   │   │   ├── entity/              # Entity/Model (JPA)
│   │   │   ├── repository/          # Repository (truy vấn DB)
│   │   │   ├── service/             # Service (logic nghiệp vụ)
│   │   │   └── helper/              # Helper classes
│   │   └── resources/
│   │       ├── application.properties  # File cấu hình chính
│   │       ├── static/css/          # File CSS
│   │       └── templates/           # File HTML (Thymeleaf)
│   │           ├── admin/           # Trang quản trị
│   │           └── fragments/       # Fragment dùng chung
│   └── test/                        # Unit tests
└── uploads/                         # Thư mục upload ảnh
```

---

## ⚙️ CÔNG NGHỆ SỬ DỤNG

| Công nghệ | Mô tả |
|------------|--------|
| **Spring Boot 3.5** | Backend framework |
| **Spring Security** | Xác thực & phân quyền |
| **OAuth2 (Google)** | Đăng nhập bằng Google |
| **Spring Data JPA** | ORM truy vấn database |
| **Thymeleaf** | Template engine (render HTML) |
| **MySQL 8.0** | Cơ sở dữ liệu |
| **Lombok** | Giảm boilerplate code |
| **Groq AI** | Chatbot AI tích hợp |
| **TensorFlow.js** | AI nhận diện thú cưng |
| **Font Awesome** | Icon library |

---

## 🔑 TÍNH NĂNG CHÍNH

- 🏠 Trang chủ giới thiệu
- 🛍️ Xem & mua sản phẩm thú cưng
- 🐕 Quản lý thú cưng (thêm, sửa, xóa, QR code)
- 📅 Đặt lịch hẹn dịch vụ
- 🛒 Giỏ hàng & thanh toán (có mã khuyến mãi)
- 👤 Đăng nhập/Đăng ký (email hoặc Google)
- 🤖 AI Chatbot hỏi đáp
- 📷 AI Nhận diện thú cưng bằng camera
- 👨‍💼 Trang Admin quản lý toàn bộ hệ thống
- 👨‍🔧 Phân quyền Nhân viên (STAFF) truy cập một số trang Admin

---

## ❓ XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi 1: Port 8080 đã bị chiếm

```powershell
# Tìm process đang dùng port 8080
Get-NetTCPConnection -LocalPort 8080 | Select-Object OwningProcess
# Kill process đó
Stop-Process -Id <PID> -Force
```

### Lỗi 2: Không kết nối được MySQL

- Kiểm tra MySQL đang chạy: **Services** → tìm **MySQL80** → **Start**
- Kiểm tra username/password trong `application.properties`

### Lỗi 3: Maven không nhận JDK

```powershell
# Kiểm tra JAVA_HOME
echo $env:JAVA_HOME
# Nếu trống, setup lại biến môi trường
```

### Lỗi 4: Build bị lỗi file bị khóa

```powershell
# Kill tất cả process Java
Get-Process -Name java -ErrorAction SilentlyContinue | Stop-Process -Force
# Đợi 5 giây rồi build lại
Start-Sleep 5
mvn clean spring-boot:run
```

### Lỗi 5: Google OAuth không hoạt động

- Đảm bảo đã cấu hình **Authorized redirect URI** trên Google Cloud Console:
  ```
  http://localhost:8080/login/oauth2/code/google
  ```

---

## 📞 LIÊN HỆ

Nếu gặp vấn đề khi chạy dự án, hãy liên hệ nhóm phát triển để được hỗ trợ.

---

> **Lưu ý quan trọng:** Đảm bảo tất cả phần mềm (JDK, MySQL, Maven) đã được cài đặt đúng phiên bản và cấu hình biến môi trường trước khi chạy dự án.

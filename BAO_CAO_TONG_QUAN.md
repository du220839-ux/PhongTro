# BÁO CÁO TỔNG QUAN DỰ ÁN - HỆ THỐNG QUẢN LÝ NHÀ TRỌ

## 📋 THÔNG TIN DỰ ÁN

**Tên dự án:** Hệ thống Quản lý Nhà trọ  
**Ngôn ngữ:** Java  
**Framework UI:** Java Swing  
**Cơ sở dữ liệu:** Microsoft SQL Server  
**Kiến trúc:** MVC (Model-View-Controller)  
**Phiên bản JDK:** 17+

---

## 🎯 MỤC TIÊU DỰ ÁN

Xây dựng hệ thống quản lý nhà trọ toàn diện, giúp chủ nhà trọ và quản lý:
- Quản lý thông tin phòng trọ, khách thuê
- Theo dõi hợp đồng thuê phòng
- Quản lý chỉ số điện nước hàng tháng
- Lập và quản lý hóa đơn thanh toán
- Thu tiền và in biên lai
- Thống kê doanh thu, công nợ
- Phân quyền người dùng (Admin/Quản lý/Người thuê)

---

## 🏗️ KIẾN TRÚC HỆ THỐNG

### Mô hình MVC (Model-View-Controller)

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                    │
│                         (VIEW)                          │
│  ┌──────────────────────────────────────────────────┐  │
│  │  GUI Package                                       │  │
│  │  - GUI_dangnhap, GUI_main, GUI_user              │  │
│  │  - GUI_phong, GUI_khachhang, GUI_nhanvien        │  │
│  │  - GUI_hopdong, GUI_HoaDon, GUI_ThuTien          │  │
│  │  - GUI_ThongKePanel, GUI_ChiSoDienNuoc           │  │
│  └──────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                           ▼
┌─────────────────────────────────────────────────────────┐
│                   BUSINESS LOGIC LAYER                   │
│                      (CONTROLLER)                        │
│  ┌──────────────────────────────────────────────────┐  │
│  │  BLL Package                                       │  │
│  │  - BLL_dangnhap, BLL_phong, BLL_KhachHang        │  │
│  │  - BLL_HopDongBLL, BLL_HoaDon, BLL_ThuTien       │  │
│  │  - BLL_ChiSoDienNuoc, BLL_ThongKe                │  │
│  └──────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                           ▼
┌─────────────────────────────────────────────────────────┐
│                    DATA ACCESS LAYER                     │
│                        (MODEL)                           │
│  ┌──────────────────────────────────────────────────┐  │
│  │  DAO Package                                       │  │
│  │  - connection, DAO_user, DAO_phong               │  │
│  │  - DAO_khachhang, DAO_HopDongDAO                 │  │
│  │  - DAO_HoaDon, DAO_ThuTien, DAO_ThongKe          │  │
│  └──────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────┐  │
│  │  DTO Package                                       │  │
│  │  - DTO_user, DTO_phong, DTO_KhachHang            │  │
│  │  - DTO_HopDong, DTO_HoaDon, DTO_BienLai          │  │
│  └──────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                           ▼
┌─────────────────────────────────────────────────────────┐
│                   SQL SERVER DATABASE                    │
│  - Users, Phong, KhachHang, HopDong                    │
│  - HoaDon, BienLai, ChiSoDienNuoc                      │
└─────────────────────────────────────────────────────────┘
```

---

## 💾 CẤU TRÚC CƠ SỞ DỮ LIỆU

### Các bảng chính:

#### 1. **Users** - Quản lý tài khoản người dùng
- Tên đăng nhập, mật khẩu (được mã hóa)
- Phân quyền: Admin, Quản lý, User
- Thông tin người dùng: Họ tên, SĐT, Email
- Trạng thái tài khoản, bắt buộc đổi mật khẩu lần đầu

#### 2. **Phong** - Thông tin phòng trọ
- Mã phòng, tên phòng
- Giá thuê, diện tích
- Trạng thái: Trống, Đang thuê, Bảo trì
- Thông tin khách hàng đang thuê

#### 3. **KhachHang** - Thông tin khách thuê
- Họ tên, CMND/CCCD, SĐT
- Địa chỉ, ngày sinh
- Trạng thái thuê phòng

#### 4. **HopDong** - Hợp đồng thuê phòng
- Mã hợp đồng, mã phòng, mã khách hàng
- Ngày bắt đầu, ngày kết thúc
- Giá thuê, tiền cọc
- Điều khoản hợp đồng

#### 5. **ChiSoDienNuoc** - Chỉ số điện nước hàng tháng
- Mã phòng, tháng, năm
- Chỉ số điện cũ/mới, chỉ số nước cũ/mới
- Đơn giá điện/nước
- Tính toán tiền điện/nước tự động

#### 6. **HoaDon** - Hóa đơn thanh toán
- Mã hóa đơn, mã hợp đồng
- Tháng, năm lập hóa đơn
- Tiền phòng, tiền điện, tiền nước
- Các khoản phụ thu: Internet, rác
- Tổng tiền, trạng thái thanh toán

#### 7. **BienLai** - Biên lai thu tiền
- Mã biên lai, mã hóa đơn
- Thông tin khách hàng, phòng
- Số tiền thu, người thu, ngày thu
- In biên lai PDF

#### 8. **PhieuThue** - Phiếu thuê phòng
- Lưu trữ lịch sử thuê phòng
- Thông tin khách thuê và phòng

---

## ⚙️ CÔNG NGHỆ SỬ DỤNG

### 1. **Backend**
- **Java SE 17+**: Ngôn ngữ lập trình chính
- **JDBC**: Kết nối và thao tác với SQL Server
- **SQL Server 2019+**: Hệ quản trị cơ sở dữ liệu

### 2. **Frontend**
- **Java Swing**: Framework xây dựng giao diện desktop
- **Material Design**: Hệ thống thiết kế UI hiện đại
- **Custom Components**: Các component UI tùy chỉnh

### 3. **Thư viện bổ sung**
- **MSSQL JDBC Driver**: microsoft.sqlserver.jdbc
- **Date/Time**: java.time, java.sql
- **Format**: NumberFormat, DecimalFormat cho tiền tệ

### 4. **Công cụ phát triển**
- **NetBeans**: IDE chính cho phát triển
- **Git**: Quản lý mã nguồn
- **Maven/Ant**: Build tool

---

## 🎨 THIẾT KẾ GIAO DIỆN

### Material Design Theme System

Ứng dụng sử dụng hệ thống thiết kế Material Design với:

#### **Bảng màu**
```
PRIMARY:        #4285F4 (Xanh Google)
SECONDARY:      #9C27B0 (Tím)
SUCCESS:        #28A745 (Xanh lá)
DANGER:         #DC3545 (Đỏ)
WARNING:        #FFC107 (Vàng cam)
BACKGROUND:     #F5F6FA (Xám nhạt)
SIDEBAR_BG:     #2C3E50 (Xám đậm)
TEXT_PRIMARY:   #212529 (Đen)
TEXT_SECONDARY: #6C757D (Xám)
BORDER:         #DEE2E6 (Viền nhạt)
```

#### **Typography**
- **Font family**: Segoe UI (Windows), San Francisco (Mac)
- **Heading**: 22px, Bold
- **Title**: 20px, Bold  
- **Subtitle**: 16px, Bold
- **Body**: 14px, Regular
- **Caption**: 12px, Regular

#### **Components**
- **Buttons**: Bo góc 8px, hiệu ứng hover
- **Cards**: Border 1px, shadow nhẹ
- **Tables**: Header màu primary, row hover
- **Forms**: Input height 45px, padding đồng nhất

---

## 📱 CHỨC NĂNG CHI TIẾT

### **A. Module Đăng nhập & Bảo mật**

#### 1. Đăng nhập (GUI_dangnhap)
- Form đăng nhập với Material Design
- Xác thực tài khoản qua database
- Phân quyền tự động theo role
- Bắt buộc đổi mật khẩu lần đầu
- Lưu session người dùng

#### 2. Đăng ký tài khoản (GUI_dangky)
- Form đăng ký với validation
- Mặc định role = "user"
- Mã hóa mật khẩu
- Kiểm tra trùng tên đăng nhập

#### 3. Đổi mật khẩu (GUI_DoiMK)
- Xác thực mật khẩu cũ
- Kiểm tra mật khẩu mới khớp
- Cập nhật mật khẩu an toàn

---

### **B. Module Admin/Quản lý (GUI_main)**

#### 1. Dashboard
- Tổng quan thống kê:
  - Tổng số phòng / Phòng trống
  - Tổng khách hàng / Khách đang thuê
  - Doanh thu tháng / Tổng công nợ
- Danh sách phòng dạng card
- Hiển thị trạng thái phòng theo màu:
  - Xanh: Trống
  - Đỏ: Đã thuê

#### 2. Quản lý Phòng (GUI_phong)
- CRUD phòng trọ: Thêm/Sửa/Xóa
- Bảng danh sách phòng với filter
- Đổi trạng thái nhanh
- ComboBox lọc theo trạng thái
- Tìm kiếm theo tên phòng

#### 3. Quản lý Khách hàng (GUI_khachhang)
- CRUD khách hàng
- Form nhập đầy đủ thông tin:
  - Họ tên, CMND, SĐT, Email
  - Địa chỉ, ngày sinh, giới tính
- Bảng danh sách với sorting
- Tìm kiếm đa điều kiện

#### 4. Quản lý Hợp đồng (GUI_hopdong)
- Tạo hợp đồng thuê phòng
- ComboBox chọn phòng trống
- ComboBox chọn khách hàng
- DatePicker chọn ngày
- Tính toán tự động:
  - Thời hạn hợp đồng
  - Tiền cọc theo quy định
- In hợp đồng PDF

#### 5. Quản lý Chỉ số điện nước (GUI_ChiSoDienNuoc)
- Nhập chỉ số hàng tháng
- Tự động tính tiền:
  ```
  Tiền điện = (Chỉ số mới - Chỉ số cũ) × Đơn giá
  Tiền nước = (Chỉ số mới - Chỉ số cũ) × Đơn giá
  ```
- Lưu trữ lịch sử chỉ số
- Kiểm tra chỉ số hợp lệ

#### 6. Quản lý Hóa đơn (GUI_HoaDon)
- Lập hóa đơn tự động theo:
  - Tiền phòng (từ hợp đồng)
  - Tiền điện/nước (từ chỉ số)
  - Phụ thu: Internet, rác, etc.
- Tính tổng tiền tự động
- Trạng thái: Chưa thanh toán / Đã thanh toán
- Xem chi tiết hóa đơn

#### 7. Thu tiền (GUI_ThuTien, GUI_ThuTien_Frame)
- Tìm hóa đơn chưa thanh toán
- Hiển thị chi tiết khoản thu
- Xác nhận thanh toán
- Lưu biên lai vào database
- In biên lai PDF
- Stored Procedure: `sp_ThuTienHoaDon`

#### 8. Thống kê (GUI_ThongKePanel)
- Thống kê tổng quan:
  - Tổng phòng / Phòng trống / Đã thuê
  - Tổng khách hàng
  - Doanh thu tháng hiện tại
  - Công nợ chưa thu
- Biểu đồ dạng card
- Trạng thái hệ thống

#### 9. Quản lý Tài khoản (GUI_taikhoan)
- Xem danh sách user
- Cập nhật thông tin user
- Phân quyền: Admin/Quản lý/User
- Khóa/Mở khóa tài khoản
- Reset mật khẩu

#### 10. Lịch sử thanh toán (GUI_LichSuThanhToan)
- Bảng lịch sử các lần thu tiền
- Filter theo hợp đồng/phòng
- Xem biên lai đã lưu
- Tải lại dữ liệu

---

### **C. Module Người thuê (GUI_user)**

#### 1. Dashboard người thuê
- **Thông tin phòng:**
  - Tên phòng, giá phòng
  - Trạng thái phòng
- **Thông tin hợp đồng:**
  - Mã hợp đồng, giá thuê
  - Tiền cọc
  - Ngày bắt đầu/kết thúc
- **Thanh toán:**
  - Số tiền cần thanh toán gần nhất
  - Trạng thái: Đã thanh toán / Chưa thanh toán
  - Nút thanh toán nhanh
- **Lịch sử thanh toán:**
  - Bảng các hóa đơn đã thanh toán
  - Xem biên lai

#### 2. Menu người thuê
- Trang chủ
- Thông tin phòng
- Hợp đồng
- Thu tiền
- Lịch sử thanh toán
- Đổi mật khẩu
- Đăng xuất

---

## 🔐 PHÂN QUYỀN NGƯỜI DÙNG

### 1. **Admin**
- Toàn quyền truy cập tất cả chức năng
- Quản lý tài khoản, phân quyền
- Xem toàn bộ báo cáo, thống kê
- Cấu hình hệ thống

### 2. **Quản lý (Manager)**
- Quản lý phòng trọ, khách hàng
- Lập hợp đồng, hóa đơn
- Thu tiền, in biên lai
- Xem thống kê
- **Không có quyền:** Quản lý tài khoản admin

### 3. **Người thuê (User)**
- Xem thông tin phòng của mình
- Xem hợp đồng thuê
- Xem hóa đơn cần thanh toán
- Thanh toán trực tuyến (nếu có)
- Xem lịch sử thanh toán
- Đổi mật khẩu cá nhân

---

## 📊 TÍNH NĂNG NỔI BẬT

### 1. **Tự động hóa**
- Tính tiền điện/nước tự động từ chỉ số
- Lập hóa đơn tự động hàng tháng
- Tính tổng tiền các khoản thu
- Cập nhật trạng thái phòng tự động

### 2. **Báo cáo & Thống kê**
- Dashboard trực quan với số liệu thời gian thực
- Thống kê doanh thu theo tháng/năm
- Báo cáo công nợ
- Danh sách phòng trống/đã thuê

### 3. **Giao diện thân thiện**
- Material Design hiện đại
- Responsive và tối ưu hiệu suất
- Hỗ trợ tiếng Việt đầy đủ
- Hover effects, smooth transitions
- Icon và màu sắc trực quan

### 4. **Bảo mật**
- Mật khẩu được mã hóa (khuyến nghị BCrypt)
- Session management an toàn
- SQL injection prevention (PreparedStatement)
- Phân quyền chi tiết
- Bắt buộc đổi mật khẩu mặc định

### 5. **In ấn & Xuất file**
- In hóa đơn
- In biên lai thu tiền
- In hợp đồng
- Xuất báo cáo Excel (có thể mở rộng)

---

## 🚀 HƯỚNG DẪN CÀI ĐẶT

### **Yêu cầu hệ thống:**
- **Java JDK:** 17 trở lên
- **Database:** SQL Server 2019+
- **RAM:** Tối thiểu 4GB
- **OS:** Windows 10+, macOS, Linux

### **Các bước cài đặt:**

#### 1. **Clone project:**
```bash
git clone <repository-url>
cd quanlyphongtro
```

#### 2. **Cấu hình database:**
```sql
-- Tạo database
CREATE DATABASE QuanLyNhaTro;
GO

-- Import các file SQL
-- Chạy lần lượt:
sql/create_bienlai_and_procs.sql
sql/create_ChiSoDienNuoc.sql
```

#### 3. **Cấu hình kết nối:**
Mở file `src/DAO/connection.java` và cập nhật:
```java
String url = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyNhaTro";
String user = "sa";
String password = "your_password";
```

#### 4. **Build project:**
```bash
# Compile với UTF-8 encoding
javac -encoding UTF-8 -d build/classes -cp "lib/*" src/util/*.java src/DTO/*.java src/DAO/*.java src/BLL/*.java src/GUI/*.java

# Hoặc dùng NetBeans: Clean and Build (F11)
```

#### 5. **Chạy ứng dụng:**
```bash
java -cp "build/classes;lib/*" GUI.App

# Hoặc trong NetBeans: Run Project (F6)
```

#### 6. **Đăng nhập lần đầu:**
- **Tài khoản admin mặc định:**
  - Username: `admin`
  - Password: `admin123`
- Hệ thống sẽ yêu cầu đổi mật khẩu lần đầu

---

## 📁 CẤU TRÚC THỨ MỤC

```
quanlyphongtro/
│
├── build/                      # Compiled classes
│   └── classes/
│       ├── BLL/
│       ├── DAO/
│       ├── DTO/
│       ├── GUI/
│       └── util/
│
├── lib/                        # External libraries
│   └── mssql-jdbc-*.jar       # SQL Server driver
│
├── nbproject/                  # NetBeans config
│
├── src/                        # Source code
│   ├── BLL/                   # Business Logic Layer
│   │   ├── BLL_dangnhap.java
│   │   ├── BLL_phong.java
│   │   ├── BLL_KhachHang.java
│   │   ├── BLL_HopDongBLL.java
│   │   ├── BLL_HoaDon.java
│   │   ├── BLL_ThuTien.java
│   │   ├── BLL_ChiSoDienNuoc.java
│   │   └── BLL_ThongKe.java
│   │
│   ├── DAO/                   # Data Access Layer
│   │   ├── connection.java
│   │   ├── DAO_user.java
│   │   ├── DAO_phong.java
│   │   ├── DAO_khachhang.java
│   │   ├── DAO_HopDongDAO.java
│   │   ├── DAO_HoaDon.java
│   │   ├── DAO_ThuTien.java
│   │   └── DAO_ThongKe.java
│   │
│   ├── DTO/                   # Data Transfer Objects
│   │   ├── DTO_user.java
│   │   ├── DTO_phong.java
│   │   ├── DTO_KhachHang.java
│   │   ├── DTO_HopDong.java
│   │   ├── DTO_HoaDon.java
│   │   ├── DTO_BienLai.java
│   │   └── DTO_ChiSoDienNuoc.java
│   │
│   ├── GUI/                   # Presentation Layer
│   │   ├── App.java           # Main entry point
│   │   ├── GUI_dangnhap.java  # Login screen
│   │   ├── GUI_main.java      # Admin dashboard
│   │   ├── GUI_user.java      # User dashboard
│   │   ├── GUI_phong.java     # Room management
│   │   ├── GUI_khachhang.java # Customer management
│   │   ├── GUI_hopdong.java   # Contract management
│   │   ├── GUI_HoaDon.java    # Invoice management
│   │   ├── GUI_ThuTien.java   # Payment collection
│   │   ├── GUI_ChiSoDienNuoc.java  # Utility meter
│   │   ├── GUI_ThongKePanel.java   # Statistics
│   │   └── GUI_LichSuThanhToan.java # Payment history
│   │
│   ├── util/                  # Utility classes
│   │   ├── UITheme.java       # Material Design theme
│   │   ├── UIComponents.java  # Custom components
│   │   └── CurrencyUtil.java  # Currency formatting
│   │
│   └── hinh/                  # Images/Icons
│
├── sql/                       # Database scripts
│   ├── create_bienlai_and_procs.sql
│   └── create_ChiSoDienNuoc.sql
│
├── build.xml                  # Ant build config
├── BUILD.md                   # Build instructions
├── README.md                  # Project readme
└── BAO_CAO_TONG_QUAN.md      # This document
```

---

## 🎯 LUỒNG HOẠT ĐỘNG CHÍNH

### **1. Luồng thuê phòng:**
```
[Khách hàng đến] 
    → [Tạo hồ sơ khách hàng - GUI_khachhang]
    → [Chọn phòng trống - GUI_phong]
    → [Ký hợp đồng - GUI_hopdong]
    → [Cập nhật trạng thái phòng: Đã thuê]
    → [Tạo tài khoản user cho khách]
```

### **2. Luồng thu tiền hàng tháng:**
```
[Cuối tháng]
    → [Nhập chỉ số điện nước - GUI_ChiSoDienNuoc]
    → [Hệ thống lập hóa đơn tự động - GUI_HoaDon]
    → [Thông báo khách hàng]
    → [Khách thanh toán - GUI_ThuTien]
    → [In biên lai - GUI_XemBienLai]
    → [Cập nhật trạng thái hóa đơn: Đã thanh toán]
```

### **3. Luồng trả phòng:**
```
[Khách trả phòng]
    → [Kiểm tra công nợ]
    → [Thanh toán đầy đủ]
    → [Kết thúc hợp đồng]
    → [Cập nhật trạng thái phòng: Trống]
    → [Trả tiền cọc]
```

---

## 📈 ƯU ĐIỂM & HẠN CHẾ

### **Ưu điểm:**
✅ Kiến trúc MVC rõ ràng, dễ bảo trì  
✅ Giao diện Material Design hiện đại  
✅ Tự động hóa tính toán tiền điện/nước  
✅ Phân quyền người dùng chi tiết  
✅ Lưu trữ biên lai điện tử  
✅ Thống kê trực quan  
✅ Code Java chuẩn, dễ mở rộng  

### **Hạn chế & Hướng phát triển:**
⚠️ **Chưa có:**
- Backup/Restore database tự động
- Gửi email/SMS thông báo hóa đơn
- Thanh toán online (VNPay, Momo)
- Export báo cáo Excel/PDF
- Dark mode
- Multi-language support
- Mobile app companion

🚀 **Có thể mở rộng:**
- Tích hợp thanh toán điện tử
- Hệ thống nhắc nhở tự động
- Quản lý bảo trì, sửa chữa
- Quản lý nhân viên
- Module kế toán chi tiết
- API RESTful cho mobile app
- Cloud deployment

---

## 🧪 TESTING & QA

### **Test Cases chính:**

#### 1. **Đăng nhập:**
- ✅ Đăng nhập đúng tài khoản/mật khẩu
- ✅ Đăng nhập sai → Hiển thị lỗi
- ✅ Phân quyền đúng role
- ✅ Bắt buộc đổi mật khẩu lần đầu

#### 2. **Quản lý phòng:**
- ✅ Thêm phòng mới
- ✅ Sửa thông tin phòng
- ✅ Xóa phòng (không có hợp đồng)
- ✅ Đổi trạng thái phòng

#### 3. **Lập hóa đơn:**
- ✅ Tính tiền điện/nước chính xác
- ✅ Tổng tiền = Tổng các khoản
- ✅ Không lập hóa đơn trùng tháng

#### 4. **Thu tiền:**
- ✅ Cập nhật trạng thái hóa đơn
- ✅ Lưu biên lai vào database
- ✅ In biên lai đúng thông tin

#### 5. **Thống kê:**
- ✅ Số liệu đúng với database
- ✅ Cập nhật realtime
- ✅ Tính toán doanh thu chính xác

---

## 📞 HỖ TRỢ & LIÊN HỆ

**Tài liệu tham khảo:**
- Java Swing Documentation: https://docs.oracle.com/javase/tutorial/uiswing/
- SQL Server Documentation: https://docs.microsoft.com/sql/
- Material Design Guidelines: https://material.io/design

**Xử lý lỗi thường gặp:**
- **Lỗi kết nối database:** Kiểm tra SQL Server service đã chạy, kiểm tra connection string
- **Lỗi encoding:** Build với `-encoding UTF-8`
- **Lỗi JDBC:** Kiểm tra JDBC driver trong lib/
- **Lỗi permission:** Chạy SQL Server với Mixed Authentication Mode

---

## 📝 CHANGELOG

### Version 2.0 (Current)
- ✨ Redesign toàn bộ UI với Material Design
- ✨ Thêm UITheme system cho consistent styling
- ✨ Cải thiện UX cho trang user dashboard
- ✨ Thêm chức năng lịch sử thanh toán
- ✨ Tối ưu hóa hiệu suất query
- 🐛 Fix encoding UTF-8 issues
- 🐛 Fix các lỗi validation form
- 🗑️ Loại bỏ icon/emoji cho tính tương thích

### Version 1.0
- 🎉 Release ban đầu
- ✅ Các chức năng cơ bản: Phòng, Khách hàng, Hóa đơn
- ✅ Đăng nhập & phân quyền
- ✅ In biên lai

---

## 🏆 KẾT LUẬN

Hệ thống Quản lý Nhà trọ là một ứng dụng desktop hoàn chỉnh, được phát triển với kiến trúc MVC chuẩn, giao diện Material Design hiện đại, và đầy đủ tính năng quản lý từ A-Z cho nhà trọ.

**Điểm nổi bật:**
- 🎨 UI/UX chuyên nghiệp (9/10)
- 🏗️ Architecture rõ ràng, dễ maintain
- 🔒 Bảo mật tốt với phân quyền chi tiết
- ⚡ Performance tối ưu
- 🌐 Hỗ trợ tiếng Việt đầy đủ

**Phù hợp cho:**
- Đồ án tốt nghiệp
- Đồ án môn học Java/CSDL
- Dự án thực tế cho nhà trọ vừa & nhỏ
- Học tập về MVC pattern và Swing

---

**Tác giả:** [Tên sinh viên]  
**Ngày hoàn thành:** Tháng 3, 2026  
**Phiên bản:** 2.0  

---

*📌 Lưu ý: Tài liệu này được tạo cho mục đích báo cáo đồ án. Để biết thêm chi tiết kỹ thuật, vui lòng tham khảo source code và file BUILD.md*

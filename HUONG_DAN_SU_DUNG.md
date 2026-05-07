# HƯỚNG DẪN SỬ DỤNG - HỆ THỐNG QUẢN LÝ NHÀ TRỌ

## 📖 MỤC LỤC

1. [Giới thiệu](#giới-thiệu)
2. [Hướng dẫn đăng nhập](#hướng-dẫn-đăng-nhập)
3. [Chức năng Admin/Quản lý](#chức-năng-adminquản-lý)
4. [Chức năng Người thuê](#chức-năng-người-thuê)
5. [Các tình huống sử dụng](#các-tình-huống-sử-dụng)
6. [FAQ](#faq)

---

## 🌟 GIỚI THIỆU

Hệ thống Quản lý Nhà trọ là phần mềm desktop hỗ trợ quản lý toàn diện hoạt động kinh doanh nhà trọ, bao gồm:

- ✅ Quản lý phòng trọ và khách thuê
- ✅ Lập hợp đồng thuê phòng
- ✅ Quản lý điện nước hàng tháng
- ✅ Lập hóa đơn và thu tiền tự động
- ✅ In biên lai điện tử
- ✅ Báo cáo thống kê doanh thu

**Phù hợp cho:** Chủ nhà trọ, quản lý nhà trọ, cơ sở cho thuê phòng trọ

---

## 🔐 HƯỚNG DẪN ĐĂNG NHẬP

### Màn hình đăng nhập

![Login Screen](docs/images/login.png)

**Bước 1:** Mở ứng dụng Quản lý Nhà trọ

**Bước 2:** Nhập thông tin đăng nhập:
- **Tên đăng nhập:** Tài khoản được cấp
- **Mật khẩu:** Mật khẩu của bạn

**Bước 3:** Click nút **"ĐĂNG NHẬP"**

### Tài khoản mặc định

#### Admin:
- **Username:** `admin`
- **Password:** `admin123`
- **Quyền:** Toàn quyền quản trị hệ thống

#### Người thuê mẫu:
- **Username:** `user01`
- **Password:** `123456`
- **Quyền:** Xem thông tin phòng và thanh toán

### Đổi mật khẩu lần đầu

Khi đăng nhập lần đầu, hệ thống yêu cầu đổi mật khẩu:

1. Nhập **mật khẩu cũ** (mật khẩu mặc định)
2. Nhập **mật khẩu mới** (tối thiểu 6 ký tự)
3. **Nhập lại mật khẩu** để xác nhận
4. Click **OK** để hoàn tất

⚠️ **Lưu ý:** Bắt buộc phải đổi mật khẩu để tiếp tục sử dụng!

### Đăng ký tài khoản mới

Nếu chưa có tài khoản, click **"Tạo tài khoản mới"**:

1. Điền đầy đủ thông tin:
   - Họ tên
   - SĐT
   - Email
   - Tên đăng nhập (duy nhất)
   - Mật khẩu
2. Click **"Đăng ký"**
3. Tài khoản mới được tạo với quyền **User**
4. Liên hệ Admin để nâng quyền (nếu cần)

---

## 👨‍💼 CHỨC NĂNG ADMIN/QUẢN LÝ

### 1. DASHBOARD - Tổng quan

Sau khi đăng nhập thành công, bạn sẽ thấy Dashboard với:

#### Thẻ thống kê (Statistics Cards):
- **Tổng phòng:** Tổng số phòng trong hệ thống
- **Phòng trống:** Số phòng đang trống
- **Tổng khách hàng:** Số lượng khách đã đăng ký
- **Khách đang thuê:** Số khách đang thuê phòng
- **Doanh thu tháng:** Tổng tiền đã thu trong tháng
- **Tổng công nợ:** Tổng tiền chưa thu

#### Danh sách phòng:
- Hiển thị tất cả phòng dạng thẻ (cards)
- **Màu xanh:** Phòng trống
- **Màu đỏ:** Phòng đã thuê
- Click vào phòng để xem chi tiết

---

### 2. QUẢN LÝ PHÒNG

#### Menu: **Phòng**

#### 2.1. Xem danh sách phòng

- Bảng hiển thị tất cả phòng với thông tin:
  - Mã phòng
  - Tên phòng
  - Giá thuê
  - Trạng thái (Trống/Đang thuê/Bảo trì)
  - Khách hàng hiện tại

#### 2.2. Thêm phòng mới

**Bước 1:** Click nút **"+ Thêm"**

**Bước 2:** Điền thông tin phòng:
- **Tên phòng:** VD: P101, P201, A01...
- **Diện tích:** Diện tích phòng (m²)
- **Giá thuê:** Giá thuê hàng tháng (VNĐ)
- **Trạng thái:** Chọn "Trống" cho phòng mới
- **Mô tả:** Thông tin thêm (tùy chọn)

**Bước 3:** Click **"Lưu"**

✅ **Kết quả:** Phòng mới được thêm vào hệ thống

#### 2.3. Sửa thông tin phòng

**Bước 1:** Chọn phòng cần sửa trong bảng

**Bước 2:** Click nút **"Sửa"**

**Bước 3:** Cập nhật thông tin

**Bước 4:** Click **"Lưu"**

#### 2.4. Xóa phòng

**Bước 1:** Chọn phòng cần xóa

**Bước 2:** Click nút **"✕ Xóa"**

**Bước 3:** Xác nhận xóa

⚠️ **Lưu ý:** Không thể xóa phòng đang có hợp đồng

#### 2.5. Đổi trạng thái nhanh

- Chọn phòng
- Chọn trạng thái mới từ ComboBox
- Click **"Đổi trạng thái"**

**Các trạng thái:**
- 🟢 **Trống:** Phòng sẵn sàng cho thuê
- 🔴 **Đang thuê:** Phòng đã có người thuê
- 🟡 **Bảo trì:** Phòng đang sửa chữa

---

### 3. QUẢN LÝ KHÁCH HÀNG

#### Menu: **Khách hàng**

#### 3.1. Thêm khách hàng mới

**Bước 1:** Click **"+ Thêm"**

**Bước 2:** Điền thông tin:
- **Họ tên:** Họ tên đầy đủ
- **CMND/CCCD:** Số giấy tờ tùy thân
- **Số điện thoại:** SĐT liên hệ
- **Email:** Email (tùy chọn)
- **Địa chỉ:** Địa chỉ thường trú
- **Ngày sinh:** Chọn từ lịch
- **Giới tính:** Nam/Nữ/Khác

**Bước 3:** Click **"Lưu"**

#### 3.2. Sửa thông tin khách hàng

- Chọn khách hàng trong bảng
- Click **"Sửa"**
- Cập nhật thông tin
- Click **"Lưu"**

#### 3.3. Tìm kiếm khách hàng

- Nhập từ khóa vào ô tìm kiếm
- Hệ thống tìm theo:
  - Họ tên
  - CMND
  - SĐT

---

### 4. QUẢN LÝ HỢP ĐỒNG

#### Menu: **Hợp đồng**

#### 4.1. Lập hợp đồng thuê phòng

**Bước 1:** Click **"Lập hợp đồng"**

**Bước 2:** Điền thông tin:

**A. Chọn phòng:**
- ComboBox hiển thị các phòng **đang trống**
- Chọn phòng muốn cho thuê

**B. Chọn khách hàng:**
- ComboBox hiển thị danh sách khách hàng
- Hoặc click **"Thêm khách mới"** nếu chưa có

**C. Thời hạn hợp đồng:**
- **Ngày bắt đầu:** Chọn từ lịch
- **Ngày kết thúc:** Chọn từ lịch
- Hệ thống tính số tháng tự động

**D. Điều khoản tài chính:**
- **Giá thuê:** Tự động lấy từ giá phòng (có thể sửa)
- **Tiền cọc:** Thường = 1-2 tháng tiền phòng
- **Điều khoản:** Ghi các thỏa thuận khác

**Bước 3:** Click **"Tạo hợp đồng"**

✅ **Kết quả:** 
- Hợp đồng được tạo
- Trạng thái phòng → "Đang thuê"
- Có thể in hợp đồng

#### 4.2. Xem danh sách hợp đồng

- Bảng hiển thị tất cả hợp đồng
- Thông tin: Mã HĐ, Phòng, Khách hàng, Thời hạn, Trạng thái

#### 4.3. Kết thúc hợp đồng

- Chọn hợp đồng
- Click **"Kết thúc"**
- Xác nhận
- Trạng thái phòng → "Trống"

---

### 5. QUẢN LÝ ĐIỆN NƯỚC

#### Menu: **Chỉ số điện nước**

#### 5.1. Nhập chỉ số hàng tháng

**Thời điểm:** Cuối mỗi tháng

**Bước 1:** Click **"+ Thêm mới"**

**Bước 2:** Điền thông tin:

**A. Chọn phòng:**
- Chọn phòng cần nhập chỉ số

**B. Thời gian:**
- **Tháng:** Chọn tháng (1-12)
- **Năm:** Chọn năm

**C. Chỉ số điện:**
- **Chỉ số cũ:** Tự động lấy từ tháng trước
- **Chỉ số mới:** Nhập số hiện tại trên đồng hồ điện
- **Đơn giá:** 3,500 VNĐ/kWh (có thể sửa)

**D. Chỉ số nước:**
- **Chỉ số cũ:** Tự động lấy từ tháng trước
- **Chỉ số mới:** Nhập số hiện tại trên đồng hồ nước
- **Đơn giá:** 20,000 VNĐ/m³ (có thể sửa)

**Bước 3:** Click **"Lưu"**

✅ **Kết quả:** Hệ thống tính:
```
Tiền điện = (Chỉ số mới - Chỉ số cũ) × Đơn giá điện
Tiền nước = (Chỉ số mới - Chỉ số cũ) × Đơn giá nước
```

#### 5.2. Xem lịch sử chỉ số

- Bảng hiển thị lịch sử điện nước của từng phòng
- Có thể lọc theo phòng, tháng

---

### 6. QUẢN LÝ HÓA ĐƠN

#### Menu: **Hóa đơn**

#### 6.1. Lập hóa đơn tự động

**Bước 1:** Click **"Lập hóa đơn tháng"**

**Bước 2:** Chọn **tháng/năm** cần lập

**Bước 3:** Hệ thống tự động:
- Lấy **tiền phòng** từ hợp đồng
- Lấy **tiền điện/nước** từ chỉ số đã nhập
- Cộng các **phụ thu:** Internet, rác, etc.
- Tính **tổng tiền**

**Bước 4:** Xem trước và xác nhận

✅ **Kết quả:** Hóa đơn được tạo với trạng thái "Chưa thanh toán"

#### 6.2. Lập hóa đơn thủ công

**Bước 1:** Click **"Lập hóa đơn thủ công"**

**Bước 2:** Điền thông tin:
- Chọn hợp đồng
- Tháng/năm
- Nhập từng khoản tiền:
  - Tiền phòng
  - Tiền điện
  - Tiền nước
  - Internet (tùy chọn)
  - Rác (tùy chọn)
  - Khác (tùy chọn)

**Bước 3:** Click **"Lập hóa đơn"**

#### 6.3. Xem danh sách hóa đơn

Bảng hiển thị:
- **Màu đỏ:** Chưa thanh toán
- **Màu xanh:** Đã thanh toán

**Lọc theo:**
- Tháng/năm
- Trạng thái
- Phòng

---

### 7. THU TIỀN & IN BIÊN LAI

#### Menu: **Thu tiền**

#### 7.1. Thu tiền hóa đơn

**Bước 1:** Click **"Thu tiền"**

**Bước 2:** Tìm hóa đơn:
- **Cách 1:** Nhập mã hóa đơn
- **Cách 2:** Tìm theo phòng
- **Cách 3:** Click vào hóa đơn trong bảng

**Bước 3:** Kiểm tra thông tin hóa đơn:
```
┌─────────────────────────────────┐
│  HÓA ĐƠN THÁNG 3/2026          │
├─────────────────────────────────┤
│  Phòng: P101                    │
│  Khách hàng: Nguyễn Văn A       │
│                                 │
│  Tiền phòng:      2,000,000 đ   │
│  Tiền điện:         350,000 đ   │
│  Tiền nước:         120,000 đ   │
│  Internet:          100,000 đ   │
│  Rác:                50,000 đ   │
│  ─────────────────────────────  │
│  TỔNG CỘNG:       2,620,000 đ   │
└─────────────────────────────────┘
```

**Bước 4:** Nhập thông tin thu tiền:
- **Số tiền thu:** (tự động = Tổng tiền)
- **Người thu:** Tên bạn (tự động)
- **Ngày thu:** Hôm nay (tự động)

**Bước 5:** Click **"Xác nhận thanh toán"**

✅ **Kết quả:**
- Trạng thái hóa đơn → "Đã thanh toán"
- Biên lai được tạo và lưu vào hệ thống
- Có thể in biên lai ngay

#### 7.2. In biên lai

**Sau khi thu tiền thành công:**

**Bước 1:** Click **"In biên lai"**

**Bước 2:** Xem trước biên lai:
```
╔═════════════════════════════════════════╗
║        BIÊN LAI THU TIỀN NHÀ TRỌ        ║
╠═════════════════════════════════════════╣
║  Mã biên lai: BL0001234                 ║
║  Ngày thu: 03/03/2026 14:30             ║
╠═════════════════════════════════════════╣
║  Người thuê: Nguyễn Văn A               ║
║  Phòng: P101                            ║
║  Tháng: 3/2026                          ║
╠═════════════════════════════════════════╣
║  Chi tiết:                              ║
║    - Tiền phòng:      2,000,000 đ       ║
║    - Tiền điện:         350,000 đ       ║
║    - Tiền nước:         120,000 đ       ║
║    - Internet:          100,000 đ       ║
║    - Rác:                50,000 đ       ║
║  ───────────────────────────────────    ║
║  TỔNG CỘNG:           2,620,000 đ       ║
╠═════════════════════════════════════════╣
║  Người thu: Nguyễn Thị B                ║
║  Chữ ký: _______________                ║
╚═════════════════════════════════════════╝
```

**Bước 3:** Click **"In"** để in ra máy in

**Hoặc:**
- **"Xuất PDF"** để lưu file
- **"Gửi Email"** gửi cho khách (nếu có)

#### 7.3. Xem lại biên lai đã in

**Menu: Lịch sử thanh toán**

- Chọn hóa đơn đã thanh toán
- Click **"Xem biên lai"**
- Có thể in lại

---

### 8. THỐNG KÊ & BÁO CÁO

#### Menu: **Thống kê**

#### 8.1. Dashboard thống kê

**Thẻ thống kê phòng:**
- Tổng phòng
- Phòng trống
- Phòng đã thuê
- Phòng bảo trì
- Tỷ lệ lấp đầy (%)

**Thẻ thống kê khách:**
- Tổng khách hàng
- Khách đang thuê
- Hợp đồng còn hiệu lực

**Thẻ thống kê tài chính:**
- **Doanh thu tháng hiện tại**
  - Ví dụ: 15,000,000 đ
- **Công nợ**
  - Tổng tiền chưa thu: 5,000,000 đ
  - Số hóa đơn chưa thanh toán: 3
- **Tỷ lệ thu hồi:** 75%

#### 8.2. Báo cáo doanh thu theo tháng

**Bước 1:** Chọn **tháng/năm**

**Bước 2:** Click **"Xem báo cáo"**

**Kết quả hiển thị:**
```
DOANH THU THÁNG 3/2026
─────────────────────────────────
Tổng hóa đơn:              20
Đã thu:                    15
Chưa thu:                   5
─────────────────────────────────
Tổng doanh thu:   50,000,000 đ
Đã thu:           37,500,000 đ
Còn nợ:           12,500,000 đ
─────────────────────────────────
Tỷ lệ thu:                 75%
```

#### 8.3. Báo cáo theo phòng

- Chọn phòng
- Xem lịch sử:
  - Hợp đồng
  - Hóa đơn
  - Thanh toán
  - Điện nước

---

### 9. QUẢN LÝ TÀI KHOẢN

#### Menu: **Tài khoản**

**Chỉ dành cho Admin**

#### 9.1. Xem danh sách tài khoản

Bảng hiển thị tất cả user:
- Tên đăng nhập
- Họ tên
- Quyền (Admin/Quản lý/User)
- Trạng thái (Hoạt động/Khóa)

#### 9.2. Phân quyền tài khoản

**Bước 1:** Chọn user

**Bước 2:** Click **"Sửa"**

**Bước 3:** Chọn quyền mới:
- **Admin:** Toàn quyền
- **Quản lý:** Quản lý phòng, thu tiền
- **User:** Chỉ xem thông tin của mình

**Bước 4:** Click **"Lưu"**

#### 9.3. Khóa/Mở khóa tài khoản

- Chọn user
- Click **"Khóa"** hoặc **"Mở khóa"**
- Xác nhận

#### 9.4. Reset mật khẩu

- Chọn user
- Click **"Reset mật khẩu"**
- Mật khẩu mới: `123456`
- User phải đổi lại khi đăng nhập

---

## 👤 CHỨC NĂNG NGƯỜI THUÊ

Sau khi đăng nhập với tài khoản User, bạn thấy giao diện người thuê.

### 1. DASHBOARD NGƯỜI THUÊ

#### Thông tin hiển thị:

**A. Thông tin phòng:**
```
┌──────────────────────────┐
│   THÔNG TIN PHÒNG        │
├──────────────────────────┤
│  Tên phòng: P101         │
│  Giá phòng: 2,000,000 đ  │
│  Trạng thái: Đang thuê   │
└──────────────────────────┘
```

**B. Thông tin hợp đồng:**
```
┌──────────────────────────┐
│       HỢP ĐỒNG           │
├──────────────────────────┤
│  Mã HĐ: HD001            │
│  Giá thuê: 2,000,000 đ   │
│  Tiền cọc: 4,000,000 đ   │
│  Bắt đầu: 01/01/2026     │
│  Kết thúc: 31/12/2026    │
└──────────────────────────┘
```

**C. Thanh toán:**
```
┌──────────────────────────────────┐
│         THANH TOÁN               │
├──────────────────────────────────┤
│  Số tiền cần thanh toán:         │
│                                  │
│      2,620,000 VNĐ               │
│                                  │
│  — CHƯA THANH TOÁN —             │
│                                  │
│  [     THANH TOÁN     ]          │
└──────────────────────────────────┘
```

**D. Lịch sử thanh toán:**

Bảng hiển thị các hóa đơn đã thanh toán:
| Tháng | Tổng tiền | Ngày thu | Trạng thái |
|-------|-----------|----------|------------|
| 2/2026 | 2,500,000 | 28/02 | Đã TT |
| 1/2026 | 2,450,000 | 31/01 | Đã TT |

---

### 2. MENU NGƯỜI THUÊ

#### 2.1. Trang chủ
- Dashboard như trên

#### 2.2. Thông tin phòng
- Xem chi tiết phòng đang thuê
- Không thể chỉnh sửa

#### 2.3. Hợp đồng
- Xem hợp đồng thuê phòng
- Xem điều khoản
- Tải hợp đồng PDF

#### 2.4. Thu tiền
- Xem hóa đơn chưa thanh toán
- Click **"Thanh toán"** để thông báo đã thanh toán
- ⚠️ Chờ admin xác nhận

#### 2.5. Lịch sử thanh toán
- Xem tất cả hóa đơn đã thanh toán
- Click **"Xem biên lai"** để xem chi tiết
- Có thể tải biên lai

#### 2.6. Đổi mật khẩu
- Đổi mật khẩu cá nhân
- Tương tự hướng dẫn ở phần đầu

#### 2.7. Đăng xuất
- Thoát khỏi tài khoản

---

## 💼 CÁC TÌNH HUỐNG SỬ DỤNG

### Tình huống 1: Khách mới đến thuê phòng

**Diễn biến:**
1. Khách đến xem phòng P101
2. Khách đồng ý thuê

**Các bước thực hiện:**

**Bước 1: Tạo hồ sơ khách**
- Menu **Khách hàng** → **+ Thêm**
- Điền thông tin khách
- Lưu

**Bước 2: Lập hợp đồng**
- Menu **Hợp đồng** → **Lập hợp đồng**
- Chọn phòng: P101
- Chọn khách vừa tạo
- Điền ngày bắt đầu/kết thúc
- Nhập giá thuê, tiền cọc
- Tạo hợp đồng

**Bước 3: Tạo tài khoản cho khách**
- Menu **Tài khoản** → **Thêm**
- Tạo username/password
- Gán role = "User"
- Lưu và giao cho khách

**Bước 4: Thu tiền cọc**
- Menu **Thu tiền**
- Lập phiếu thu tiền cọc
- In biên lai

✅ **Kết quả:** Khách nhận phòng và có tài khoản để theo dõi

---

### Tình huống 2: Cuối tháng thu tiền phòng

**Diễn biến:** Tháng 3 kết thúc, thu tiền tất cả phòng

**Các bước thực hiện:**

**Bước 1: Nhập chỉ số điện nước**
- Menu **Chỉ số điện nước** → **+ Thêm mới**
- Nhập từng phòng một:
  - Chọn phòng
  - Chọn tháng 3, năm 2026
  - Nhập chỉ số điện mới
  - Nhập chỉ số nước mới
  - Lưu
- Lặp lại cho tất cả phòng

**Bước 2: Lập hóa đơn**
- Menu **Hóa đơn** → **Lập hóa đơn tháng**
- Chọn tháng 3/2026
- Hệ thống tự động tạo hóa đơn cho tất cả phòng
- Kiểm tra và xác nhận

**Bước 3: Thông báo khách hàng**
- Gọi điện hoặc nhắn tin
- Hoặc khách tự xem qua tài khoản User

**Bước 4: Thu tiền**
- Khi khách đến thanh toán:
  - Menu **Thu tiền**
  - Tìm hóa đơn của khách
  - Xác nhận thanh toán
  - In biên lai cho khách

**Bước 5: Theo dõi công nợ**
- Xem Dashboard để biết còn bao nhiêu hóa đơn chưa thu
- Nhắc nhở khách chưa thanh toán

---

### Tình huống 3: Khách trả phòng

**Diễn biến:** Khách P101 thông báo trả phòng

**Các bước thực hiện:**

**Bước 1: Kiểm tra công nợ**
- Menu **Hóa đơn**
- Lọc theo phòng P101
- Kiểm tra có hóa đơn chưa thanh toán không

**Bước 2: Thu tiền nợ (nếu có)**
- Thu hết các khoản nợ
- In biên lai

**Bước 3: Kết thúc hợp đồng**
- Menu **Hợp đồng**
- Chọn hợp đồng của P101
- Click **"Kết thúc"**

**Bước 4: Hoàn trả tiền cọc**
- Tính toán:
  - Tiền cọc ban đầu
  - Trừ (nếu có): Phí vệ sinh, hư hỏng
- Lập phiếu chi tiền cọc
- Giao tiền cho khách

**Bước 5: Cập nhật trạng thái phòng**
- Menu **Phòng**
- Chọn P101
- Đổi trạng thái → "Trống"

✅ **Kết quả:** Phòng P101 sẵn sàng cho khách mới

---

### Tình huống 4: Khách quên mật khẩu

**Diễn biến:** Khách gọi điện báo quên mật khẩu tài khoản

**Các bước xử lý:**

**Bước 1: Xác minh khách hàng**
- Hỏi thông tin: Họ tên, CMND, Phòng
- Kiểm tra trong hệ thống

**Bước 2: Reset mật khẩu**
- Menu **Tài khoản**
- Tìm tài khoản của khách
- Click **"Reset mật khẩu"**

**Bước 3: Thông báo khách**
- Mật khẩu mới: `123456`
- Yêu cầu khách đổi mật khẩu khi đăng nhập

✅ **Kết quả:** Khách có thể đăng nhập lại

---

## ❓ FAQ - CÂU HỎI THƯỜNG GẶP

### Q1: Làm sao để backup dữ liệu?

**A:** Backup database SQL Server:
```sql
-- Trong SQL Server Management Studio
BACKUP DATABASE QuanLyNhaTro
TO DISK = 'C:\Backup\QuanLyNhaTro.bak'
WITH FORMAT, COMPRESSION;
```

Hoặc dùng lệnh tự động backup hàng ngày.

---

### Q2: Có thể thay đổi đơn giá điện/nước không?

**A:** Có!
- Khi nhập chỉ số điện nước
- Sửa trường **"Đơn giá điện"** và **"Đơn giá nước"**
- Hệ thống tính theo giá mới

---

### Q3: Nếu nhập sai chỉ số điện nước?

**A:** 
- Menu **Chỉ số điện nước**
- Tìm bản ghi sai
- Click **"Sửa"**
- Cập nhật chỉ số đúng
- Lưu

⚠️ **Lưu ý:** Nếu đã lập hóa đơn, cần xóa hóa đơn cũ và lập lại.

---

### Q4: Làm sao in nhiều biên lai cùng lúc?

**A:**
- Menu **Lịch sử thanh toán**
- Tích chọn nhiều hóa đơn
- Click **"In nhiều biên lai"**
- Hoặc xuất danh sách ra Excel rồi in

---

### Q5: Quên mật khẩu Admin?

**A:** Phải truy cập database trực tiếp:
```sql
-- Reset password admin về 123456
UPDATE Users 
SET MatKhau = '123456', BatBuocDoiMatKhau = 1
WHERE TenDangNhap = 'admin';
```

⚠️ **Bảo mật:** Nên mã hóa mật khẩu bằng BCrypt trong thực tế.

---

### Q6: Có thể cho nhiều người dùng cùng 1 tài khoản không?

**A:** Không nên! Tạo tài khoản riêng cho mỗi người để:
- Phân quyền rõ ràng
- Theo dõi ai làm gì
- Tăng tính bảo mật

---

### Q7: Làm sao export báo cáo ra Excel?

**A:** (Chức năng mở rộng - chưa có trong phiên bản hiện tại)

Cách làm:
1. Copy dữ liệu từ bảng (Ctrl+C)
2. Paste vào Excel (Ctrl+V)
3. Format lại

---

### Q8: Hệ thống có tự động nhắc nhở thu tiền không?

**A:** (Chức năng mở rộng - chưa có)

Hiện tại:
- Xem Dashboard để biết công nợ
- Gọi điện/nhắn tin thủ công

Tương lai có thể thêm:
- Gửi email tự động
- Gửi SMS nhắc nhở

---

### Q9: Có thể quản lý nhiều nhà trọ không?

**A:** Hiện tại: 1 cơ sở dữ liệu = 1 nhà trọ

Nếu muốn quản lý nhiều:
- **Cách 1:** Tạo nhiều database riêng
- **Cách 2:** Thêm trường "Mã cơ sở" vào tất cả bảng
- **Cách 3:** Dùng nhiều phiên bản app

---

### Q10: Lỗi "Không kết nối được database"?

**A:** Kiểm tra:
1. **SQL Server đã chạy chưa?**
   - Mở Services → SQL Server → Start

2. **Connection string đúng chưa?**
   ```java
   // Trong connection.java
   String url = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyNhaTro";
   ```

3. **Authentication Mode:**
   - SQL Server phải enable "SQL Server and Windows Authentication"

4. **Firewall:**
   - Allow port 1433

---

## 📞 HỖ TRỢ

**Email:** support@example.com  
**Hotline:** 0123-456-789  
**Giờ hỗ trợ:** 8:00 - 17:00 (T2-T6)

---

**Chúc bạn sử dụng hệ thống hiệu quả!** 🎉

---

*Tài liệu người dùng - Phiên bản 2.0 - Cập nhật: Tháng 3, 2026*

# HƯỚNG DẪN SỬ DỤNG CHỨC NĂNG HỢP ĐỒNG

## Tính năng mới đã thêm

### 1. Form Hợp Đồng Chuẩn (GUI_HopDongForm.java)
Tạo mẫu hợp đồng cho thuê phòng trọ chuẩn với đầy đủ các điều khoản theo luật pháp Việt Nam.

### 2. Xem và In Hợp Đồng
- Chọn hợp đồng trong bảng danh sách
- Nhấn nút "👁 Xem hợp đồng" để mở form hợp đồng chuẩn
- Form hiển thị đầy đủ thông tin:
  + Thông tin các bên (Khách thuê và Chủ nhà)
  + Chi tiết hợp đồng (Phòng, thời hạn, giá thuê, tiền cọc)
  + Điều khoản thanh toán
  + Quyền và nghĩa vụ của khách thuê
  + Quyền và nghĩa vụ của chủ phòng
  + Điều khoản chung
  + Chỗ ký tên các bên

### 3. In và Xuất Hợp Đồng
- Nút "🖨 In hợp đồng": In trực tiếp ra máy in hoặc lưu thành PDF
- Nút "💾 Xuất PDF": Tính năng sẽ được bổ sung trong phiên bản sau

## Các file đã thêm mới

1. **GUI_HopDongForm.java** - Form hiển thị hợp đồng chuẩn
2. **ContractPrintable.java** - Class hỗ trợ in hợp đồng

## Các file đã chỉnh sửa

1. **GUI_hopdong.java** - Thêm nút "Xem hợp đồng" và phương thức xemHopDong()
2. **BLL_HopDongBLL.java** - Thêm phương thức getHopDongById()
3. **BLL_phong.java** - Thêm phương thức getPhongById()
4. **BLL_KhachHang.java** - Thêm phương thức getKhachHangById()
5. **DAO_khachhang.java** - Thêm phương thức getById()

## Cách sử dụng

1. Mở màn hình "Quản lý Hợp Đồng"
2. Chọn một hợp đồng trong bảng danh sách
3. Nhấn nút "👁 Xem hợp đồng"
4. Cửa sổ hợp đồng chuẩn sẽ hiển thị
5. Có thể in hoặc xuất PDF từ cửa sổ này

## Nội dung hợp đồng bao gồm

### I. Các bên tham gia hợp đồng
- Thông tin khách thuê (Họ tên, CMND/CCCD, SĐT)
- Thông tin chủ cho thuê

### II. Chi tiết hợp đồng  
- Tên phòng và địa chỉ
- Diện tích phòng
- Ngày bắt đầu và kết thúc
- Thời hạn hợp đồng
- Giá thuê tháng
- Tiền cọc

### III. Điều khoản thanh toán
- Thời hạn thanh toán (ngày 1 mỗi tháng)
- Hình thức thanh toán
- Chi phí dịch vụ riêng
- Quy định hoàn trả tiền cọc

### IV. Quyền và nghĩa vụ của khách thuê
- Thanh toán đúng hạn
- Giữ gìn vệ sinh và tài sản
- Tuân thủ nội quy
- Không sửa chữa tự ý
- v.v.

### V. Quyền và nghĩa vụ của chủ phòng
- Cung cấp phòng sạch sẽ, an toàn
- Bảo trì thiết bị
- Tôn trọng quyền riêng tư
- Hoàn trả tiền cọc

### VI. Điều khoản chung
- Thông báo trước khi chấm dứt hợp đồng
- Xử lý vi phạm
- Giải quyết tranh chấp

## Ghi chú kỹ thuật

- Hợp đồng sử dụng encoding UTF-8 để hỗ trợ tiếng Việt
- Giao diện responsive, có thể cuộn
- Hỗ trợ in trực tiếp qua PrinterDialog của Java
- Có thể lưu thành PDF bằng tính năng "Print to PDF" của hệ điều hành

## Phát triển tiếp theo

- [ ] Xuất PDF trực tiếp (sử dụng thư viện iText hoặc Apache PDFBox)
- [ ] Tùy chỉnh nội dung hợp đồng
- [ ] Lưu lịch sử in hợp đồng
- [ ] Gửi hợp đồng qua email
- [ ] Chữ ký điện tử

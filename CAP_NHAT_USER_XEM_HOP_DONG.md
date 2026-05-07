# CẬP NHẬT: USER XEM HỢP ĐỒNG CHI TIẾT

## Thay đổi

Đã thêm chức năng cho phép **người dùng/khách thuê** xem hợp đồng chi tiết của họ với giao diện chuyên nghiệp.

## File đã chỉnh sửa

**GUI_user.java**
- Thêm import: `BLL_KhachHang`, `BLL_phong`, `DTO_KhachHang`
- Cập nhật phương thức `showContract()` để hiển thị nút "Xem hợp đồng chi tiết"
- Thêm phương thức mới `viewDetailedContract()` để mở form hợp đồng chuẩn

## Tính năng mới

### Giao diện người dùng
- Màn hình "Hợp đồng" giờ hiển thị:
  1. Thông tin tóm tắt hợp đồng (như cũ)
  2. Nút **"📄 Xem hợp đồng chi tiết"** với icon và styling chuyên nghiệp

### Khi nhấn nút "Xem hợp đồng chi tiết"
- Kiểm tra người dùng có hợp đồng hay không
- Lấy thông tin đầy đủ: hợp đồng, khách hàng, phòng
- Mở cửa sổ `GUI_HopDongForm` với:
  - Thông tin các bên đầy đủ
  - Chi tiết hợp đồng
  - Các điều khoản chuẩn
  - Có thể in hoặc xuất PDF

## Luồng hoạt động

```
User đăng nhập
    ↓
Chọn menu "Hợp đồng"
    ↓
Xem thông tin tóm tắt + Nút "Xem hợp đồng chi tiết"
    ↓
Nhấn nút
    ↓
Kiểm tra maKH và tìm hợp đồng của user
    ↓
Lấy thông tin khách hàng và phòng
    ↓
Mở GUI_HopDongForm (Form hợp đồng chuẩn)
    ↓
User có thể xem, in, hoặc xuất PDF
```

## Bảo mật

- User chỉ xem được hợp đồng của chính họ (lọc theo maKH)
- Không thể xem hợp đồng của người khác
- Hiển thị thông báo rõ ràng nếu chưa có hợp đồng

## Demo

### Trước khi cập nhật:
- Chỉ hiển thị text thông tin hợp đồng trong JTextArea

### Sau khi cập nhật:
- Hiển thị thông tin text + nút "Xem hợp đồng chi tiết"
- Nhấn nút → Mở form hợp đồng chuẩn với đầy đủ điều khoản
- Có thể in hoặc xuất PDF từ form

## Lưu ý kỹ thuật

- Sử dụng cùng `GUI_HopDongForm` với phía admin → Tái sử dụng code
- Styling button nhất quán với theme hệ thống (UITheme)
- Xử lý exception đầy đủ với thông báo rõ ràng cho user
- Layout responsive, dễ sử dụng

## Test

Để test chức năng:
1. Đăng nhập với tài khoản user (người thuê phòng)
2. Vào menu "Hợp đồng"
3. Kiểm tra hiển thị thông tin và nút
4. Nhấn nút "Xem hợp đồng chi tiết"
5. Kiểm tra form hợp đồng mở ra với đầy đủ thông tin
6. Thử in hợp đồng

## Kết quả

✅ User có thể xem hợp đồng của họ với giao diện chuyên nghiệp
✅ User có thể in hợp đồng để lưu trữ
✅ Thông tin đầy đủ, rõ ràng, theo chuẩn luật pháp VN
✅ Bảo mật: Chỉ xem được hợp đồng của chính mình

package BLL;

import DAO.DAO_ThuTien;
import DTO.DTO_BienLai;

public class BLL_ThuTien {

    // ================== THU TIỀN ==================
    public boolean thuTien(int maHoaDon, String nguoiThu) {
        if (maHoaDon <= 0) return false;
        if (nguoiThu == null || nguoiThu.trim().isEmpty()) return false;

        return DAO_ThuTien.thuTienHoaDon(maHoaDon, nguoiThu);
    }

    // ================== LẤY BIÊN LAI ==================
    public DTO_BienLai getBienLai(int maHoaDon) {
        if (maHoaDon <= 0) return null;
        return DAO_ThuTien.layBienLai(maHoaDon);
    }

    // ================== IN BIÊN LAI ==================
    public boolean inBienLai(int maHoaDon) {
        DTO_BienLai bl = getBienLai(maHoaDon);
        if (bl == null) return false;

        // Ở đây bạn có thể:
        // 1. In ra máy in thật
        // 2. Xuất PDF
        // 3. Hiển thị JFrame xem trước

        // Tạm thời: in ra console (debug)
        System.out.println("===== BIÊN LAI =====");
        System.out.println("Mã HĐ: " + bl.getMaHoaDon());
        System.out.println("Khách hàng: " + bl.getTenKhachHang());
        System.out.println("Phòng: " + bl.getTenPhong());
        System.out.println("Tổng tiền: " + bl.getTongTien());
        System.out.println("Người thu: " + bl.getNguoiThu());
        System.out.println("Ngày thu: " + bl.getNgayThu());

        return true;
    }
}

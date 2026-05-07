package BLL;

import DAO.DAO_HoaDon;
import DTO.DTO_HoaDon;
import java.util.ArrayList;

public class BLL_HoaDon {

    private final DAO_HoaDon dao = new DAO_HoaDon();

    // ================= GET ALL =================
    public ArrayList<DTO_HoaDon> getAll() {
        return dao.getAll();
    }

    // ================= CHECK TRÙNG =================
    public boolean existsHoaDon(int maHopDong, int thang, int nam) {
        return dao.existsHoaDon(maHopDong, thang, nam);
    }

    // ================= LẬP HÓA ĐƠN =================
    public boolean lapHoaDon(DTO_HoaDon hd) {

        // Validate cơ bản
        if (hd.getMaHopDong() <= 0) return false;
        if (hd.getThang() < 1 || hd.getThang() > 12) return false;
        if (hd.getNam() < 2020) return false;

        // ❌ Chặn trùng (CHUẨN)
        if (existsHoaDon(hd.getMaHopDong(), hd.getThang(), hd.getNam())) {
            return false;
        }

        return dao.insert(hd);
    }

    // ================= THU TIỀN =================
    public boolean thuTien(int maHoaDon) {
        if (maHoaDon <= 0) return false;
        return dao.capNhatTrangThai(maHoaDon, "Đã thanh toán");
    }
}

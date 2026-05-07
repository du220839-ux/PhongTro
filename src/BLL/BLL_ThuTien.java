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
        return getBienLai(maHoaDon) != null;
    }
}

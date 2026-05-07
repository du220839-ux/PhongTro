package BLL;

import DAO.DAO_ChiSoDienNuoc;
import DTO.DTO_ChiSoDienNuoc;
import java.util.ArrayList;

public class BLL_ChiSoDienNuoc {

    private final DAO_ChiSoDienNuoc dao = new DAO_ChiSoDienNuoc();

    // ================= GET ALL =================
    public ArrayList<DTO_ChiSoDienNuoc> getAll() {
        return dao.getAll();
    }

    // ================= GET BY HOP DONG =================
    public ArrayList<DTO_ChiSoDienNuoc> getByHopDong(int maHopDong) {
        return dao.getByHopDong(maHopDong);
    }

    // ================= GET BY MONTH =================
    public DTO_ChiSoDienNuoc getByMonth(int maHopDong, int thang, int nam) {
        return dao.getByMonth(maHopDong, thang, nam);
    }

    // ================= LẬP CHỈ SỐ =================
    public boolean lapChiSo(DTO_ChiSoDienNuoc cs) {

        // Validate cơ bản
        if (cs.getMaHopDong() <= 0) return false;
        if (cs.getThang() < 1 || cs.getThang() > 12) return false;
        if (cs.getNam() < 2020) return false;

        // Kiểm tra số chỉ hợp lệ (không âm)
        if (cs.getChiSoHienTaiDien() < 0 || cs.getChiSoHienTaiNuoc() < 0) return false;
        if (cs.getChiSoTruocDoDien() < 0 || cs.getChiSoTruocDoNuoc() < 0) return false;

        // Kiểm tra số mới lớn hơn số cũ
        if (cs.getChiSoHienTaiDien() < cs.getChiSoTruocDoDien()) return false;
        if (cs.getChiSoHienTaiNuoc() < cs.getChiSoTruocDoNuoc()) return false;

        // Chặn trùng
        if (dao.exists(cs.getMaHopDong(), cs.getThang(), cs.getNam())) {
            return false;
        }

        return dao.insert(cs);
    }

    // ================= CẬP NHẬT =================
    public boolean updateChiSo(DTO_ChiSoDienNuoc cs) {
        if (cs.getMaChiSo() <= 0) return false;

        // Validate số chỉ
        if (cs.getChiSoHienTaiDien() < cs.getChiSoTruocDoDien()) return false;
        if (cs.getChiSoHienTaiNuoc() < cs.getChiSoTruocDoNuoc()) return false;

        return dao.update(cs);
    }
    
    // ================= CẬP NHẬT CHỈ SỐ HIỆN TẠI (giữ số cũ) =================
    public boolean updateChiSoHienTai(int maChiSo, double chiSoHienTaiDien, double chiSoHienTaiNuoc) {
        if (maChiSo <= 0) return false;
        if (chiSoHienTaiDien < 0 || chiSoHienTaiNuoc < 0) return false;
        
        return dao.updateChiSoHienTai(maChiSo, chiSoHienTaiDien, chiSoHienTaiNuoc);
    }

    // ================= XÓA =================
    public boolean deleteChiSo(int maChiSo) {
        if (maChiSo <= 0) return false;
        return dao.delete(maChiSo);
    }

    // ================= CHECK EXIST =================
    public boolean existsChiSo(int maHopDong, int thang, int nam) {
        return dao.exists(maHopDong, thang, nam);
    }

    // ================= ĐỒI: Lấy số cũ từ tháng trước =================
    /**
     * Lấy số chỉ tháng trước để làm số cũ cho tháng này
     */
    public DTO_ChiSoDienNuoc getPreviousMonth(int maHopDong, int thang, int nam) {
        int prevThang = thang - 1;
        int prevNam = nam;
        
        if (prevThang < 1) {
            prevThang = 12;
            prevNam = nam - 1;
        }

        return dao.getByMonth(maHopDong, prevThang, prevNam);
    }
}

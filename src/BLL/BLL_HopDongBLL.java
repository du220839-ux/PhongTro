package BLL;

import DAO.DAO_HopDongDAO;
import DTO.DTO_HopDong;
import java.util.ArrayList;

public class BLL_HopDongBLL {

    private DAO_HopDongDAO daoHopDong;

    public BLL_HopDongBLL() {
        daoHopDong = new DAO_HopDongDAO();
    }

    // =========================
    // LẤY DANH SÁCH HỢP ĐỒNG
    // =========================
    public ArrayList<DTO_HopDong> getAllHopDong() {
        return daoHopDong.getAllHopDong();
    }

    // =========================
    // THÊM HỢP ĐỒNG
    // =========================
    public boolean themHopDong(DTO_HopDong hd) {
        if (!kiemTraHopDong(hd)) {
            return false;
        }
        return daoHopDong.insertHopDong(hd);
    }

    // =========================
    // CẬP NHẬT HỢP ĐỒNG
    // =========================
    public boolean suaHopDong(DTO_HopDong hd) {
        if (hd.getMaHopDong() <= 0) {
            return false;
        }
        if (!kiemTraHopDong(hd)) {
            return false;
        }
        return daoHopDong.updateHopDong(hd);
    }

    // =========================
    // XÓA HỢP ĐỒNG
    // =========================
    public boolean xoaHopDong(int maHopDong) {
        if (maHopDong <= 0) {
            return false;
        }
        return daoHopDong.deleteHopDong(maHopDong);
    }

    // =========================
    // TÌM THEO MÃ
    // =========================
    public DTO_HopDong timHopDongTheoMa(int maHopDong) {
        if (maHopDong <= 0) {
            return null;
        }
        return daoHopDong.getHopDongById(maHopDong);
    }

    // =========================
    // KIỂM TRA DỮ LIỆU
    // =========================
    private boolean kiemTraHopDong(DTO_HopDong hd) {

        if (hd.getMaKH() <= 0) return false;
        if (hd.getMaPhong() <= 0) return false;
        if (hd.getMaNV() <= 0) return false;
        if (hd.getNgayBatDau() == null) return false;
        if (hd.getGiaThue() <= 0) return false;

        // ngày kết thúc có thể null
        // tiền cọc có thể = 0
// set mặc định trạng thái nếu null
        if (hd.getTrangThai() == null || hd.getTrangThai().isEmpty()) {
            hd.setTrangThai("Đang hiệu lực");
        }
        return true;
    }
    public ArrayList<DTO_HopDong> getHopDongHieuLuc() {
        return daoHopDong.getHopDongHieuLuc();
    }

    // =========================
    // LẤY THEO ID
    // =========================
    public DTO_HopDong getHopDongById(int maHopDong) {
        return timHopDongTheoMa(maHopDong);
    }
}



package BLL;

import DAO.DAO_phong;
import DTO.DTO_phong;
import GUI.thongbao;
import java.util.ArrayList;

public class BLL_phong {

    public ArrayList<DTO_phong> getAll() {
        return DAO_phong.getAll();
    }

    public ArrayList<DTO_phong> getPhongCuaUser() {
        ArrayList<DTO_phong> list = new ArrayList<>();

        try {
            int maPhong = BLL_dangnhap.userLogin.getMaPhong();
            DTO_phong p = DAO_phong.getById(maPhong);
            if (p != null) list.add(p);
        } catch (Exception e) {
            thongbao.hienThongBao("Lỗi lấy phòng!", "Thông báo");
        }

        return list;
    }

    public ArrayList<DTO_phong> getPhongTrong() {
        return DAO_phong.getPhongTrong();
    }

    public boolean themPhong(DTO_phong p) {
        if (p.getTenPhong().trim().isEmpty()) {
            thongbao.hienThongBao("Tên phòng trống!", "Cảnh báo");
            return false;
        }
        if (p.getDientich() <= 0) {
            thongbao.hienThongBao("Diện tích sai!", "Cảnh báo");
            return false;
        }
        if (p.getGia() <= 0) {
            thongbao.hienThongBao("Giá sai!", "Cảnh báo");
            return false;
        }
        return DAO_phong.themPhong(p);
    }

    public boolean capNhatPhong(DTO_phong p) {
        if (p.getMaphong() <= 0) {
            thongbao.hienThongBao("Chưa chọn phòng!", "Cảnh báo");
            return false;
        }
        return DAO_phong.capNhatPhong(p);
    }

    public boolean xoaPhong(int maPhong) {
        if (maPhong <= 0) {
            thongbao.hienThongBao("Chưa chọn phòng!", "Cảnh báo");
            return false;
        }
        return DAO_phong.xoaPhong(maPhong);
    }

    public boolean capNhatTrangThai(int maPhong, String tt) {
        return DAO_phong.capNhatTrangThai(maPhong, tt);
    }

    public DTO_phong getPhongById(int maPhong) {
        return DAO_phong.getById(maPhong);
    }
}
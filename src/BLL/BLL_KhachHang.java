package BLL;

import DAO.DAO_khachhang;
import DTO.DTO_KhachHang;
import java.util.ArrayList;

public class BLL_KhachHang {

    // ================== GET ALL ==================
    public static ArrayList<DTO_KhachHang> getAllKhachHang() {
        return DAO_khachhang.getAll();
    }

    // ================== INSERT ==================
    public static boolean insert(DTO_KhachHang kh) {
        if (!validate(kh)) return false;
        return DAO_khachhang.insert(kh);
    }

    // ================== UPDATE ==================
    public static boolean update(DTO_KhachHang kh) {
        if (!validate(kh)) return false;
        return DAO_khachhang.update(kh);
    }

    // ================== DELETE ==================
    public static boolean delete(int maKH) {
        return DAO_khachhang.delete(maKH);
    }

    // ================== SEARCH ==================
    public static ArrayList<DTO_KhachHang> search(String keyword) {
        return DAO_khachhang.search(keyword);
    }

    // ================== VALIDATE ==================
    private static boolean validate(DTO_KhachHang kh) {
        if (kh.getHoTen() == null || kh.getHoTen().trim().isEmpty()) return false;
        if (kh.getSoCCCD() == null || kh.getSoCCCD().trim().isEmpty()) return false;
        if (kh.getDienThoai() == null || kh.getDienThoai().trim().isEmpty()) return false;
        return true;
    }

    // ================== GET BY ID ==================
    public static DTO_KhachHang getKhachHangById(int maKH) {
        return DAO_khachhang.getById(maKH);
    }
}

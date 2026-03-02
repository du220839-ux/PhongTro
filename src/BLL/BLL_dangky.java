package BLL;

import DTO.DTO_user;
import GUI.thongbao;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BLL_dangky {

    public static String setEmail = "\\w+@\\w+(\\.\\w+){1,2}";

    public static boolean KTra_DK(DTO_user user, String nhapLaiMK) {

        // ===== Kiểm tra trống =====
        if (user.getHovaten().trim().isEmpty()
                || user.getTendangnhap().trim().isEmpty()
                || user.getEmail().trim().isEmpty()
                || user.getMk().trim().isEmpty()
                || nhapLaiMK.trim().isEmpty()) {

            thongbao.thongbao("Không để trống dữ liệu", "Thông báo");
            return false;
        }

        // ===== Check MK =====
        if (!user.getMk().equals(nhapLaiMK)) {
            thongbao.thongbao("Nhập lại mật khẩu sai", "Thông báo");
            return false;
        }

        // ===== Check Email =====
        if (!user.getEmail().matches(setEmail)) {
            thongbao.thongbao("Email không đúng định dạng", "Thông báo");
            return false;
        }

        if (user.getTendangnhap().length() < 6) {
            thongbao.thongbao("Tên đăng nhập >= 6 ký tự", "Thông báo");
            return false;
        }

        if (user.getMk().length() < 6) {
            thongbao.thongbao("Mật khẩu >= 6 ký tự", "Thông báo");
            return false;
        }

        // ===== Check trùng =====
        ResultSet rs = DAO.DAO_dangnhap.kiemTraTrung();
        try {
            while (rs.next()) {

                if (user.getTendangnhap().equalsIgnoreCase(rs.getString("tenuser"))) {
                    thongbao.thongbao("Tên đăng nhập đã tồn tại", "Thông báo");
                    return false;
                }

                if (user.getEmail().equalsIgnoreCase(rs.getString("email"))) {
                    thongbao.thongbao("Email đã tồn tại", "Thông báo");
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            thongbao.thongbao("Lỗi kiểm tra dữ liệu", "Thông báo");
            return false;
        }

        // ===== Set mặc định cho user nhà trọ =====
        user.setRole("user");   // phân quyền
        // user.setMaPhong(...)  // set khi chọn phòng

        int kq = DAO.DAO_dangky.dangKy(user);

        return kq > 0;
    }
    public static boolean KT_suaTK(DTO_user userMoi) {

    // ===== 1. Kiểm tra rỗng =====
    if (userMoi.getHovaten().trim().isEmpty()
            || userMoi.getEmail().trim().isEmpty()) {

        thongbao.thongbao("Không để trống dữ liệu", "Thông báo");
        return false;
    }

    // ===== 2. Check Email =====
    if (!userMoi.getEmail().matches(setEmail)) {
        thongbao.thongbao("Email không đúng định dạng", "Thông báo");
        return false;
    }

    try {
        ResultSet rs = DAO.DAO_dangnhap.kiemTraTrung();

        while (rs.next()) {

            String userDB = rs.getString("tenuser");
            String emailDB = rs.getString("email");

            // Bỏ qua chính user đang sửa
            if (!userDB.equalsIgnoreCase(userMoi.getTendangnhap())) {

                if (emailDB.equalsIgnoreCase(userMoi.getEmail())) {
                    thongbao.thongbao("Email đã tồn tại", "Thông báo");
                    return false;
                }
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        thongbao.thongbao("Lỗi kiểm tra dữ liệu", "Thông báo");
        return false;
    }

    // ===== 3. Update DB =====
    int kq = DAO.DAO_dangky.suaTK(userMoi);

    if (kq > 0) {
        thongbao.thongbao("Sửa tài khoản thành công", "Thông báo");
        return true;
    } else {
        thongbao.thongbao("Sửa tài khoản thất bại", "Thông báo");
        return false;
    }
}
}

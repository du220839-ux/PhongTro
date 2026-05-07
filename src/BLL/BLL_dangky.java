package BLL;

import DTO.DTO_user;
import GUI.thongbao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BLL_dangky {

    private static final Logger LOGGER = Logger.getLogger(BLL_dangky.class.getName());

    public static String setEmail = "\\w+@\\w+(\\.\\w+){1,2}";

    public static boolean KTra_DK(DTO_user user, String nhapLaiMK) {

        // ===== Kiểm tra trống =====
        if (user.getHovaten().trim().isEmpty()
                || user.getTendangnhap().trim().isEmpty()
                || user.getEmail().trim().isEmpty()
                || user.getMk().trim().isEmpty()
                || nhapLaiMK.trim().isEmpty()) {

            thongbao.hienThongBao("Không để trống dữ liệu", "Thông báo");
            return false;
        }

        // ===== Check MK =====
        if (!user.getMk().equals(nhapLaiMK)) {
            thongbao.hienThongBao("Nhập lại mật khẩu sai", "Thông báo");
            return false;
        }

        // ===== Check Email =====
        if (!user.getEmail().matches(setEmail)) {
            thongbao.hienThongBao("Email không đúng định dạng", "Thông báo");
            return false;
        }

        // ===== Check độ dài =====
        if (user.getTendangnhap().length() < 6) {
            thongbao.hienThongBao("Tên đăng nhập >= 6 ký tự", "Thông báo");
            return false;
        }
        
        if (user.getTendangnhap().length() > 50) {
            thongbao.hienThongBao("Tên đăng nhập <= 50 ký tự", "Thông báo");
            return false;
        }

        if (user.getMk().length() < 6) {
            thongbao.hienThongBao("Mật khẩu >= 6 ký tự", "Thông báo");
            return false;
        }
        
        if (user.getHovaten().length() > 100) {
            thongbao.hienThongBao("Họ tên <= 100 ký tự", "Thông báo");
            return false;
        }
        
        if (user.getEmail().length() > 100) {
            thongbao.hienThongBao("Email <= 100 ký tự", "Thông báo");
            return false;
        }

        // ===== Check trùng =====
        try (ResultSet rs = DAO.DAO_dangnhap.kiemTraTrung()) {
            if (rs == null) {
                thongbao.hienThongBao("Lỗi kết nối CSDL", "Thông báo");
                return false;
            }

            while (rs.next()) {

                if (user.getTendangnhap().equalsIgnoreCase(rs.getString("tenuser"))) {
                    thongbao.hienThongBao("Tên đăng nhập đã tồn tại", "Thông báo");
                    return false;
                }

                if (user.getEmail().equalsIgnoreCase(rs.getString("email"))) {
                    thongbao.hienThongBao("Email đã tồn tại", "Thông báo");
                    return false;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Lỗi kiểm tra dữ liệu đăng ký: " + e.getMessage(), e);
            thongbao.hienThongBao("Lỗi kiểm tra dữ liệu: " + e.getMessage(), "Thông báo");
            return false;
        }

        // ===== Set mặc định cho ADMIN nhà trọ =====
        user.setRole("admin");    // Đăng ký mới = Admin (chủ nhà trọ)
        user.setMaPhong(0);       // Admin không thuộc phòng nào
        user.setMaKH(0);          // Admin không phải khách hàng

        int kq = DAO.DAO_dangky.dangKy(user);

        return kq > 0;
    }
    public static boolean KT_suaTK(DTO_user userMoi) {

    // ===== 1. Kiểm tra rỗng =====
    if (userMoi.getHovaten().trim().isEmpty()
            || userMoi.getEmail().trim().isEmpty()) {

        thongbao.hienThongBao("Không để trống dữ liệu", "Thông báo");
        return false;
    }

    // ===== 2. Check Email =====
    if (!userMoi.getEmail().matches(setEmail)) {
        thongbao.hienThongBao("Email không đúng định dạng", "Thông báo");
        return false;
    }

    try (ResultSet rs = DAO.DAO_dangnhap.kiemTraTrung()) {
        if (rs == null) {
            thongbao.hienThongBao("Lỗi kết nối CSDL", "Thông báo");
            return false;
        }

        while (rs.next()) {

            String userDB = rs.getString("tenuser");
            String emailDB = rs.getString("email");

            // Bỏ qua chính user đang sửa
            if (!userDB.equalsIgnoreCase(userMoi.getTendangnhap())) {

                if (emailDB.equalsIgnoreCase(userMoi.getEmail())) {
                    thongbao.hienThongBao("Email đã tồn tại", "Thông báo");
                    return false;
                }
            }
        }

    } catch (SQLException e) {
        LOGGER.log(Level.WARNING, "Lỗi kiểm tra dữ liệu sửa tài khoản");
        thongbao.hienThongBao("Lỗi kiểm tra dữ liệu", "Thông báo");
        return false;
    }

    // ===== 3. Update DB =====
    String roleMoi = userMoi.getRole();
    if (!"quanly".equalsIgnoreCase(roleMoi) && !"user".equalsIgnoreCase(roleMoi)) {
        userMoi.setRole("user");
    }

    int kq = DAO.DAO_dangky.suaTK(userMoi);

    if (kq > 0) {
        thongbao.hienThongBao("Sửa tài khoản thành công", "Thông báo");
        return true;
    } else {
        thongbao.hienThongBao("Sửa tài khoản thất bại", "Thông báo");
        return false;
    }
}
}

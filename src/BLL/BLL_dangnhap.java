package BLL;

import DTO.DTO_user;
import GUI.thongbao;
import util.PasswordUtil;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BLL_dangnhap {

    private static final Logger LOGGER = Logger.getLogger(BLL_dangnhap.class.getName());
    public static DTO_user userLogin = new DTO_user();

    public static boolean Ktra_DN(DTO_user DN) {

        // =============================
        // 1. Kiểm tra rỗng
        // =============================
        if (DN.getTendangnhap().trim().isEmpty()
                || DN.getMk().trim().isEmpty()) {

            thongbao.hienThongBao("Vui lòng nhập đủ thông tin", "Thông báo");
            return false;
        }

        try (ResultSet rs = DAO.DAO_dangnhap.dangNhap(DN.getTendangnhap())) {

            // =============================
            // 2. Kiểm tra null
            // =============================
            if (rs == null) {
                thongbao.hienThongBao("Lỗi kết nối CSDL", "Thông báo");
                return false;
            }

            // =============================
            // 3. Không tìm thấy user
            // =============================
            if (!rs.next()) {
                thongbao.hienThongBao("Tên đăng nhập không tồn tại", "Thông báo");
                return false;
            }

            // =============================
            // 4. Sai mật khẩu
            // =============================
            String mkDB = rs.getString("password").trim();
            String mkNhap = DN.getMk().trim();
            boolean batBuocDoiMK = PasswordUtil.verifyPassword("123456", mkDB);

            if (!PasswordUtil.verifyPassword(mkNhap, mkDB)) {

                thongbao.hienThongBao("Sai mật khẩu", "Thông báo");
                return false;
            }

            if (!PasswordUtil.isHashedFormat(mkDB)) {
                DAO.DAO_dangnhap.DoiMK(DN.getTendangnhap(), PasswordUtil.hashPassword(mkNhap));
            }

            // =============================
            // 5. LOGIN OK
            // =============================
            userLogin.setMauser(rs.getInt("mauser"));
            userLogin.setTendangnhap(rs.getString("tenuser"));
            userLogin.setMk(mkNhap);
            userLogin.setHovaten(rs.getString("hovaten"));
            userLogin.setRole(rs.getString("role"));
            userLogin.setMaKH(rs.getInt("maKH"));
            userLogin.setBatBuocDoiMatKhau(batBuocDoiMK);

            return true;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Lỗi xử lý đăng nhập");
            thongbao.hienThongBao("Lỗi đăng nhập", "Thông báo");
            return false;
        }
    }
    public static boolean DoiMK(String mkCu, String mkMoi, String nhapLai) {

    // =============================
    // 1. Kiểm tra rỗng
    // =============================
    if (mkCu.trim().isEmpty()
            || mkMoi.trim().isEmpty()
            || nhapLai.trim().isEmpty()) {

        thongbao.hienThongBao("Không được để trống", "Thông báo");
        return false;
    }

    // =============================
    // 2. Kiểm tra mk mới
    // =============================
    if (!mkMoi.equals(nhapLai)) {
        thongbao.hienThongBao("Nhập lại mật khẩu không đúng", "Thông báo");
        return false;
    }

    if (mkMoi.length() < 6) {
        thongbao.hienThongBao("Mật khẩu mới phải >= 6 ký tự", "Thông báo");
        return false;
    }

    try (ResultSet rs = DAO.DAO_dangnhap.dangNhap(userLogin.getTendangnhap())) {

        // =============================
        // 3. Lấy mật khẩu hiện tại từ DB
        // =============================
        if (!rs.next()) {
            thongbao.hienThongBao("User không tồn tại", "Thông báo");
            return false;
        }

        String mkDB = rs.getString("password").trim();

        // =============================
        // 4. So sánh mk cũ
        // =============================
        if (!PasswordUtil.verifyPassword(mkCu.trim(), mkDB)) {
            thongbao.hienThongBao("Mật khẩu cũ sai", "Thông báo");
            return false;
        }

        // =============================
        // 5. Update mật khẩu
        // =============================
        boolean kq = DAO.DAO_dangnhap.DoiMK(
                userLogin.getTendangnhap(),
                PasswordUtil.hashPassword(mkMoi.trim())
        );

        if (kq) {
            userLogin.setMk(mkMoi.trim());
            thongbao.hienThongBao("Đổi mật khẩu thành công", "Thông báo");
            return true;
        } else {
            thongbao.hienThongBao("Đổi mật khẩu thất bại", "Thông báo");
            return false;
        }

    } catch (Exception e) {
        LOGGER.log(Level.WARNING, "Lỗi xử lý đổi mật khẩu");
        thongbao.hienThongBao("Lỗi đổi mật khẩu", "Thông báo");
        return false;
    }
}
}
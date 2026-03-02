package BLL;

import DTO.DTO_user;
import GUI.thongbao;
import java.sql.ResultSet;

public class BLL_dangnhap {

    public static DTO_user userLogin = new DTO_user();

    public static boolean Ktra_DN(DTO_user DN) {

        // =============================
        // 1. Kiểm tra rỗng
        // =============================
        if (DN.getTendangnhap().trim().isEmpty()
                || DN.getMk().trim().isEmpty()) {

            thongbao.thongbao("Vui lòng nhập đủ thông tin", "Thông báo");
            return false;
        }

        try {
            ResultSet rs = DAO.DAO_dangnhap.dangNhap(DN.getTendangnhap());

            // =============================
            // 2. Kiểm tra null
            // =============================
            if (rs == null) {
                thongbao.thongbao("Lỗi kết nối CSDL", "Thông báo");
                return false;
            }

            // =============================
            // 3. Không tìm thấy user
            // =============================
            if (!rs.next()) {
                thongbao.thongbao("Tên đăng nhập không tồn tại", "Thông báo");
                return false;
            }

            // =============================
            // 4. Sai mật khẩu
            // =============================
            if (!rs.getString("password").trim()
                    .equals(DN.getMk().trim())) {

                thongbao.thongbao("Sai mật khẩu", "Thông báo");
                return false;
            }

            // =============================
            // 5. LOGIN OK
            // =============================
            userLogin.setMauser(rs.getInt("mauser"));
            userLogin.setTendangnhap(rs.getString("tenuser"));
            userLogin.setHovaten(rs.getString("hovaten"));
            userLogin.setRole(rs.getString("role"));
            userLogin.setMaKH(rs.getInt("maKH"));

            rs.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            thongbao.thongbao("Lỗi đăng nhập", "Thông báo");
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

        thongbao.thongbao("Không được để trống", "Thông báo");
        return false;
    }

    // =============================
    // 2. Kiểm tra mk mới
    // =============================
    if (!mkMoi.equals(nhapLai)) {
        thongbao.thongbao("Nhập lại mật khẩu không đúng", "Thông báo");
        return false;
    }

    if (mkMoi.length() < 6) {
        thongbao.thongbao("Mật khẩu mới phải >= 6 ký tự", "Thông báo");
        return false;
    }

    try {

        // =============================
        // 3. Lấy mật khẩu hiện tại từ DB
        // =============================
        ResultSet rs = DAO.DAO_dangnhap.dangNhap(userLogin.getTendangnhap());

        if (!rs.next()) {
            thongbao.thongbao("User không tồn tại", "Thông báo");
            return false;
        }

        String mkDB = rs.getString("password").trim();

        // =============================
        // 4. So sánh mk cũ
        // =============================
        if (!mkDB.equals(mkCu.trim())) {
            thongbao.thongbao("Mật khẩu cũ sai", "Thông báo");
            return false;
        }

        rs.close();

        // =============================
        // 5. Update mật khẩu
        // =============================
        boolean kq = DAO.DAO_dangnhap.DoiMK(
                userLogin.getTendangnhap(),
                mkMoi.trim()
        );

        if (kq) {
            thongbao.thongbao("Đổi mật khẩu thành công", "Thông báo");
            return true;
        } else {
            thongbao.thongbao("Đổi mật khẩu thất bại", "Thông báo");
            return false;
        }

    } catch (Exception e) {
        e.printStackTrace();
        thongbao.thongbao("Lỗi đổi mật khẩu", "Thông báo");
        return false;
    }
}
}
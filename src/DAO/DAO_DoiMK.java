package DAO;

import GUI.thongbao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_DoiMK {

    private static final Logger LOGGER = Logger.getLogger(DAO_DoiMK.class.getName());

    public static void doiMatKhau(String tenUser, String passMoi) {
        String sql = "UPDATE [dbo].[user] SET [password] = ? WHERE tenuser = ?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, passMoi);
            ps.setString(2, tenUser);

            int kq = ps.executeUpdate();

            if (kq > 0) {
                thongbao.hienThongBao("Đổi mật khẩu thành công", "Thông báo");
            } else {
                thongbao.hienThongBao("Đổi mật khẩu thất bại", "Thông báo");
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể đổi mật khẩu");
            thongbao.hienThongBao("Đổi mật khẩu thất bại", "Thông báo");
        }
    }
}

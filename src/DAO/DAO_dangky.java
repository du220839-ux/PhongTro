package DAO;

import DTO.DTO_user;
import GUI.thongbao;
import java.sql.*;

public class DAO_dangky {

    public static int dangKy(DTO_user user) {

        Connection conn = null;
        PreparedStatement psCheck = null;
        PreparedStatement psInsert = null;
        ResultSet rs = null;

        try {
            conn = connection.getConnection();

            // ===== 1. Kiểm tra trùng username =====
            String checkSQL = "SELECT tenuser FROM [dbo].[user] WHERE tenuser = ?";
            psCheck = conn.prepareStatement(checkSQL);
            psCheck.setString(1, user.getTendangnhap());

            rs = psCheck.executeQuery();

            if (rs.next()) {
                thongbao.thongbao("Tên đăng nhập đã tồn tại!", "Thông báo");
                return 0;
            }

            // ===== 2. Insert USER =====
            String insertSQL =
                    "INSERT INTO [dbo].[user] " +
                    "(tenuser, password, hovaten, email, role, maPhong, ngaylap) " +
                    "VALUES (?, ?, ?, ?, ?, ?, GETDATE())";

            psInsert = conn.prepareStatement(insertSQL);

            psInsert.setString(1, user.getTendangnhap());
            psInsert.setString(2, user.getMk());
            psInsert.setString(3, user.getHovaten());
            psInsert.setString(4, user.getEmail());
            psInsert.setString(5, "user");   // ⭐ MẶC ĐỊNH USER
            psInsert.setInt(6, user.getMaPhong());

            int kq = psInsert.executeUpdate();

            if (kq > 0)
                thongbao.thongbao("Đăng ký thành công!", "Thông báo");
            else
                thongbao.thongbao("Đăng ký thất bại!", "Thông báo");

            return kq;

        } catch (Exception e) {
            e.printStackTrace();
            thongbao.thongbao("Lỗi hệ thống!", "Thông báo");
            return 0;
        }
    }
    public static int suaTK(DTO_user u) {

    String sql = """
        UPDATE [dbo].[user]
        SET hovaten=?, email=?, role=?, maPhong=?
        WHERE tenuser=?
    """;

    try (Connection conn = connection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, u.getHovaten());
        ps.setString(2, u.getEmail());
        ps.setString(3, u.getRole());
        ps.setInt(4, u.getMaPhong());
        ps.setString(5, u.getTendangnhap());

        return ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}
}

package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DAO_dangnhap {

    // =========================
    // ĐĂNG NHẬP
    // =========================
    public static ResultSet dangNhap(String tenDangNhap) {

        try {
            Connection conn = connection.getConnection();

            String sql = """
            SELECT mauser, tenuser, password, hovaten, role, maPhong, maKH
            FROM [dbo].[user]
            WHERE tenuser = ?
        """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tenDangNhap);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // =========================
    // KIỂM TRA TRÙNG USER
    // =========================
    public static ResultSet kiemTraTrung() {

        try {
            Connection conn = connection.getConnection();
            String sql = "SELECT * FROM [dbo].[user]";
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public static boolean DoiMK(String user, String mkMoi) {

    String sql = """
        UPDATE [dbo].[user]
        SET password = ?
        WHERE tenuser = ?
    """;

    try (Connection conn = connection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, mkMoi);
        ps.setString(2, user);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}
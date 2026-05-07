package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class DAO_dangnhap {

    // =========================
    // ĐĂNG NHẬP
    // =========================
    public static ResultSet dangNhap(String tenDangNhap) {

        String sql = """
            SELECT mauser, tenuser, password, hovaten, role, maPhong, maKH
            FROM [dbo].[user]
            WHERE tenuser = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenDangNhap);

            try (ResultSet rs = ps.executeQuery()) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                return crs;
            }

        } catch (Exception e) {
            return null;
        }
    }

    // =========================
    // KIỂM TRA TRÙNG USER
    // =========================
    public static ResultSet kiemTraTrung() {

        try (Connection conn = connection.getConnection()) {
            String sql = "SELECT * FROM [dbo].[user]";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                return crs;
            }

        } catch (Exception e) {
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
        return false;
    }
}
}
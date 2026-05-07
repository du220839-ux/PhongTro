package DAO;

import GUI.thongbao;
import util.PasswordUtil;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class DAO_user {

    private static final Logger LOGGER = Logger.getLogger(DAO_user.class.getName());

    // ================= LẤY TẤT CẢ USER =================
    public static ResultSet layUser() {
        String sql = "SELECT * FROM [dbo].[user]";
        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
            crs.populate(rs);
            return crs;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể tải danh sách user");
            return null;
        }
    }

    // ================= LẤY USER THEO TÊN =================
    public static ResultSet layUser_theoTen(String tendangnhap) {
        String sql = "SELECT * FROM [dbo].[user] WHERE tenuser = ?";
        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tendangnhap);
            try (ResultSet rs = ps.executeQuery()) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                return crs;
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể tải user theo tên");
            return null;
        }
    }

    // ================= LẤY USER THEO PHÒNG =================
    public static ResultSet layUser_theoPhong(int maPhong) {
        String sql = "SELECT * FROM [dbo].[user] WHERE maPhong = ?";
        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                return crs;
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể tải user theo phòng");
            return null;
        }
    }

    // ================= THÊM USER =================
   public static void themUser(String tenuser,
                            String pass,
                            String hovaten,
                            String email,
                            String role,
                            int maKH) {

    String sql = """
        INSERT INTO [dbo].[user]
        (tenuser, password, hovaten, email, role, maKH)
        VALUES (?, ?, ?, ?, ?, ?)
    """;

    try (Connection conn = connection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, tenuser);
        ps.setString(2, PasswordUtil.hashPassword(pass));
        ps.setString(3, hovaten);
        ps.setString(4, email);
        ps.setString(5, role);
        ps.setInt(6, maKH);

        int kq = ps.executeUpdate();

        if (kq > 0)
            thongbao.hienThongBao("Thêm user thành công", "Thông báo");
        else
            thongbao.hienThongBao("Thêm user thất bại", "Thông báo");

    } catch (Exception e) {
        LOGGER.log(Level.WARNING, "Không thể thêm user");
    }
}
    // ================= UPDATE USER =================
    public static void updateUser(String tendangnhap,
                                  String hovaten,
                                  String pass,
                                  String email,
                                  String quyen,
                                  int maPhong) {

        String sql = """
            UPDATE [dbo].[user]
            SET [password] = ?,
                [role] = ?,
                [hovaten] = ?,
                [email] = ?,
                [maPhong] = ?
            WHERE [tenuser] = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String roleToSave = quyen;
            if (!"quanly".equalsIgnoreCase(roleToSave) && !"user".equalsIgnoreCase(roleToSave)) {
                roleToSave = "user";
            }

            ps.setString(1, PasswordUtil.hashPassword(pass));
            ps.setString(2, roleToSave);
            ps.setString(3, hovaten);
            ps.setString(4, email);
            ps.setInt(5, maPhong);
            ps.setString(6, tendangnhap);

            int kq = ps.executeUpdate();

            if (kq > 0)
                thongbao.hienThongBao("Sửa thành công", "Thông báo");
            else
                thongbao.hienThongBao("Sửa thất bại", "Thông báo");

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể cập nhật user");
            thongbao.hienThongBao("Sửa thất bại", "Thông báo");
        }
    }

    // ================= XOÁ USER =================
    public static void xoaUser(String tenUser) {
        String sql = "DELETE FROM [dbo].[user] WHERE tenuser = ?";
        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenUser);
            int kq = ps.executeUpdate();

            if (kq > 0)
                thongbao.hienThongBao("Xóa thành công", "Thông báo");
            else
                thongbao.hienThongBao("Xóa KHÔNG thành công", "Thông báo");

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể xóa user");
            thongbao.hienThongBao("Xóa KHÔNG thành công", "Thông báo");
        }
    }
}

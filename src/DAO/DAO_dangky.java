package DAO;

import DTO.DTO_user;
import GUI.thongbao;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.PasswordUtil;

public class DAO_dangky {

    private static final Logger LOGGER = Logger.getLogger(DAO_dangky.class.getName());

    public static int dangKy(DTO_user user) {

        try (Connection conn = connection.getConnection()) {

            // ===== 1. Kiểm tra trùng username =====
            String checkSQL = "SELECT tenuser FROM [dbo].[user] WHERE tenuser = ?";
            try (PreparedStatement psCheck = conn.prepareStatement(checkSQL)) {
                psCheck.setString(1, user.getTendangnhap());

                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next()) {
                        thongbao.hienThongBao("Tên đăng nhập đã tồn tại!", "Thông báo");
                        return 0;
                    }
                }
            }

            // ===== 2. Insert USER =====
            String insertSQL =
                    "INSERT INTO [dbo].[user] " +
                    "(tenuser, password, hovaten, email, role, maPhong) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";

            try (PreparedStatement psInsert = conn.prepareStatement(insertSQL)) {

                String tenuser = user.getTendangnhap().trim();
                String hashedPassword = PasswordUtil.hashPassword(user.getMk());
                String hovaten = user.getHovaten().trim();
                String email = user.getEmail().trim();
                String role = user.getRole() != null ? user.getRole() : "user";
                
                // DEBUG: Log độ dài các field
                LOGGER.info("DEBUG - Độ dài các field:");
                LOGGER.info("  tenuser: " + tenuser.length() + " - [" + tenuser + "]");
                LOGGER.info("  password (hashed): " + hashedPassword.length() + " - [" + hashedPassword.substring(0, Math.min(50, hashedPassword.length())) + "...]");
                LOGGER.info("  hovaten: " + hovaten.length() + " - [" + hovaten + "]");
                LOGGER.info("  email: " + email.length() + " - [" + email + "]");
                LOGGER.info("  role: " + role.length() + " - [" + role + "]");
                LOGGER.info("  maPhong: " + user.getMaPhong());
                
                psInsert.setString(1, tenuser);
                psInsert.setString(2, hashedPassword);
                psInsert.setString(3, hovaten);
                psInsert.setString(4, email);
                psInsert.setString(5, role);
                // Xử lý maPhong null/0
                if (user.getMaPhong() > 0) {
                    psInsert.setInt(6, user.getMaPhong());
                } else {
                    psInsert.setNull(6, java.sql.Types.INTEGER);
                }

                int kq = psInsert.executeUpdate();

                if (kq > 0)
                    thongbao.hienThongBao("Đăng ký thành công!", "Thông báo");
                else
                    thongbao.hienThongBao("Đăng ký thất bại!", "Thông báo");

                return kq;
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Lỗi hệ thống khi đăng ký: " + e.getMessage(), e);
            thongbao.hienThongBao("Lỗi hệ thống: " + e.getMessage(), "Thông báo");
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
        LOGGER.log(Level.WARNING, "Không thể sửa tài khoản");
        return 0;
    }
}
}

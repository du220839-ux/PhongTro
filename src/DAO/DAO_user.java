package DAO;

import GUI.thongbao;
import java.sql.*;

public class DAO_user {

    // ================= LẤY TẤT CẢ USER =================
    public static ResultSet layUser() {
        String sql = "SELECT * FROM [dbo].[user]";
        return connection.getData(sql);
    }

    // ================= LẤY USER THEO TÊN =================
    public static ResultSet layUser_theoTen(String tendangnhap) {
        String sql = "SELECT * FROM [dbo].[user] WHERE tenuser = N'" + tendangnhap + "'";
        return connection.getData(sql);
    }

    // ================= LẤY USER THEO PHÒNG =================
    public static ResultSet layUser_theoPhong(int maPhong) {
        String sql = "SELECT * FROM [dbo].[user] WHERE maPhong = " + maPhong;
        return connection.getData(sql);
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
        ps.setString(2, pass);
        ps.setString(3, hovaten);
        ps.setString(4, email);
        ps.setString(5, role);
        ps.setInt(6, maKH);

        int kq = ps.executeUpdate();

        if (kq > 0)
            thongbao.thongbao("Thêm user thành công", "Thông báo");
        else
            thongbao.thongbao("Thêm user thất bại", "Thông báo");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    // ================= UPDATE USER =================
    public static void updateUser(String tendangnhap,
                                  String hovaten,
                                  String pass,
                                  String email,
                                  String quyen,
                                  int maPhong) {

        String sql = "UPDATE [dbo].[user] SET "
                + "password = N'" + pass + "', "
                + "role = N'" + quyen + "', "
                + "hovaten = N'" + hovaten + "', "
                + "email = N'" + email + "', "
                + "maPhong = " + maPhong + " "
                + "WHERE tenuser = N'" + tendangnhap + "'";

        int kq = connection.executeUpdate(sql);

        if (kq > 0)
            thongbao.thongbao("Sửa thành công", "Thông báo");
        else
            thongbao.thongbao("Sửa thất bại", "Thông báo");
    }

    // ================= XOÁ USER =================
    public static void xoaUser(String tenUser) {

        String sql = "DELETE FROM [dbo].[user] WHERE tenuser = N'" + tenUser + "'";
        int kq = connection.executeUpdate(sql);

        if (kq > 0)
            thongbao.thongbao("Xóa thành công", "Thông báo");
        else
            thongbao.thongbao("Xóa KHÔNG thành công", "Thông báo");
    }
}

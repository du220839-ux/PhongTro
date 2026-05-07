package DAO;

import DTO.DTO_ThongKe;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_ThongKe {

    private static final Logger LOGGER = Logger.getLogger(DAO_ThongKe.class.getName());

    public DTO_ThongKe layThongKe() {

        DTO_ThongKe tk = new DTO_ThongKe();

        try (Connection conn = connection.getConnection()) {

            // ===== TỔNG PHÒNG =====
            String sql1 = "SELECT COUNT(*) FROM phong";
            try (PreparedStatement ps1 = conn.prepareStatement(sql1);
                 ResultSet rs1 = ps1.executeQuery()) {
                if (rs1.next()) tk.setTongPhong(rs1.getInt(1));
            }

            // ===== PHÒNG ĐANG THUÊ =====
            String sql2 = "SELECT COUNT(*) FROM phong WHERE trangthai = N'Đang thuê'";
            try (PreparedStatement ps2 = conn.prepareStatement(sql2);
                 ResultSet rs2 = ps2.executeQuery()) {
                if (rs2.next()) tk.setPhongDangThue(rs2.getInt(1));
            }

            // ===== PHÒNG TRỐNG =====
            String sql3 = "SELECT COUNT(*) FROM phong WHERE trangthai = N'Trống'";
            try (PreparedStatement ps3 = conn.prepareStatement(sql3);
                 ResultSet rs3 = ps3.executeQuery()) {
                if (rs3.next()) tk.setPhongTrong(rs3.getInt(1));
            }

            // ===== HỢP ĐỒNG HIỆU LỰC =====
            String sql4 = "SELECT COUNT(*) FROM HopDong WHERE TrangThai = N'Đang hiệu lực'";
            try (PreparedStatement ps4 = conn.prepareStatement(sql4);
                 ResultSet rs4 = ps4.executeQuery()) {
                if (rs4.next()) tk.setHopDongHieuLuc(rs4.getInt(1));
            }

            // ===== TỔNG TIỀN THÁNG NÀY =====
            String sql5 = """
                SELECT ISNULL(SUM(tongTien),0)
                FROM HoaDon
                WHERE thang = MONTH(GETDATE())
                AND nam = YEAR(GETDATE())
            """;

            try (PreparedStatement ps5 = conn.prepareStatement(sql5);
                 ResultSet rs5 = ps5.executeQuery()) {
                if (rs5.next()) tk.setTongTienThang(rs5.getDouble(1));
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy dữ liệu thống kê");
        }

        return tk;
    }
}

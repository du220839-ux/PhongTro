package DAO;

import DTO.DTO_ThongKe;
import java.sql.*;

public class DAO_ThongKe {

    public DTO_ThongKe layThongKe() {

        DTO_ThongKe tk = new DTO_ThongKe();

        try (Connection conn = connection.getConnection()) {

            // ===== TỔNG PHÒNG =====
            String sql1 = "SELECT COUNT(*) FROM phong";
            ResultSet rs1 = conn.createStatement().executeQuery(sql1);
            if (rs1.next()) tk.setTongPhong(rs1.getInt(1));

            // ===== PHÒNG ĐANG THUÊ =====
            String sql2 = "SELECT COUNT(*) FROM phong WHERE trangthai = N'Đang thuê'";
            ResultSet rs2 = conn.createStatement().executeQuery(sql2);
            if (rs2.next()) tk.setPhongDangThue(rs2.getInt(1));

            // ===== PHÒNG TRỐNG =====
            String sql3 = "SELECT COUNT(*) FROM phong WHERE trangthai = N'Trống'";
            ResultSet rs3 = conn.createStatement().executeQuery(sql3);
            if (rs3.next()) tk.setPhongTrong(rs3.getInt(1));

            // ===== HỢP ĐỒNG HIỆU LỰC =====
            String sql4 = "SELECT COUNT(*) FROM HopDong WHERE TrangThai = N'Đang hiệu lực'";
            ResultSet rs4 = conn.createStatement().executeQuery(sql4);
            if (rs4.next()) tk.setHopDongHieuLuc(rs4.getInt(1));

            // ===== TỔNG TIỀN THÁNG NÀY =====
            String sql5 = """
                SELECT ISNULL(SUM(SoTien),0)
                FROM HoaDon
                WHERE MONTH(NgayLap)=MONTH(GETDATE())
                AND YEAR(NgayLap)=YEAR(GETDATE())
            """;

            ResultSet rs5 = conn.createStatement().executeQuery(sql5);
            if (rs5.next()) tk.setTongTienThang(rs5.getDouble(1));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tk;
    }
}

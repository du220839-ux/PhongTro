package DAO;

import DTO.DTO_BienLai;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_ThuTien {

    private static final Logger LOGGER = Logger.getLogger(DAO_ThuTien.class.getName());

    public static boolean thuTienHoaDon(int maHoaDon, String nguoiThu) {
        String sql = "{CALL sp_ThuTienHoaDon(?, ?)}";

        try (Connection conn = connection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, maHoaDon);
            cs.setString(2, nguoiThu);

            cs.execute();
            return true;

        } catch (SQLException e) {
            // Stored procedure may not exist on some databases. Try a Java-side fallback
            try {
                return thuTienHoaDonFallback(maHoaDon, nguoiThu);
            } catch (Exception ex) {
                LOGGER.log(Level.WARNING, "Thu tiền hóa đơn thất bại");
                return false;
            }
        }
    }

    /**
     * Fallback persistence: update the invoice status and insert a receipt row into BienLai.
     * This runs in a transaction so both operations succeed or roll back together.
     */
    private static boolean thuTienHoaDonFallback(int maHoaDon, String nguoiThu) throws Exception {
        String updateHoaDon = "UPDATE HoaDon SET TrangThai = N'Đã thanh toán' WHERE MaHoaDon = ?";

        String insertBienLai = "INSERT INTO BienLai (MaHoaDon, TenKhachHang, TenPhong, TongTien, NguoiThu, NgayThu) "
                + "SELECT hd.MaHoaDon, kh.tenKH as TenKhachHang, p.TenPhong as TenPhong, hd.TongTien, ?, GETDATE() "
                + "FROM HoaDon hd "
                + "LEFT JOIN HopDong h ON hd.MaHopDong = h.MaHopDong "
                + "LEFT JOIN KH kh ON h.MaKH = kh.MaKH "
                + "LEFT JOIN Phong p ON h.MaPhong = p.MaPhong "
                + "WHERE hd.MaHoaDon = ?";

        try (Connection conn = connection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psUpd = conn.prepareStatement(updateHoaDon)) {
                psUpd.setInt(1, maHoaDon);
                if (psUpd.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            try (PreparedStatement psIns = conn.prepareStatement(insertBienLai)) {
                psIns.setString(1, nguoiThu);
                psIns.setInt(2, maHoaDon);
                if (psIns.executeUpdate() == 0) {
                    // If insert failed, roll back and return false
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;
        }
    }
    // ================== LẤY BIÊN LAI ==================
    public static DTO_BienLai layBienLai(int maHoaDon) {
        // Lấy thông tin từ HoaDon + HopDong + KH + Phong
        // Nếu chưa thanh toán, dùng GETDATE() làm ngày hiển thị
        String sql = "SELECT hd.MaHoaDon, hd.TongTien, kh.tenKH, p.TenPhong, GETDATE() AS NgayThu " +
                     "FROM HoaDon hd " +
                     "LEFT JOIN HopDong h ON hd.MaHopDong = h.MaHopDong " +
                     "LEFT JOIN KH kh ON h.MaKH = kh.MaKH " +
                     "LEFT JOIN Phong p ON h.MaPhong = p.MaPhong " +
                     "WHERE hd.MaHoaDon = ?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    DTO_BienLai bl = new DTO_BienLai();
                    bl.setMaHoaDon(rs.getInt("MaHoaDon"));
                    bl.setTongTien(rs.getDouble("TongTien"));
                    bl.setTenKhachHang(rs.getString("tenKH"));
                    bl.setTenPhong(rs.getString("TenPhong"));
                    bl.setNguoiThu("Admin");

                    try {
                        java.sql.Date sqlDate = rs.getDate("NgayThu");
                        if (sqlDate != null) {
                            bl.setNgayThu(new java.util.Date(sqlDate.getTime()));
                        } else {
                            bl.setNgayThu(new java.util.Date());
                        }
                    } catch (SQLException ex) {
                        bl.setNgayThu(new java.util.Date());
                    }

                    return bl;
                }
            }

        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Không thể lấy biên lai");
        }

        return null;
    }
}

package DAO;

import DTO.DTO_phong;
import util.CurrencyUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_phong {

    private static final Logger LOGGER = Logger.getLogger(DAO_phong.class.getName());

    // ===== LẤY TẤT CẢ PHÒNG =====
    public static ArrayList<DTO_phong> getAll() {
        ArrayList<DTO_phong> list = new ArrayList<>();
        String sql = "SELECT * FROM phong";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DTO_phong p = new DTO_phong();
                p.setMaphong(rs.getInt("maphong"));
                p.setTenPhong(rs.getString("tenphong"));
                p.setDientich(rs.getInt("dientich"));
                p.setGia(rs.getDouble("gia"));
                p.setTrangthai(rs.getString("trangthai"));
                p.setGhichu(rs.getString("ghichu"));
                list.add(p);
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy danh sách phòng");
        }
        return list;
    }

    // ===== THÊM PHÒNG =====
    public static boolean themPhong(DTO_phong p) {
        String sql = "INSERT INTO phong(tenphong,dientich,gia,trangthai,ghichu)"
                   + " VALUES (?,?,?,?,?)";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getTenPhong());
            ps.setInt(2, p.getDientich());
            ps.setDouble(3, p.getGia());
            ps.setString(4, p.getTrangthai());
            ps.setString(5, p.getGhichu());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể thêm phòng");
            return false;
        }
    }

    // ===== CẬP NHẬT PHÒNG =====
    public static boolean capNhatPhong(DTO_phong p) {
        String sql = "UPDATE phong SET tenphong=?, dientich=?, gia=?, trangthai=?, ghichu=? WHERE maphong=?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getTenPhong());
            ps.setInt(2, p.getDientich());
            ps.setDouble(3, p.getGia());
            ps.setString(4, p.getTrangthai());
            ps.setString(5, p.getGhichu());
            ps.setInt(6, p.getMaphong());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể cập nhật phòng");
            return false;
        }
    }

    // ===== CẬP NHẬT TRẠNG THÁI NHANH =====
    public static boolean capNhatTrangThai(int maPhong, String trangThai) {
        String sql = "UPDATE phong SET trangthai=? WHERE maphong=?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trangThai);
            ps.setInt(2, maPhong);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể cập nhật trạng thái phòng");
            return false;
        }
    }

    // ===== XÓA PHÒNG =====
    public static boolean xoaPhong(int maPhong) {
        String sql = "DELETE FROM phong WHERE maphong=?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maPhong);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể xóa phòng");
            return false;
        }
    }

    // ===== PHÒNG TRỐNG =====
    public static ArrayList<DTO_phong> getPhongTrong() {
        ArrayList<DTO_phong> list = new ArrayList<>();
        String sql = "SELECT * FROM phong WHERE trangthai = N'Trống'";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DTO_phong p = new DTO_phong();
                p.setMaphong(rs.getInt("maphong"));
                p.setTenPhong(rs.getString("tenphong"));
                p.setDientich(rs.getInt("dientich"));
                p.setGia(rs.getDouble("gia"));
                p.setTrangthai(rs.getString("trangthai"));
                p.setGhichu(rs.getString("ghichu"));
                list.add(p);
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy danh sách phòng trống");
        }
        return list;
    }

    // ===== THỐNG KÊ =====
    public static int demTheoTrangThai(String trangThai) {
        String sql = "SELECT COUNT(*) FROM phong WHERE trangthai=?";
        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trangThai);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể thống kê phòng theo trạng thái");
        }
        return 0;
    }
   public static ResultSet phongCuaUser(int maPhong)
    throws Exception {

        Connection conn = connection.getConnection();

        String sql = "SELECT * FROM Phong WHERE maPhong = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, maPhong);

        return ps.executeQuery();
    }
    public static DTO_phong getById(int maPhong) {

    String sql = "SELECT * FROM phong WHERE maphong=?";

    try (Connection conn = connection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maPhong);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new DTO_phong(
                    rs.getInt("maphong"),
                    rs.getString("tenphong"),
                    rs.getInt("dientich"),
                    rs.getDouble("gia"),
                    rs.getString("trangthai"),
                    rs.getString("ghichu")
            );
        }

    } catch (Exception e) {
        LOGGER.log(Level.WARNING, "Không thể lấy phòng theo mã");
    }

    return null;
}
public static ArrayList<String[]> thongTinPhongTrangChu() {

    ArrayList<String[]> list = new ArrayList<>();

    String sql = """
        SELECT 
            p.maphong,
            p.tenphong,
            p.gia,
            k.tenKH
        FROM phong p
        LEFT JOIN HopDong hd ON p.maphong = hd.MaPhong
        LEFT JOIN KH k ON hd.MaKH = k.maKH
    """;

    try (Connection conn = connection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            String tenPhong = rs.getString("tenphong");
            double giaValue = rs.getDouble("gia");
            String gia = CurrencyUtil.formatVNDNumber(giaValue);
            String tenKH = rs.getString("tenKH");

            if (tenKH == null)
                tenKH = "Chưa có người thuê";

            list.add(new String[]{tenPhong, gia, tenKH});
        }

    } catch (Exception e) {
        LOGGER.log(Level.WARNING, "Không thể lấy thông tin phòng trang chủ");
    }

    return list;
}
}

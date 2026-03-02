package DAO;

import DTO.DTO_HopDong;
import java.sql.*;
import java.util.ArrayList;

public class DAO_HopDongDAO {

    // =========================
    // LẤY KẾT NỐI
    // =========================
    private Connection getConn() throws Exception {
        return connection.getConnection(); // class connection của bạn
    }

    // =========================
    // LẤY TẤT CẢ HỢP ĐỒNG
    // =========================
    public ArrayList<DTO_HopDong> getAllHopDong() {
        ArrayList<DTO_HopDong> list = new ArrayList<>();
        String sql = "SELECT * FROM HopDong";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(readHopDong(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // =========================
    // THÊM HỢP ĐỒNG
    // =========================
    public boolean insertHopDong(DTO_HopDong hd) {

    String insertHD = """
        INSERT INTO HopDong
        (MaKH, MaPhong, MaNV, NgayBatDau, NgayKetThuc, TienCoc, GiaThue, TrangThai)
        VALUES (?, ?, ?, ?, ?, ?, ?, N'Đang hiệu lực')
    """;

    String updatePhong = """
        UPDATE Phong
        SET TrangThai = N'Đang thuê'
        WHERE MaPhong = ?
    """;

    try (Connection conn = getConn()) {

        conn.setAutoCommit(false);

        // 1. INSERT HỢP ĐỒNG
        try (PreparedStatement ps = conn.prepareStatement(insertHD)) {

            ps.setInt(1, hd.getMaKH());
            ps.setInt(2, hd.getMaPhong());
            ps.setInt(3, hd.getMaNV());
            ps.setDate(4, hd.getNgayBatDau());
            ps.setDate(5, hd.getNgayKetThuc());
            ps.setDouble(6, hd.getTienCoc());
            ps.setDouble(7, hd.getGiaThue());

            if (ps.executeUpdate() == 0) {
                conn.rollback();
                return false;
            }
        }

        // 2. UPDATE PHÒNG
        try (PreparedStatement ps = conn.prepareStatement(updatePhong)) {
            ps.setInt(1, hd.getMaPhong());
            ps.executeUpdate();
        }

        // 3. LẤY TÊN KHÁCH HÀNG
        String tenKH = "";
        String sqlKH = "SELECT tenKH FROM KH WHERE maKH = ?";
        try (PreparedStatement psKH = conn.prepareStatement(sqlKH)) {
            psKH.setInt(1, hd.getMaKH());
            ResultSet rsKH = psKH.executeQuery();
            if (rsKH.next()) {
                tenKH = rsKH.getString("tenKH");
            }
        }

        // 4. TẠO USER TỰ ĐỘNG
        taoUserTuHopDong(conn, hd, tenKH);

        conn.commit();
        return true;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
    // =========================
    // CẬP NHẬT HỢP ĐỒNG
    // =========================
    public boolean updateHopDong(DTO_HopDong hd) {

        String sql = """
            UPDATE HopDong SET
                MaKH = ?,
                MaPhong = ?,
                MaNV = ?,
                NgayBatDau = ?,
                NgayKetThuc = ?,
                TienCoc = ?,
                GiaThue = ?
            WHERE MaHopDong = ?
        """;

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hd.getMaKH());
            ps.setInt(2, hd.getMaPhong());
            ps.setInt(3, hd.getMaNV());
            ps.setDate(4, hd.getNgayBatDau());
            ps.setDate(5, hd.getNgayKetThuc());
            ps.setDouble(6, hd.getTienCoc());
            ps.setDouble(7, hd.getGiaThue());
            ps.setInt(8, hd.getMaHopDong());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =========================
    // ĐÓNG HỢP ĐỒNG
    // =========================
    public boolean closeHopDong(int maHopDong, int maPhong) {

        String updateHD = """
            UPDATE HopDong
            SET TrangThai = N'Hết hạn'
            WHERE MaHopDong = ?
        """;

        String updatePhong = """
            UPDATE Phong
            SET TrangThai = N'Trống'
            WHERE MaPhong = ?
        """;

        try (Connection conn = getConn()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(updateHD)) {
                ps.setInt(1, maHopDong);
                if (ps.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(updatePhong)) {
                ps.setInt(1, maPhong);
                if (ps.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =========================
    // XÓA HỢP ĐỒNG
    // =========================
    public boolean deleteHopDong(int maHopDong) {

        String sql = "DELETE FROM HopDong WHERE MaHopDong = ?";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHopDong);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =========================
    // TÌM THEO ID
    // =========================
    public DTO_HopDong getHopDongById(int id) {

        String sql = "SELECT * FROM HopDong WHERE MaHopDong = ?";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return readHopDong(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // =========================
    // LẤY HỢP ĐỒNG ĐANG HIỆU LỰC
    // =========================
    public ArrayList<DTO_HopDong> getHopDongHieuLuc() {

        ArrayList<DTO_HopDong> list = new ArrayList<>();

        String sql = """
            SELECT * FROM HopDong
            WHERE TrangThai = N'Đang hiệu lực'
        """;

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next())
                list.add(readHopDong(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // =========================
    // HÀM ĐỌC HỢP ĐỒNG
    // =========================
    private DTO_HopDong readHopDong(ResultSet rs) throws Exception {

        DTO_HopDong hd = new DTO_HopDong();

        hd.setMaHopDong(rs.getInt("MaHopDong"));
        hd.setMaKH(rs.getInt("MaKH"));
        hd.setMaPhong(rs.getInt("MaPhong"));
        hd.setMaNV(rs.getInt("MaNV"));
        hd.setNgayBatDau(rs.getDate("NgayBatDau"));
        hd.setNgayKetThuc(rs.getDate("NgayKetThuc"));
        hd.setTienCoc(rs.getDouble("TienCoc"));
        hd.setGiaThue(rs.getDouble("GiaThue"));
        hd.setTrangThai(rs.getString("TrangThai"));

        return hd;
    }

    public DTO_HopDong getHopDongTheoPhong(int maPhong) {

    String sql = """
        SELECT TOP 1 *
        FROM HopDong
        WHERE MaPhong = ?
        AND TrangThai = N'Đang hiệu lực'
        ORDER BY MaHopDong DESC
    """;

    try (Connection conn = getConn();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maPhong);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return readHopDong(rs);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}
public DTO_HopDong getHopDongTheoKH(int maKH) {

    String sql = """
        SELECT TOP 1 *
        FROM HopDong
        WHERE MaKH = ?
        AND TrangThai = N'Đang hiệu lực'
        ORDER BY MaHopDong DESC
    """;

    try (Connection conn = getConn();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maKH);
        ResultSet rs = ps.executeQuery();

        if (rs.next())
            return readHopDong(rs);

    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}
private void taoUserTuHopDong(Connection conn,
                              DTO_HopDong hd,
                              String tenKH) throws Exception {

    String checkUser = """
        SELECT COUNT(*) 
        FROM [user]
        WHERE maKH = ?
    """;

    try (PreparedStatement ps = conn.prepareStatement(checkUser)) {
        ps.setInt(1, hd.getMaKH());
        ResultSet rs = ps.executeQuery();

        if (rs.next() && rs.getInt(1) > 0)
            return; // đã có user rồi
    }

    String insertUser = """
        INSERT INTO [user]
        (tenuser, password, hovaten, role, maKH, maPhong)
        VALUES (?, ?, ?, 'user', ?, ?)
    """;

    try (PreparedStatement ps = conn.prepareStatement(insertUser)) {

        ps.setString(1, "kh" + hd.getMaKH());
        ps.setString(2, "123456"); // mật khẩu mặc định
        ps.setString(3, tenKH);    // 👈 TÊN KH
        ps.setInt(4, hd.getMaKH());
        ps.setInt(5, hd.getMaPhong());

        ps.executeUpdate();
    }
}
}

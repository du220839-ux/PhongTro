package DAO;

import DTO.DTO_HoaDon;
import java.sql.*;
import java.util.ArrayList;

public class DAO_HoaDon {

    // ================= GET ALL =================
    public ArrayList<DTO_HoaDon> getAll() {
        ArrayList<DTO_HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DTO_HoaDon hd = mapResultSet(rs);
                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= CHECK TRÙNG =================
    public boolean exists(int maHopDong, int thang, int nam) {
        String sql = """
            SELECT COUNT(*) 
            FROM HoaDon 
            WHERE maHopDong = ? AND thang = ? AND nam = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHopDong);
            ps.setInt(2, thang);
            ps.setInt(3, nam);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= INSERT =================
    public boolean insert(DTO_HoaDon hd) {
        String sql = """
            INSERT INTO HoaDon
            (maHopDong, thang, nam, tienPhong, tienDien, tienNuoc, tienInternet, phiRac, tongTien, trangThai)
            VALUES (?,?,?,?,?,?,?,?,?,?)
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hd.getMaHopDong());
            ps.setInt(2, hd.getThang());
            ps.setInt(3, hd.getNam());
            ps.setDouble(4, hd.getTienPhong());
            ps.setDouble(5, hd.getTienDien());
            ps.setDouble(6, hd.getTienNuoc());
            ps.setDouble(7, hd.getTienInternet());
            ps.setDouble(8, hd.getPhiRac());
            ps.setDouble(9, hd.getTongTien());
            ps.setString(10, hd.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= THU TIỀN =================
    public boolean capNhatTrangThai(int maHoaDon, String trangThai) {
        String sql = "UPDATE HoaDon SET trangThai = ? WHERE maHoaDon = ?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trangThai);
            ps.setInt(2, maHoaDon);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= MAP =================
    private DTO_HoaDon mapResultSet(ResultSet rs) throws SQLException {
        DTO_HoaDon hd = new DTO_HoaDon();
        hd.setMaHoaDon(rs.getInt("maHoaDon"));
        hd.setMaHopDong(rs.getInt("maHopDong"));
        hd.setThang(rs.getInt("thang"));
        hd.setNam(rs.getInt("nam"));
        hd.setTienPhong(rs.getDouble("tienPhong"));
        hd.setTienDien(rs.getDouble("tienDien"));
        hd.setTienNuoc(rs.getDouble("tienNuoc"));
        hd.setTienInternet(rs.getDouble("tienInternet"));
        hd.setPhiRac(rs.getDouble("phiRac"));
        hd.setTongTien(rs.getDouble("tongTien"));
        hd.setTrangThai(rs.getString("trangThai"));
        return hd;
    }
    // ===============================
// KIỂM TRA ĐÃ CÓ HÓA ĐƠN CHƯA
// ===============================
public boolean existsHoaDon(int maHopDong, int thang, int nam) {
    String sql = """
        SELECT COUNT(*) 
        FROM HoaDon
        WHERE maHopDong = ?
          AND thang = ?
          AND nam = ?
    """;

    try {
        Connection conn = connection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, maHopDong);
        ps.setInt(2, thang);
        ps.setInt(3, nam);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

}

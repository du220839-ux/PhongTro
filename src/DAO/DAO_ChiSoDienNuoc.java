package DAO;

import DTO.DTO_ChiSoDienNuoc;
import java.sql.*;
import java.util.ArrayList;

public class DAO_ChiSoDienNuoc {

    // ================= GET ALL =================
    public ArrayList<DTO_ChiSoDienNuoc> getAll() {
        ArrayList<DTO_ChiSoDienNuoc> list = new ArrayList<>();
        String sql = "SELECT * FROM ChiSoDienNuoc ORDER BY Nam DESC, Thang DESC";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DTO_ChiSoDienNuoc cs = mapResultSet(rs);
                list.add(cs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= GET BY HOP DONG =================
    public ArrayList<DTO_ChiSoDienNuoc> getByHopDong(int maHopDong) {
        ArrayList<DTO_ChiSoDienNuoc> list = new ArrayList<>();
        String sql = "SELECT * FROM ChiSoDienNuoc WHERE MaHopDong = ? ORDER BY Nam DESC, Thang DESC";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHopDong);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DTO_ChiSoDienNuoc cs = mapResultSet(rs);
                list.add(cs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= GET BY MONTH =================
    public DTO_ChiSoDienNuoc getByMonth(int maHopDong, int thang, int nam) {
        String sql = """
            SELECT * FROM ChiSoDienNuoc 
            WHERE MaHopDong = ? AND Thang = ? AND Nam = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHopDong);
            ps.setInt(2, thang);
            ps.setInt(3, nam);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= INSERT =================
    public boolean insert(DTO_ChiSoDienNuoc cs) {
        String sql = """
            INSERT INTO ChiSoDienNuoc
            (MaHopDong, Thang, Nam, ChiSoHienTaiDien, ChiSoHienTaiNuoc, 
             ChiSoTruocDoDien, ChiSoTruocDoNuoc, NgayGhi)
            VALUES (?,?,?,?,?,?,?,GETDATE())
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cs.getMaHopDong());
            ps.setInt(2, cs.getThang());
            ps.setInt(3, cs.getNam());
            ps.setDouble(4, cs.getChiSoHienTaiDien());
            ps.setDouble(5, cs.getChiSoHienTaiNuoc());
            ps.setDouble(6, cs.getChiSoTruocDoDien());
            ps.setDouble(7, cs.getChiSoTruocDoNuoc());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= UPDATE =================
    public boolean update(DTO_ChiSoDienNuoc cs) {
        String sql = """
            UPDATE ChiSoDienNuoc 
            SET ChiSoHienTaiDien = ?, ChiSoHienTaiNuoc = ?,
                ChiSoTruocDoDien = ?, ChiSoTruocDoNuoc = ?
            WHERE MaChiSo = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, cs.getChiSoHienTaiDien());
            ps.setDouble(2, cs.getChiSoHienTaiNuoc());
            ps.setDouble(3, cs.getChiSoTruocDoDien());
            ps.setDouble(4, cs.getChiSoTruocDoNuoc());
            ps.setInt(5, cs.getMaChiSo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // ================= UPDATE CHỈ SỐ HIỆN TẠI (giữ số cũ) =================
    public boolean updateChiSoHienTai(int maChiSo, double chiSoHienTaiDien, double chiSoHienTaiNuoc) {
        String sql = """
            UPDATE ChiSoDienNuoc 
            SET ChiSoHienTaiDien = ?, ChiSoHienTaiNuoc = ?
            WHERE MaChiSo = ?
        """;

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, chiSoHienTaiDien);
            ps.setDouble(2, chiSoHienTaiNuoc);
            ps.setInt(3, maChiSo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DELETE =================
    public boolean delete(int maChiSo) {
        String sql = "DELETE FROM ChiSoDienNuoc WHERE MaChiSo = ?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maChiSo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= CHECK EXIST =================
    public boolean exists(int maHopDong, int thang, int nam) {
        String sql = """
            SELECT COUNT(*) FROM ChiSoDienNuoc 
            WHERE MaHopDong = ? AND Thang = ? AND Nam = ?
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

    // ================= MAP =================
    private DTO_ChiSoDienNuoc mapResultSet(ResultSet rs) throws SQLException {
        DTO_ChiSoDienNuoc cs = new DTO_ChiSoDienNuoc();
        cs.setMaChiSo(rs.getInt("MaChiSo"));
        cs.setMaHopDong(rs.getInt("MaHopDong"));
        cs.setThang(rs.getInt("Thang"));
        cs.setNam(rs.getInt("Nam"));
        cs.setChiSoHienTaiDien(rs.getDouble("ChiSoHienTaiDien"));
        cs.setChiSoHienTaiNuoc(rs.getDouble("ChiSoHienTaiNuoc"));
        cs.setChiSoTruocDoDien(rs.getDouble("ChiSoTruocDoDien"));
        cs.setChiSoTruocDoNuoc(rs.getDouble("ChiSoTruocDoNuoc"));
        cs.setNgayGhi(rs.getDate("NgayGhi"));
        return cs;
    }
}

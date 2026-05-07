package DAO;

import DTO.DTO_ChiSoDienNuoc;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_ChiSoDienNuoc {

    private static final Logger LOGGER = Logger.getLogger(DAO_ChiSoDienNuoc.class.getName());

    private boolean useLegacyHopDongSchema(Connection conn) throws SQLException {
        return hasColumn(conn, "ChiSoDienNuoc", "MaHopDong");
    }

    private boolean hasColumn(Connection conn, String tableName, String columnName) throws SQLException {
        DatabaseMetaData meta = conn.getMetaData();
        try (ResultSet rs = meta.getColumns(null, null, tableName, columnName)) {
            return rs.next();
        }
    }

    private int resolveKeyValue(Connection conn, int maHopDongOrMaPhong, boolean legacySchema) throws SQLException {
        if (legacySchema) {
            return maHopDongOrMaPhong;
        }

        String sql = "SELECT TOP 1 MaPhong FROM HopDong WHERE MaHopDong = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHopDongOrMaPhong);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("MaPhong");
                }
            }
        }

        return maHopDongOrMaPhong;
    }

    // ================= GET ALL =================
    public ArrayList<DTO_ChiSoDienNuoc> getAll() {
        ArrayList<DTO_ChiSoDienNuoc> list = new ArrayList<>();
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            String sql = legacy
                    ? "SELECT * FROM ChiSoDienNuoc ORDER BY Nam DESC, Thang DESC"
                    : "SELECT * FROM ChiSoDienNuoc ORDER BY nam DESC, thang DESC";

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    DTO_ChiSoDienNuoc cs = mapResultSet(rs, legacy);
                    list.add(cs);
                }
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy danh sách chỉ số điện nước: {0}", e.getMessage());
        }
        return list;
    }

    // ================= GET BY HOP DONG =================
    public ArrayList<DTO_ChiSoDienNuoc> getByHopDong(int maHopDong) {
        ArrayList<DTO_ChiSoDienNuoc> list = new ArrayList<>();
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            int keyValue = resolveKeyValue(conn, maHopDong, legacy);
            String sql = legacy
                    ? "SELECT * FROM ChiSoDienNuoc WHERE MaHopDong = ? ORDER BY Nam DESC, Thang DESC"
                    : "SELECT * FROM ChiSoDienNuoc WHERE maphong = ? ORDER BY nam DESC, thang DESC";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, keyValue);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        DTO_ChiSoDienNuoc cs = mapResultSet(rs, legacy);
                        list.add(cs);
                    }
                }
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy chỉ số theo hợp đồng/phòng: {0}", e.getMessage());
        }
        return list;
    }

    // ================= GET BY MONTH =================
    public DTO_ChiSoDienNuoc getByMonth(int maHopDong, int thang, int nam) {
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            int keyValue = resolveKeyValue(conn, maHopDong, legacy);

            String sql = legacy
                    ? "SELECT * FROM ChiSoDienNuoc WHERE MaHopDong = ? AND Thang = ? AND Nam = ?"
                    : "SELECT * FROM ChiSoDienNuoc WHERE maphong = ? AND thang = ? AND nam = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, keyValue);
                ps.setInt(2, thang);
                ps.setInt(3, nam);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapResultSet(rs, legacy);
                    }
                }
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể lấy chỉ số theo tháng: {0}", e.getMessage());
        }
        return null;
    }

    // ================= INSERT =================
    public boolean insert(DTO_ChiSoDienNuoc cs) {
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            int keyValue = resolveKeyValue(conn, cs.getMaHopDong(), legacy);

            String sql = legacy
                    ? "INSERT INTO ChiSoDienNuoc (MaHopDong, Thang, Nam, ChiSoHienTaiDien, ChiSoHienTaiNuoc, ChiSoTruocDoDien, ChiSoTruocDoNuoc, NgayGhi) VALUES (?,?,?,?,?,?,?,GETDATE())"
                    : "INSERT INTO ChiSoDienNuoc (maphong, thang, nam, soDienCu, soDienMoi, soNuocCu, soNuocMoi, ngayGhi) VALUES (?,?,?,?,?,?,?,GETDATE())";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, keyValue);
                ps.setInt(2, cs.getThang());
                ps.setInt(3, cs.getNam());
                if (legacy) {
                    ps.setDouble(4, cs.getChiSoHienTaiDien());
                    ps.setDouble(5, cs.getChiSoHienTaiNuoc());
                    ps.setDouble(6, cs.getChiSoTruocDoDien());
                    ps.setDouble(7, cs.getChiSoTruocDoNuoc());
                } else {
                    ps.setDouble(4, cs.getChiSoTruocDoDien());
                    ps.setDouble(5, cs.getChiSoHienTaiDien());
                    ps.setDouble(6, cs.getChiSoTruocDoNuoc());
                    ps.setDouble(7, cs.getChiSoHienTaiNuoc());
                }

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể thêm chỉ số điện nước: {0}", e.getMessage());
        }
        return false;
    }

    // ================= UPDATE =================
    public boolean update(DTO_ChiSoDienNuoc cs) {
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            String sql = legacy
                    ? "UPDATE ChiSoDienNuoc SET ChiSoHienTaiDien = ?, ChiSoHienTaiNuoc = ?, ChiSoTruocDoDien = ?, ChiSoTruocDoNuoc = ? WHERE MaChiSo = ?"
                    : "UPDATE ChiSoDienNuoc SET soDienCu = ?, soDienMoi = ?, soNuocCu = ?, soNuocMoi = ? WHERE maChiSo = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (legacy) {
                    ps.setDouble(1, cs.getChiSoHienTaiDien());
                    ps.setDouble(2, cs.getChiSoHienTaiNuoc());
                    ps.setDouble(3, cs.getChiSoTruocDoDien());
                    ps.setDouble(4, cs.getChiSoTruocDoNuoc());
                } else {
                    ps.setDouble(1, cs.getChiSoTruocDoDien());
                    ps.setDouble(2, cs.getChiSoHienTaiDien());
                    ps.setDouble(3, cs.getChiSoTruocDoNuoc());
                    ps.setDouble(4, cs.getChiSoHienTaiNuoc());
                }
                ps.setInt(5, cs.getMaChiSo());

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể cập nhật chỉ số điện nước: {0}", e.getMessage());
        }
        return false;
    }
    
    // ================= UPDATE CHỈ SỐ HIỆN TẠI (giữ số cũ) =================
    public boolean updateChiSoHienTai(int maChiSo, double chiSoHienTaiDien, double chiSoHienTaiNuoc) {
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            String sql = legacy
                    ? "UPDATE ChiSoDienNuoc SET ChiSoHienTaiDien = ?, ChiSoHienTaiNuoc = ? WHERE MaChiSo = ?"
                    : "UPDATE ChiSoDienNuoc SET soDienMoi = ?, soNuocMoi = ? WHERE maChiSo = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setDouble(1, chiSoHienTaiDien);
                ps.setDouble(2, chiSoHienTaiNuoc);
                ps.setInt(3, maChiSo);

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể cập nhật chỉ số hiện tại: {0}", e.getMessage());
        }
        return false;
    }

    // ================= DELETE =================
    public boolean delete(int maChiSo) {
        String sql = "DELETE FROM ChiSoDienNuoc WHERE maChiSo = ?";

        try (Connection conn = connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maChiSo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể xóa chỉ số điện nước: {0}", e.getMessage());
        }
        return false;
    }

    // ================= CHECK EXIST =================
    public boolean exists(int maHopDong, int thang, int nam) {
        try (Connection conn = connection.getConnection()) {
            boolean legacy = useLegacyHopDongSchema(conn);
            int keyValue = resolveKeyValue(conn, maHopDong, legacy);
            String sql = legacy
                    ? "SELECT COUNT(*) FROM ChiSoDienNuoc WHERE MaHopDong = ? AND Thang = ? AND Nam = ?"
                    : "SELECT COUNT(*) FROM ChiSoDienNuoc WHERE maphong = ? AND thang = ? AND nam = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, keyValue);
                ps.setInt(2, thang);
                ps.setInt(3, nam);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1) > 0;
                    }
                }
            }

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Không thể kiểm tra tồn tại chỉ số điện nước: {0}", e.getMessage());
        }
        return false;
    }

    // ================= MAP =================
    private DTO_ChiSoDienNuoc mapResultSet(ResultSet rs, boolean legacySchema) throws SQLException {
        DTO_ChiSoDienNuoc cs = new DTO_ChiSoDienNuoc();
        if (legacySchema) {
            cs.setMaChiSo(rs.getInt("MaChiSo"));
            cs.setMaHopDong(rs.getInt("MaHopDong"));
            cs.setThang(rs.getInt("Thang"));
            cs.setNam(rs.getInt("Nam"));
            cs.setChiSoHienTaiDien(rs.getDouble("ChiSoHienTaiDien"));
            cs.setChiSoHienTaiNuoc(rs.getDouble("ChiSoHienTaiNuoc"));
            cs.setChiSoTruocDoDien(rs.getDouble("ChiSoTruocDoDien"));
            cs.setChiSoTruocDoNuoc(rs.getDouble("ChiSoTruocDoNuoc"));
            cs.setNgayGhi(rs.getDate("NgayGhi"));
        } else {
            cs.setMaChiSo(rs.getInt("maChiSo"));
            cs.setMaHopDong(rs.getInt("maphong"));
            cs.setThang(rs.getInt("thang"));
            cs.setNam(rs.getInt("nam"));
            cs.setChiSoTruocDoDien(rs.getDouble("soDienCu"));
            cs.setChiSoHienTaiDien(rs.getDouble("soDienMoi"));
            cs.setChiSoTruocDoNuoc(rs.getDouble("soNuocCu"));
            cs.setChiSoHienTaiNuoc(rs.getDouble("soNuocMoi"));
            cs.setNgayGhi(rs.getDate("ngayGhi"));
        }
        return cs;
    }
}

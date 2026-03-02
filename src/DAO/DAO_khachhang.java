package DAO;

import DTO.DTO_KhachHang;
import java.sql.*;
import java.util.ArrayList;

public class DAO_khachhang {

    // ================== LẤY CONNECTION AN TOÀN ==================
    private static Connection getConn() throws Exception {
        Connection conn = connection.getConnection();
        if (conn == null)
            throw new Exception("Không kết nối được SQL Server");
        return conn;
    }

    // ================== GET ALL ==================
    public static ArrayList<DTO_KhachHang> getAll() {

        ArrayList<DTO_KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KH";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next())
                list.add(readKH(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================== INSERT ==================
    public static boolean insert(DTO_KhachHang kh) {

        String sql = """
            INSERT INTO KH
            (maloaiKH, tenKH, tuoi, gioitinh, sdt, soCMND, ghichu)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 🔹 FIX 1: maloaiKH NULL
            if (kh.getMaloaiKH() == 0)
                ps.setNull(1, Types.INTEGER);
            else
                ps.setInt(1, kh.getMaloaiKH());

            ps.setString(2, kh.getHoTen());
            ps.setInt(3, kh.getTuoi());
            ps.setString(4, kh.getGioiTinh());
            ps.setString(5, kh.getDienThoai());
            ps.setString(6, kh.getSoCCCD());
            ps.setString(7, kh.getGhiChu());

            int kq = ps.executeUpdate();
            System.out.println("Insert KH = " + kq);
            return kq > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("❌ CCCD bị trùng hoặc FK lỗi");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================== UPDATE ==================
    public static boolean update(DTO_KhachHang kh) {

        String sql = """
            UPDATE KH SET
                maloaiKH=?,
                tenKH=?,
                tuoi=?,
                gioitinh=?,
                sdt=?,
                soCMND=?,
                ghichu=?
            WHERE maKH=?
        """;

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (kh.getMaloaiKH() == 0)
                ps.setNull(1, Types.INTEGER);
            else
                ps.setInt(1, kh.getMaloaiKH());

            ps.setString(2, kh.getHoTen());
            ps.setInt(3, kh.getTuoi());
            ps.setString(4, kh.getGioiTinh());
            ps.setString(5, kh.getDienThoai());
            ps.setString(6, kh.getSoCCCD());
            ps.setString(7, kh.getGhiChu());
            ps.setInt(8, kh.getMaKH());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================== DELETE ==================
    public static boolean delete(int maKH) {

        String sql = "DELETE FROM KH WHERE maKH=?";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maKH);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================== SEARCH ==================
    public static ArrayList<DTO_KhachHang> search(String keyword) {

        ArrayList<DTO_KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KH WHERE tenKH LIKE ?";

        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next())
                list.add(readKH(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================== HÀM ĐỌC KH ==================
    private static DTO_KhachHang readKH(ResultSet rs) throws Exception {

        DTO_KhachHang kh = new DTO_KhachHang();
        kh.setMaKH(rs.getInt("maKH"));
        kh.setMaloaiKH(rs.getInt("maloaiKH"));
        kh.setHoTen(rs.getString("tenKH"));
        kh.setTuoi(rs.getInt("tuoi"));
        kh.setGioiTinh(rs.getString("gioitinh"));
        kh.setDienThoai(rs.getString("sdt"));
        kh.setSoCCCD(rs.getString("soCMND"));
        kh.setGhiChu(rs.getString("ghichu"));
        return kh;
    }
}

package DAO;

import DTO.DTO_phieuthue;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DAO_phieuthue {

    public static boolean them(DTO_phieuthue pt) {
        String sql = "INSERT INTO phieuthue "
                   + "(maphong, tenphong, tennhanvien, giaPhong, "
                   + " tenKH, tuoi, sdt, soCMND, ngaythue) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = connection.getConnection(); // hàm kết nối của bạn
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, pt.getMaphong());
            ps.setString(2, pt.getTenphong());
            ps.setString(3, pt.getTenuser());
            ps.setDouble(4, pt.getGiaphong());
            ps.setString(5, pt.getTenKH());
            ps.setInt(6, pt.getTuoi());
            ps.setString(7, pt.getSdt());
            ps.setString(8, pt.getCMND());
            ps.setDate(9, new java.sql.Date(pt.getNgaythue().getTime()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

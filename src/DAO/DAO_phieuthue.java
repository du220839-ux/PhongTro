package DAO;

import DTO.DTO_phieuthue;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAO_phieuthue {

    private static final Logger LOGGER = Logger.getLogger(DAO_phieuthue.class.getName());

    public static boolean them(DTO_phieuthue pt) {
        String sql = "INSERT INTO phieuthue "
                   + "(maphong, tenphong, tennhanvien, giaPhong, "
                   + " tenKH, tuoi, sdt, soCMND, ngaythue) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

           try (Connection conn = connection.getConnection();
               PreparedStatement ps = conn.prepareStatement(sql)) {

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

        } catch (SQLException | RuntimeException e) {
            LOGGER.log(Level.WARNING, "Không thể thêm phiếu thuê");
            return false;
        }
    }
}

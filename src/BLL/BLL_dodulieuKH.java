package BLL;

import DAO.connection;
import GUI.thongbao;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class BLL_dodulieuKH {

    public static void dodulieuKH(JTable tbl) {
        DefaultTableModel tblModel = (DefaultTableModel) tbl.getModel();
        tblModel.setRowCount(0);

        Object obj[] = new Object[8];

        String sql = "SELECT * FROM KH";
        ResultSet rs = connection.getData(sql);

        try {
            while (rs.next()) {
                obj[0] = tblModel.getRowCount() + 1; // STT
                obj[1] = rs.getInt("maKH");
                obj[2] = rs.getString("tenKH");
                obj[3] = rs.getString("soCMND");     // = soCCCD
                obj[4] = rs.getString("sdt");        // = dienThoai
                obj[5] = rs.getString("diachi");
                obj[6] = rs.getDate("ngaysinh");
                obj[7] = rs.getString("gioitinh");

                tblModel.addRow(obj);
            }
        } catch (SQLException ex) {
            thongbao.hienThongBao("Không đổ được dữ liệu KH", "Lỗi");
        }
    }

    public static void dodulieuTimKiem(JTable tbl, String tuKhoa) {
        DefaultTableModel tblModel = (DefaultTableModel) tbl.getModel();
        tblModel.setRowCount(0);

        Object obj[] = new Object[8];

        String sql = "SELECT * FROM KH WHERE tenKH LIKE N'%" + tuKhoa + "%'";
        ResultSet rs = connection.getData(sql);

        try {
            while (rs.next()) {
                obj[0] = tblModel.getRowCount() + 1;
                obj[1] = rs.getInt("maKH");
                obj[2] = rs.getString("tenKH");
                obj[3] = rs.getString("soCMND");
                obj[4] = rs.getString("sdt");
                obj[5] = rs.getString("diachi");
                obj[6] = rs.getDate("ngaysinh");
                obj[7] = rs.getString("gioitinh");

                tblModel.addRow(obj);
            }
        } catch (SQLException ex) {
            thongbao.hienThongBao("Không tìm được dữ liệu KH", "Lỗi");
        }
    }
}

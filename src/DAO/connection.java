package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class connection {

    private static final String DB_URL =
            "jdbc:sqlserver://localhost;databaseName=QL_khachsan;encrypt=true;trustServerCertificate=true;";
    private static final String USER_NAME = "sa";
    private static final String PASSWORD = "123456";

    private static Connection conn = null;

    // Lấy connection (chuẩn cho mọi DAO)
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                conn = DriverManager.getConnection(DB_URL, USER_NAME, PASSWORD);
                System.out.println("Kết nối CSDL thành công!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    // SELECT
    public static ResultSet getData(String sql) {
        try {
            Statement stm = getConnection().createStatement();
            return stm.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // INSERT, UPDATE, DELETE
    public static int executeUpdate(String sql) {
        try {
            Statement stm = getConnection().createStatement();
            return stm.executeUpdate(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}

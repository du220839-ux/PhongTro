package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class connection {

    private static final Logger LOGGER = Logger.getLogger(connection.class.getName());

    private static final String DB_URL = getConfig(
        "QLPT_DB_URL",
        "qlpt.db.url",
        "jdbc:sqlserver://localhost;databaseName=QL_NhaTro;encrypt=true;trustServerCertificate=true;"
    );
    private static final String USER_NAME = getConfig("QLPT_DB_USER", "qlpt.db.user", "sa");
    private static final String PASSWORD = getConfig("QLPT_DB_PASSWORD", "qlpt.db.password", "123456");

    private static Connection conn = null;

    private static String getConfig(String envKey, String propKey, String defaultValue) {
        String value = System.getenv(envKey);
        if (value == null || value.isBlank()) {
            value = System.getProperty(propKey);
        }
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value;
    }

    // Lấy connection (chuẩn cho mọi DAO)
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                conn = DriverManager.getConnection(DB_URL, USER_NAME, PASSWORD);
                System.out.println("Kết nối CSDL thành công!");
            }
        } catch (ClassNotFoundException | SQLException e) {
            LOGGER.log(Level.SEVERE, "Không thể kết nối CSDL.");
        }
        return conn;
    }

    // SELECT
    public static ResultSet getData(String sql) {
        try {
            Statement stm = getConnection().createStatement();
            return stm.executeQuery(sql);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Lỗi truy vấn dữ liệu.");
            return null;
        }
    }

    public static ResultSet getData(String sql, Object... params) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            setParams(ps, params);
            return ps.executeQuery();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Lỗi truy vấn dữ liệu có tham số.");
            return null;
        }
    }

    // INSERT, UPDATE, DELETE
    public static int executeUpdate(String sql) {
        try {
            Statement stm = getConnection().createStatement();
            return stm.executeUpdate(sql);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Lỗi cập nhật dữ liệu.");
            return -1;
        }
    }

    public static int executeUpdate(String sql, Object... params) {
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            setParams(ps, params);
            return ps.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Lỗi cập nhật dữ liệu có tham số.");
            return -1;
        }
    }

    private static void setParams(PreparedStatement ps, Object... params) throws SQLException {
        if (params == null) {
            return;
        }
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}

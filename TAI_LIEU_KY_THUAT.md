# TÀI LIỆU KỸ THUẬT - HỆ THỐNG QUẢN LÝ NHÀ TRỌ

## 📐 KIẾN TRÚC PHẦN MỀM CHI TIẾT

### 1. MVC Pattern Implementation

#### **Model Layer (DAO + DTO)**

**DTO (Data Transfer Object):**
```java
// DTO_phong.java - Đại diện cho entity Phong
public class DTO_phong {
    private int maPhong;
    private String tenPhong;
    private double gia;
    private String trangthai;
    private int maKH;
    
    // Getters & Setters
    // Constructor
}
```

**DAO (Data Access Object):**
```java
// DAO_phong.java - Thao tác CRUD với database
public class DAO_phong {
    // Create
    public boolean insert(DTO_phong p) { /* SQL INSERT */ }
    
    // Read
    public static DTO_phong getById(int id) { /* SQL SELECT */ }
    public ArrayList<DTO_phong> getAll() { /* SQL SELECT */ }
    
    // Update
    public boolean update(DTO_phong p) { /* SQL UPDATE */ }
    
    // Delete
    public boolean delete(int id) { /* SQL DELETE */ }
}
```

**Database Connection:**
```java
// connection.java
public class connection {
    private static final String URL = 
        "jdbc:sqlserver://localhost:1433;databaseName=QuanLyNhaTro";
    private static final String USER = "sa";
    private static final String PASSWORD = "your_password";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```

#### **Controller Layer (BLL)**

```java
// BLL_phong.java - Business logic
public class BLL_phong {
    private DAO_phong dao = new DAO_phong();
    
    // Business validation before DB operation
    public boolean themPhong(DTO_phong p) {
        // Validate
        if (p.getTenPhong() == null || p.getTenPhong().isEmpty()) {
            return false;
        }
        if (p.getGia() <= 0) {
            return false;
        }
        
        // Call DAO
        return dao.insert(p);
    }
    
    // Business logic for room status
    public ArrayList<DTO_phong> getPhongTrong() {
        return dao.getAll().stream()
            .filter(p -> "Trống".equals(p.getTrangthai()))
            .collect(Collectors.toList());
    }
}
```

#### **View Layer (GUI)**

```java
// GUI_phong.java - Presentation
public class GUI_phong extends JPanel {
    private BLL_phong bll = new BLL_phong();
    private JTable table;
    private DefaultTableModel model;
    
    private void loadTable() {
        model.setRowCount(0);
        for (DTO_phong p : bll.getAll()) {
            model.addRow(new Object[]{
                p.getMaPhong(),
                p.getTenPhong(),
                p.getGia(),
                p.getTrangthai()
            });
        }
    }
    
    private void themPhong() {
        DTO_phong p = new DTO_phong();
        // Get data from form
        p.setTenPhong(txtTen.getText());
        p.setGia(Double.parseDouble(txtGia.getText()));
        
        // Call BLL
        if (bll.themPhong(p)) {
            JOptionPane.showMessageDialog(this, "Thêm thành công!");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm thất bại!");
        }
    }
}
```

---

## 🗄️ DATABASE SCHEMA DETAILS

### ERD (Entity Relationship Diagram)

```
┌─────────────────┐
│     Users       │
├─────────────────┤
│ MaUser (PK)     │
│ TenDangNhap     │
│ MatKhau         │
│ HoVaTen         │
│ Role            │
│ MaKH (FK)       │
└─────────────────┘
         │
         │ 1:1
         ▼
┌─────────────────┐       ┌─────────────────┐
│   KhachHang     │       │     Phong       │
├─────────────────┤       ├─────────────────┤
│ MaKH (PK)       │       │ MaPhong (PK)    │
│ HoTen           │       │ TenPhong        │
│ CMND            │       │ Gia             │
│ SDT             │       │ TrangThai       │
│ DiaChi          │       │ MaKH (FK)       │
└─────────────────┘       └─────────────────┘
         │                         │
         │                         │
         │ 1:N                     │ 1:1
         ▼                         │
┌─────────────────┐                │
│    HopDong      │◄───────────────┘
├─────────────────┤
│ MaHopDong (PK)  │
│ MaPhong (FK)    │
│ MaKH (FK)       │
│ NgayBatDau      │
│ NgayKetThuc     │
│ GiaThue         │
│ TienCoc         │
└─────────────────┘
         │
         │ 1:N
         ▼
┌─────────────────┐       ┌──────────────────────┐
│    HoaDon       │       │  ChiSoDienNuoc      │
├─────────────────┤       ├──────────────────────┤
│ MaHoaDon (PK)   │       │ MaCS (PK)           │
│ MaHopDong (FK)  │       │ MaPhong (FK)        │
│ Thang           │       │ Thang               │
│ Nam             │       │ Nam                 │
│ TienPhong       │       │ ChiSoDienCu         │
│ TienDien        │       │ ChiSoDienMoi        │
│ TienNuoc        │       │ ChiSoNuocCu         │
│ Internet        │       │ ChiSoNuocMoi        │
│ Rac             │       │ DonGiaDien          │
│ TongTien        │       │ DonGiaNuoc          │
│ TrangThai       │       └──────────────────────┘
└─────────────────┘
         │
         │ 1:N
         ▼
┌─────────────────┐
│    BienLai      │
├─────────────────┤
│ MaBienLai (PK)  │
│ MaHoaDon (FK)   │
│ TenKhachHang    │
│ TenPhong        │
│ TongTien        │
│ NguoiThu        │
│ NgayThu         │
└─────────────────┘
```

### SQL Table Definitions

```sql
-- Users Table
CREATE TABLE Users (
    MaUser INT IDENTITY(1,1) PRIMARY KEY,
    TenDangNhap NVARCHAR(50) UNIQUE NOT NULL,
    MatKhau NVARCHAR(255) NOT NULL,
    HoVaTen NVARCHAR(100),
    Role NVARCHAR(20) DEFAULT 'user',
    SDT NVARCHAR(15),
    Email NVARCHAR(100),
    MaKH INT,
    BatBuocDoiMatKhau BIT DEFAULT 1,
    TrangThai BIT DEFAULT 1,
    NgayTao DATETIME DEFAULT GETDATE()
);

-- KhachHang Table
CREATE TABLE KhachHang (
    MaKH INT IDENTITY(1,1) PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    CMND NVARCHAR(20) UNIQUE,
    SDT NVARCHAR(15),
    DiaChi NVARCHAR(200),
    NgaySinh DATE,
    GioiTinh NVARCHAR(10),
    Email NVARCHAR(100),
    NgayTao DATETIME DEFAULT GETDATE()
);

-- Phong Table
CREATE TABLE Phong (
    MaPhong INT IDENTITY(1,1) PRIMARY KEY,
    TenPhong NVARCHAR(50) NOT NULL,
    DienTich DECIMAL(5,2),
    Gia DECIMAL(18,2) NOT NULL,
    TrangThai NVARCHAR(20) DEFAULT N'Trống',
    MaKH INT,
    MoTa NVARCHAR(500),
    FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH)
);

-- HopDong Table
CREATE TABLE HopDong (
    MaHopDong INT IDENTITY(1,1) PRIMARY KEY,
    MaPhong INT NOT NULL,
    MaKH INT NOT NULL,
    NgayBatDau DATE NOT NULL,
    NgayKetThuc DATE NOT NULL,
    GiaThue DECIMAL(18,2) NOT NULL,
    TienCoc DECIMAL(18,2),
    DieuKhoan NVARCHAR(1000),
    TrangThai NVARCHAR(20) DEFAULT N'Đang hiệu lực',
    NgayTao DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (MaPhong) REFERENCES Phong(MaPhong),
    FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH)
);

-- ChiSoDienNuoc Table
CREATE TABLE ChiSoDienNuoc (
    MaCS INT IDENTITY(1,1) PRIMARY KEY,
    MaPhong INT NOT NULL,
    Thang INT NOT NULL,
    Nam INT NOT NULL,
    ChiSoDienCu INT DEFAULT 0,
    ChiSoDienMoi INT NOT NULL,
    ChiSoNuocCu INT DEFAULT 0,
    ChiSoNuocMoi INT NOT NULL,
    DonGiaDien DECIMAL(18,2) DEFAULT 3500,
    DonGiaNuoc DECIMAL(18,2) DEFAULT 20000,
    NgayGhi DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (MaPhong) REFERENCES Phong(MaPhong),
    CONSTRAINT UQ_Phong_Thang UNIQUE (MaPhong, Thang, Nam)
);

-- HoaDon Table
CREATE TABLE HoaDon (
    MaHoaDon INT IDENTITY(1,1) PRIMARY KEY,
    MaHopDong INT NOT NULL,
    Thang INT NOT NULL,
    Nam INT NOT NULL,
    TienPhong DECIMAL(18,2) NOT NULL,
    TienDien DECIMAL(18,2) DEFAULT 0,
    TienNuoc DECIMAL(18,2) DEFAULT 0,
    Internet DECIMAL(18,2) DEFAULT 0,
    Rac DECIMAL(18,2) DEFAULT 0,
    TongTien DECIMAL(18,2) NOT NULL,
    TrangThai NVARCHAR(50) DEFAULT N'Chưa thanh toán',
    NgayLap DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (MaHopDong) REFERENCES HopDong(MaHopDong)
);

-- BienLai Table
CREATE TABLE BienLai (
    MaBienLai INT IDENTITY(1,1) PRIMARY KEY,
    MaHoaDon INT NOT NULL,
    TenKhachHang NVARCHAR(200),
    TenPhong NVARCHAR(200),
    TongTien DECIMAL(18,2),
    NguoiThu NVARCHAR(100),
    NgayThu DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (MaHoaDon) REFERENCES HoaDon(MaHoaDon)
);
```

### Stored Procedures

```sql
-- sp_ThuTienHoaDon: Mark invoice paid and create receipt
CREATE PROCEDURE sp_ThuTienHoaDon
    @MaHoaDon INT,
    @NguoiThu NVARCHAR(100)
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRANSACTION;
    
    BEGIN TRY
        -- Update invoice status
        UPDATE HoaDon 
        SET TrangThai = N'Đã thanh toán'
        WHERE MaHoaDon = @MaHoaDon;
        
        -- Get invoice details
        DECLARE @TenKH NVARCHAR(200), @TenPhong NVARCHAR(200), @TongTien DECIMAL(18,2);
        
        SELECT 
            @TenKH = kh.HoTen,
            @TenPhong = p.TenPhong,
            @TongTien = hd.TongTien
        FROM HoaDon hd
        JOIN HopDong hdong ON hd.MaHopDong = hdong.MaHopDong
        JOIN KhachHang kh ON hdong.MaKH = kh.MaKH
        JOIN Phong p ON hdong.MaPhong = p.MaPhong
        WHERE hd.MaHoaDon = @MaHoaDon;
        
        -- Insert receipt
        INSERT INTO BienLai (MaHoaDon, TenKhachHang, TenPhong, TongTien, NguoiThu)
        VALUES (@MaHoaDon, @TenKH, @TenPhong, @TongTien, @NguoiThu);
        
        COMMIT TRANSACTION;
        SELECT 1 AS Result; -- Success
    END TRY
    BEGIN CATCH
        ROLLBACK TRANSACTION;
        SELECT 0 AS Result; -- Failure
    END CATCH
END
GO

-- sp_LayBienLai: Get receipt by invoice ID
CREATE PROCEDURE sp_LayBienLai
    @MaHoaDon INT
AS
BEGIN
    SELECT TOP 1
        bl.MaHoaDon,
        bl.TenKhachHang,
        bl.TenPhong,
        bl.TongTien,
        bl.NguoiThu,
        bl.NgayThu
    FROM BienLai bl
    WHERE bl.MaHoaDon = @MaHoaDon
    ORDER BY bl.NgayThu DESC, bl.MaBienLai DESC;
END
GO

-- sp_ThongKePhong: Statistics for rooms
CREATE PROCEDURE sp_ThongKePhong
AS
BEGIN
    SELECT 
        COUNT(*) AS TongPhong,
        SUM(CASE WHEN TrangThai = N'Trống' THEN 1 ELSE 0 END) AS PhongTrong,
        SUM(CASE WHEN TrangThai = N'Đang thuê' THEN 1 ELSE 0 END) AS PhongDaThue,
        SUM(CASE WHEN TrangThai = N'Bảo trì' THEN 1 ELSE 0 END) AS PhongBaoTri
    FROM Phong;
END
GO

-- sp_ThongKeThuNhap: Revenue statistics
CREATE PROCEDURE sp_ThongKeThuNhap
    @Thang INT,
    @Nam INT
AS
BEGIN
    SELECT 
        SUM(CASE WHEN TrangThai = N'Đã thanh toán' THEN TongTien ELSE 0 END) AS DoanhThu,
        SUM(CASE WHEN TrangThai = N'Chưa thanh toán' THEN TongTien ELSE 0 END) AS CongNo,
        COUNT(*) AS TongHoaDon,
        COUNT(CASE WHEN TrangThai = N'Đã thanh toán' THEN 1 END) AS HoaDonDaThu
    FROM HoaDon
    WHERE Thang = @Thang AND Nam = @Nam;
END
GO
```

---

## 🎨 UI THEME SYSTEM

### UITheme.java - Material Design Implementation

```java
package util;

import java.awt.*;
import javax.swing.*;

public class UITheme {
    // ===== COLOR PALETTE =====
    public static final Color PRIMARY = new Color(66, 133, 244);      // #4285F4
    public static final Color SECONDARY = new Color(156, 39, 176);    // #9C27B0
    public static final Color SUCCESS = new Color(40, 167, 69);       // #28A745
    public static final Color DANGER = new Color(220, 53, 69);        // #DC3545
    public static final Color WARNING = new Color(255, 193, 7);       // #FFC107
    public static final Color INFO = new Color(23, 162, 184);         // #17A2B8
    
    public static final Color BACKGROUND = new Color(245, 246, 250);  // #F5F6FA
    public static final Color SIDEBAR_BG = new Color(44, 62, 80);     // #2C3E50
    public static final Color CARD_BG = Color.WHITE;                  // #FFFFFF
    
    public static final Color TEXT_PRIMARY = new Color(33, 37, 41);   // #212529
    public static final Color TEXT_SECONDARY = new Color(108, 117, 125); // #6C757D
    public static final Color BORDER = new Color(222, 226, 230);      // #DEE2E6
    
    // ===== TYPOGRAPHY =====
    private static final String FONT_FAMILY = "Segoe UI";
    
    public static Font headingFont() {
        return new Font(FONT_FAMILY, Font.BOLD, 22);
    }
    
    public static Font titleFont() {
        return new Font(FONT_FAMILY, Font.BOLD, 20);
    }
    
    public static Font subtitleFont() {
        return new Font(FONT_FAMILY, Font.BOLD, 16);
    }
    
    public static Font bodyFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, 14);
    }
    
    public static Font captionFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, 12);
    }
    
    // ===== SPACING =====
    public static final int SPACING_XS = 4;
    public static final int SPACING_SM = 8;
    public static final int SPACING_MD = 16;
    public static final int SPACING_LG = 24;
    public static final int SPACING_XL = 32;
    
    // ===== COMPONENT STYLING =====
    public static void applyTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, PRIMARY);
        addButtonHoverEffect(btn, PRIMARY);
        return btn;
    }
    
    public static void styleButton(JButton btn, Color bgColor) {
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(bodyFont());
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
    
    public static void addButtonHoverEffect(JButton btn, Color baseColor) {
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(baseColor.darker());
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(baseColor);
            }
        });
    }
    
    public static void styleTable(JTable table) {
        table.setFont(bodyFont());
        table.setRowHeight(35);
        table.setGridColor(BORDER);
        table.setSelectionBackground(PRIMARY.brighter());
        table.setSelectionForeground(Color.WHITE);
        
        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setBackground(PRIMARY);
        header.setForeground(Color.WHITE);
        header.setFont(subtitleFont());
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
    }
}
```

### UIComponents.java - Reusable Components

```java
package util;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class UIComponents {
    
    // ===== CARD COMPONENT =====
    public static JPanel createCard(String title, JComponent content) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UITheme.CARD_BG);
        card.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        if (title != null) {
            JLabel lblTitle = new JLabel(title);
            lblTitle.setFont(UITheme.headingFont());
            lblTitle.setForeground(UITheme.TEXT_PRIMARY);
            lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
            card.add(lblTitle, BorderLayout.NORTH);
        }
        
        card.add(content, BorderLayout.CENTER);
        return card;
    }
    
    // ===== TEXT FIELD =====
    public static JTextField createTextField(String placeholder) {
        JTextField txt = new JTextField();
        txt.setFont(UITheme.bodyFont());
        txt.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        txt.setPreferredSize(new Dimension(300, 45));
        return txt;
    }
    
    // ===== PASSWORD FIELD =====
    public static JPasswordField createPasswordField() {
        JPasswordField pwd = new JPasswordField();
        pwd.setFont(UITheme.bodyFont());
        pwd.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        pwd.setPreferredSize(new Dimension(300, 45));
        return pwd;
    }
    
    // ===== ROUNDED BORDER =====
    public static class RoundedBorder extends AbstractBorder {
        private Color color;
        private int radius;
        
        public RoundedBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius/2, radius/2, radius/2, radius/2);
        }
    }
}
```

---

## 🔧 UTILITY CLASSES

### CurrencyUtil.java - Format tiền tệ

```java
package util;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyUtil {
    private static final NumberFormat vnFormat = 
        NumberFormat.getInstance(new Locale("vi", "VN"));
    
    public static String formatVND(double amount) {
        return vnFormat.format(amount) + " VNĐ";
    }
    
    public static double parseVND(String formatted) {
        try {
            String cleaned = formatted.replace(" VNĐ", "")
                                     .replace(",", "")
                                     .replace(".", "");
            return Double.parseDouble(cleaned);
        } catch (Exception e) {
            return 0;
        }
    }
}
```

---

## 🔒 SECURITY BEST PRACTICES

### Password Hashing (Recommended)

```java
import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    // Hash password
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }
    
    // Verify password
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
```

### SQL Injection Prevention

```java
// ❌ BAD - Vulnerable to SQL injection
String sql = "SELECT * FROM Users WHERE TenDangNhap = '" + username + "'";

// ✅ GOOD - Use PreparedStatement
String sql = "SELECT * FROM Users WHERE TenDangNhap = ?";
PreparedStatement pst = conn.prepareStatement(sql);
pst.setString(1, username);
ResultSet rs = pst.executeQuery();
```

### Input Validation

```java
public class ValidationUtil {
    public static boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(regex);
    }
    
    public static boolean isValidPhone(String phone) {
        String regex = "^0\\d{9,10}$";
        return phone.matches(regex);
    }
    
    public static boolean isValidCMND(String cmnd) {
        String regex = "^\\d{9}|\\d{12}$";
        return cmnd.matches(regex);
    }
}
```

---

## ⚡ PERFORMANCE OPTIMIZATION

### Connection Pooling (Recommended for production)

```java
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionPool {
    private static HikariDataSource dataSource;
    
    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:sqlserver://localhost:1433;databaseName=QuanLyNhaTro");
        config.setUsername("sa");
        config.setPassword("your_password");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        
        dataSource = new HikariDataSource(config);
    }
    
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
```

### Lazy Loading cho JTable

```java
// Load data in background thread
SwingWorker<ArrayList<DTO_phong>, Void> worker = new SwingWorker<>() {
    @Override
    protected ArrayList<DTO_phong> doInBackground() {
        return bll.getAll(); // Load from database
    }
    
    @Override
    protected void done() {
        try {
            ArrayList<DTO_phong> data = get();
            updateTable(data); // Update UI
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
};
worker.execute();
```

---

## 🧪 UNIT TESTING (Recommended)

### JUnit Test Example

```java
import org.junit.Test;
import static org.junit.Assert.*;

public class BLL_phongTest {
    private BLL_phong bll = new BLL_phong();
    
    @Test
    public void testThemPhong_ValidData() {
        DTO_phong p = new DTO_phong();
        p.setTenPhong("P101");
        p.setGia(2000000);
        p.setTrangthai("Trống");
        
        boolean result = bll.themPhong(p);
        assertTrue("Should add room successfully", result);
    }
    
    @Test
    public void testThemPhong_InvalidPrice() {
        DTO_phong p = new DTO_phong();
        p.setTenPhong("P101");
        p.setGia(-1000); // Invalid price
        
        boolean result = bll.themPhong(p);
        assertFalse("Should fail with negative price", result);
    }
}
```

---

## 📦 DEPLOYMENT

### Build JAR File

```bash
# Using command line
jar cvfm QuanLyPhongTro.jar MANIFEST.MF -C build/classes .

# MANIFEST.MF content:
Manifest-Version: 1.0
Main-Class: GUI.App
Class-Path: lib/mssql-jdbc-12.2.0.jre11.jar
```

### Windows Installer (Launch4j + Inno Setup)

```ini
; Inno Setup Script
[Setup]
AppName=Quản Lý Nhà Trọ
AppVersion=2.0
DefaultDirName={pf}\QuanLyPhongTro
DefaultGroupName=QuanLyPhongTro

[Files]
Source: "QuanLyPhongTro.exe"; DestDir: "{app}"
Source: "lib\*"; DestDir: "{app}\lib"

[Icons]
Name: "{group}\Quản Lý Nhà Trọ"; Filename: "{app}\QuanLyPhongTro.exe"
```

---

## 📚 API DOCUMENTATION

### Key Classes Reference

#### DTO_user
```java
public class DTO_user {
    - int maUser
    - String tendangnhap
    - String mk
    - String hovaten
    - String role
    - int maKH
    - boolean batBuocDoiMatKhau
    
    + Getters/Setters
}
```

#### BLL_dangnhap
```java
public class BLL_dangnhap {
    + static DTO_user userLogin
    + static boolean Ktra_DN(DTO_user user)
    + static boolean DoiMK(String old, String new, String confirm)
}
```

#### DAO_phong
```java
public class DAO_phong {
    + boolean insert(DTO_phong p)
    + static DTO_phong getById(int id)
    + ArrayList<DTO_phong> getAll()
    + boolean update(DTO_phong p)
    + boolean delete(int id)
}
```

---

**Tài liệu này cung cấp chi tiết kỹ thuật cho developers và reviewers**

*Phiên bản: 2.0 | Cập nhật: Tháng 3, 2026*

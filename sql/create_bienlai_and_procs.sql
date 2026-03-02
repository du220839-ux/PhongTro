-- Create BienLai table and stored procedures for receipt persistence
-- Run this script on your SQL Server database used by the application.

IF OBJECT_ID('dbo.BienLai', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.BienLai (
        MaBienLai INT IDENTITY(1,1) PRIMARY KEY,
        MaHoaDon INT NOT NULL,
        TenKhachHang NVARCHAR(200) NULL,
        TenPhong NVARCHAR(200) NULL,
        TongTien DECIMAL(18,2) NULL,
        NguoiThu NVARCHAR(100) NULL,
        NgayThu DATETIME DEFAULT GETDATE()
    );
END
GO

-- Stored procedure: return a receipt by MaHoaDon
IF OBJECT_ID('dbo.sp_LayBienLai', 'P') IS NOT NULL
    DROP PROCEDURE dbo.sp_LayBienLai;
GO
CREATE PROCEDURE dbo.sp_LayBienLai
    @MaHoaDon INT
AS
BEGIN
    SET NOCOUNT ON;
    SELECT TOP 1
        bl.MaHoaDon,
        bl.TenKhachHang,
        bl.TenPhong,
        bl.TongTien,
        bl.NguoiThu,
        bl.NgayThu
    FROM dbo.BienLai bl
    WHERE bl.MaHoaDon = @MaHoaDon
    ORDER BY bl.NgayThu DESC, bl.MaBienLai DESC;
END
GO

-- Stored procedure: mark invoice paid and insert receipt
IF OBJECT_ID('dbo.sp_ThuTienHoaDon', 'P') IS NOT NULL
    DROP PROCEDURE dbo.sp_ThuTienHoaDon;
GO
CREATE PROCEDURE dbo.sp_ThuTienHoaDon
    @MaHoaDon INT,
    @NguoiThu NVARCHAR(100)
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRANSACTION;
    BEGIN TRY
        UPDATE HoaDon
        SET TrangThai = N'N\'Đã thanh toán\''
        WHERE MaHoaDon = @MaHoaDon;

        INSERT INTO BienLai (MaHoaDon, TenKhachHang, TenPhong, TongTien, NguoiThu, NgayThu)
        SELECT hd.MaHoaDon, kh.tenKH, p.TenPhong, hd.TongTien, @NguoiThu, GETDATE()
        FROM HoaDon hd
        LEFT JOIN HopDong h ON hd.MaHopDong = h.MaHopDong
        LEFT JOIN KH kh ON h.MaKH = kh.MaKH
        LEFT JOIN Phong p ON h.MaPhong = p.MaPhong
        WHERE hd.MaHoaDon = @MaHoaDon;

        COMMIT TRANSACTION;
    END TRY
    BEGIN CATCH
        ROLLBACK TRANSACTION;
        THROW;
    END CATCH
END
GO

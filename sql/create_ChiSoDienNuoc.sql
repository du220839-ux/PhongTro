-- Script tạo bảng ChỉSốDienNuoc để lưu số chỉ cũ/mới
-- Chạy script này trên SQL Server database

IF OBJECT_ID('dbo.ChiSoDienNuoc', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.ChiSoDienNuoc (
        MaChiSo INT IDENTITY(1,1) PRIMARY KEY,
        MaHopDong INT NOT NULL,
        Thang INT NOT NULL,           -- Tháng (1-12)
        Nam INT NOT NULL,              -- Năm
        ChiSoTruocDoDien DECIMAL(10,2) DEFAULT 0,  -- Số chỉ cũ điện (tháng trước)
        ChiSoHienTaiDien DECIMAL(10,2) DEFAULT 0,  -- Số chỉ mới điện (tháng này)
        ChiSoTruocDoNuoc DECIMAL(10,2) DEFAULT 0,  -- Số chỉ cũ nước (tháng trước)
        ChiSoHienTaiNuoc DECIMAL(10,2) DEFAULT 0,  -- Số chỉ mới nước (tháng này)
        NgayGhi DATETIME DEFAULT GETDATE(),        -- Ngày ghi nhận
        
        CONSTRAINT FK_ChiSo_HopDong FOREIGN KEY (MaHopDong) 
            REFERENCES HopDong(MaHopDong) ON DELETE CASCADE,
        CONSTRAINT UQ_ChiSo_Unique UNIQUE (MaHopDong, Thang, Nam)
    );
    
    CREATE INDEX IX_ChiSo_HopDong ON ChiSoDienNuoc(MaHopDong);
    CREATE INDEX IX_ChiSo_ThangNam ON ChiSoDienNuoc(Thang, Nam);
    
    PRINT 'Bảng ChiSoDienNuoc đã được tạo thành công!';
END
ELSE
BEGIN
    PRINT 'Bảng ChiSoDienNuoc đã tồn tại!';
END
GO

-- Cập nhật bảng HoaDon để thêm cột MaChiSo (nếu chưa có)
IF NOT EXISTS (SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'HoaDon' AND COLUMN_NAME = 'MaChiSo')
BEGIN
    ALTER TABLE HoaDon
    ADD MaChiSo INT NULL;
    
    ALTER TABLE HoaDon
    ADD CONSTRAINT FK_HoaDon_ChiSo FOREIGN KEY (MaChiSo)
        REFERENCES ChiSoDienNuoc(MaChiSo) ON DELETE SET NULL;
    
    PRINT 'Cột MaChiSo đã được thêm vào bảng HoaDon!';
END
ELSE
BEGIN
    PRINT 'Cột MaChiSo đã tồn tại trong bảng HoaDon!';
END
GO

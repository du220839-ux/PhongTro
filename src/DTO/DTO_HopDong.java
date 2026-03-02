package DTO;

import java.sql.Date;

public class DTO_HopDong {

    private int maHopDong;
    private int maKH;
    private int maPhong;
    private int maNV;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private double tienCoc;
    private double giaThue;
    private String tenKH;
    private String tenPhong;
    private String trangThai;


    public DTO_HopDong() {
    }

    public DTO_HopDong(int maHopDong, int maKH, int maPhong, int maNV,
                        Date ngayBatDau, Date ngayKetThuc,
                        double tienCoc, double giaThue) {
        this.maHopDong = maHopDong;
        this.maKH = maKH;
        this.maPhong = maPhong;
        this.maNV = maNV;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.tienCoc = tienCoc;
        this.giaThue = giaThue;
    }

    public int getMaHopDong() {
        return maHopDong;
    }

    public void setMaHopDong(int maHopDong) {
        this.maHopDong = maHopDong;
    }

    public int getMaKH() {
        return maKH;
    }

    public void setMaKH(int maKH) {
        this.maKH = maKH;
    }

    public int getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(int maPhong) {
        this.maPhong = maPhong;
    }

    public int getMaNV() {
        return maNV;
    }

    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    public Date getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Date ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Date getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Date ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public double getTienCoc() {
        return tienCoc;
    }

    public void setTienCoc(double tienCoc) {
        this.tienCoc = tienCoc;
    }

    public double getGiaThue() {
        return giaThue;
    }

    public void setGiaThue(double giaThue) {
        this.giaThue = giaThue;
    }
      public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
   @Override
    public String toString() {
        return "HĐ #" + maHopDong + " | Phòng " + maPhong;
    }




}

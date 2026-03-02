package DTO;

public class DTO_HoaDon {
    private int maHoaDon;
    private int maHopDong;
    private int maChiSo;           // FK: Mã chỉ số điện nước
    private int thang;
    private int nam;
    private double tienPhong;
    private double tienDien;
    private double tienNuoc;
    private double tienInternet;
    private double phiRac;
    private double tongTien;
    private String trangThai;

    // GETTERS & SETTERS
    public int getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(int maHoaDon) { this.maHoaDon = maHoaDon; }

    public int getMaHopDong() { return maHopDong; }
    public void setMaHopDong(int maHopDong) { this.maHopDong = maHopDong; }

    public int getMaChiSo() { return maChiSo; }
    public void setMaChiSo(int maChiSo) { this.maChiSo = maChiSo; }

    public int getThang() { return thang; }
    public void setThang(int thang) { this.thang = thang; }

    public int getNam() { return nam; }
    public void setNam(int nam) { this.nam = nam; }

    public double getTienPhong() { return tienPhong; }
    public void setTienPhong(double tienPhong) { this.tienPhong = tienPhong; }

    public double getTienDien() { return tienDien; }
    public void setTienDien(double tienDien) { this.tienDien = tienDien; }

    public double getTienNuoc() { return tienNuoc; }
    public void setTienNuoc(double tienNuoc) { this.tienNuoc = tienNuoc; }

    public double getTienInternet() { return tienInternet; }
    public void setTienInternet(double tienInternet) { this.tienInternet = tienInternet; }

    public double getPhiRac() { return phiRac; }
    public void setPhiRac(double phiRac) { this.phiRac = phiRac; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}

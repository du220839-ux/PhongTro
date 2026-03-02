package DTO;

import java.sql.Date;

/**
 * DTO lưu số chỉ điện nước theo tháng
 * Ghi lại số chỉ cũ và số chỉ mới mỗi tháng
 */
public class DTO_ChiSoDienNuoc {

    private int maChiSo;           // Mã chỉ số (PK)
    private int maHopDong;         // Mã hợp đồng (FK)
    private int thang;             // Tháng
    private int nam;               // Năm
    private double chiSoHienTaiDien;    // Số chỉ hiện tại điện (số mới)
    private double chiSoHienTaiNuoc;    // Số chỉ hiện tại nước (số mới)
    private double chiSoTruocDoDien;    // Số chỉ tháng trước điện (số cũ)
    private double chiSoTruocDoNuoc;    // Số chỉ tháng trước nước (số cũ)
    private Date ngayGhi;              // Ngày ghi nhận

    // ===== Constructor =====
    public DTO_ChiSoDienNuoc() {
    }

    public DTO_ChiSoDienNuoc(int maHopDong, int thang, int nam,
                             double chiSoHienTaiDien, double chiSoHienTaiNuoc,
                             double chiSoTruocDoDien, double chiSoTruocDoNuoc) {
        this.maHopDong = maHopDong;
        this.thang = thang;
        this.nam = nam;
        this.chiSoHienTaiDien = chiSoHienTaiDien;
        this.chiSoHienTaiNuoc = chiSoHienTaiNuoc;
        this.chiSoTruocDoDien = chiSoTruocDoDien;
        this.chiSoTruocDoNuoc = chiSoTruocDoNuoc;
    }

    // ===== Getter & Setter =====
    public int getMaChiSo() {
        return maChiSo;
    }

    public void setMaChiSo(int maChiSo) {
        this.maChiSo = maChiSo;
    }

    public int getMaHopDong() {
        return maHopDong;
    }

    public void setMaHopDong(int maHopDong) {
        this.maHopDong = maHopDong;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public double getChiSoHienTaiDien() {
        return chiSoHienTaiDien;
    }

    public void setChiSoHienTaiDien(double chiSoHienTaiDien) {
        this.chiSoHienTaiDien = chiSoHienTaiDien;
    }

    public double getChiSoHienTaiNuoc() {
        return chiSoHienTaiNuoc;
    }

    public void setChiSoHienTaiNuoc(double chiSoHienTaiNuoc) {
        this.chiSoHienTaiNuoc = chiSoHienTaiNuoc;
    }

    public double getChiSoTruocDoDien() {
        return chiSoTruocDoDien;
    }

    public void setChiSoTruocDoDien(double chiSoTruocDoDien) {
        this.chiSoTruocDoDien = chiSoTruocDoDien;
    }

    public double getChiSoTruocDoNuoc() {
        return chiSoTruocDoNuoc;
    }

    public void setChiSoTruocDoNuoc(double chiSoTruocDoNuoc) {
        this.chiSoTruocDoNuoc = chiSoTruocDoNuoc;
    }

    public Date getNgayGhi() {
        return ngayGhi;
    }

    public void setNgayGhi(Date ngayGhi) {
        this.ngayGhi = ngayGhi;
    }

    // ===== Tính toán lượng tiêu thụ =====
    public double getLuongDienTieuThu() {
        return chiSoHienTaiDien - chiSoTruocDoDien;
    }

    public double getLuongNuocTieuThu() {
        return chiSoHienTaiNuoc - chiSoTruocDoNuoc;
    }

    @Override
    public String toString() {
        return "ChỉSố T" + thang + "/" + nam + 
               " | Điện: " + (chiSoHienTaiDien - chiSoTruocDoDien) + 
               " | Nước: " + (chiSoHienTaiNuoc - chiSoTruocDoNuoc);
    }
}

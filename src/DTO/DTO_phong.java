package DTO;

/**
 * DTO Phòng
 * Dùng để truyền dữ liệu giữa GUI - BLL - DAO
 */
public class DTO_phong {

    private int maphong;
    private String tenPhong;
    private int dientich;
    private double gia;
    private String trangthai;
    private String ghichu;

    // ===== Constructor =====
    public DTO_phong() {
    }

    public DTO_phong(int maphong, String tenPhong, int dientich, double gia, String trangthai, String ghichu) {
        this.maphong = maphong;
        this.tenPhong = tenPhong;
        this.dientich = dientich;
        this.gia = gia;
        this.trangthai = trangthai;
        this.ghichu = ghichu;
    }

    // ===== Getter & Setter =====
    public int getMaphong() {
        return maphong;
    }

    public void setMaphong(int maphong) {
        this.maphong = maphong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public int getDientich() {
        return dientich;
    }

    public void setDientich(int dientich) {
        this.dientich = dientich;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getGhichu() {
        return ghichu;
    }

    public void setGhichu(String ghichu) {
        this.ghichu = ghichu;
    }
  
    // ===== Hỗ trợ debug / combobox =====
    @Override
    public String toString() {
        return tenPhong + " - " + trangthai;
    }
}

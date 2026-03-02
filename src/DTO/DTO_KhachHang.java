package DTO;

public class DTO_KhachHang {

    private int maKH;
    private int maloaiKH;
    private String hoTen;
    private int tuoi;
    private String gioiTinh;
    private String dienThoai;
    private String soCCCD;
    private String ghiChu;

    public DTO_KhachHang() {}

    // getter setter

    public int getMaKH() {
        return maKH;
    }

    public void setMaKH(int maKH) {
        this.maKH = maKH;
    }

    public int getMaloaiKH() {
        return maloaiKH;
    }

    public void setMaloaiKH(int maloaiKH) {
        this.maloaiKH = maloaiKH;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
    @Override
    public String toString() {
        return maKH + " - " + hoTen;
}

}

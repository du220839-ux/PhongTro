package DTO;

public class DTO_ThongKe {

    private int tongPhong;
    private int phongDangThue;
    private int phongTrong;
    private int hopDongHieuLuc;
    private double tongTienThang;

    public DTO_ThongKe() {}

    public int getTongPhong() { return tongPhong; }
    public void setTongPhong(int tongPhong) { this.tongPhong = tongPhong; }

    public int getPhongDangThue() { return phongDangThue; }
    public void setPhongDangThue(int phongDangThue) { this.phongDangThue = phongDangThue; }

    public int getPhongTrong() { return phongTrong; }
    public void setPhongTrong(int phongTrong) { this.phongTrong = phongTrong; }

    public int getHopDongHieuLuc() { return hopDongHieuLuc; }
    public void setHopDongHieuLuc(int hopDongHieuLuc) { this.hopDongHieuLuc = hopDongHieuLuc; }

    public double getTongTienThang() { return tongTienThang; }
    public void setTongTienThang(double tongTienThang) { this.tongTienThang = tongTienThang; }
}

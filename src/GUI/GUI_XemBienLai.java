package GUI;

import BLL.BLL_ThuTien;
import DTO.DTO_BienLai;
import java.awt.*;
import java.text.SimpleDateFormat;
import javax.swing.*;

public class GUI_XemBienLai extends JFrame {

    private JLabel lblMaHD;
    private JLabel lblTenKH;
    private JLabel lblTenPhong;
    private JLabel lblTongTien;
    private JLabel lblNguoiThu;
    private JLabel lblNgayThu;

    private JButton btnIn;
    private JButton btnDong;

    private BLL_ThuTien bll = new BLL_ThuTien();

    public GUI_XemBienLai(int maHoaDon) {
        setTitle("Biên Lai Thu Tiền");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadBienLai(maHoaDon);
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("BIÊN LAI THU TIỀN", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        JPanel pnlInfo = new JPanel(new GridLayout(6, 2, 8, 8));
        pnlInfo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblMaHD = new JLabel();
        lblTenKH = new JLabel();
        lblTenPhong = new JLabel();
        lblTongTien = new JLabel();
        lblNguoiThu = new JLabel();
        lblNgayThu = new JLabel();

        pnlInfo.add(new JLabel("Mã hóa đơn:"));
        pnlInfo.add(lblMaHD);

        pnlInfo.add(new JLabel("Khách hàng:"));
        pnlInfo.add(lblTenKH);

        pnlInfo.add(new JLabel("Phòng:"));
        pnlInfo.add(lblTenPhong);

        pnlInfo.add(new JLabel("Tổng tiền:"));
        pnlInfo.add(lblTongTien);

        pnlInfo.add(new JLabel("Người thu:"));
        pnlInfo.add(lblNguoiThu);

        pnlInfo.add(new JLabel("Ngày thu:"));
        pnlInfo.add(lblNgayThu);

        add(pnlInfo, BorderLayout.CENTER);

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        btnIn = new JButton("🖨 In");
        btnDong = new JButton("Đóng");

        pnlButtons.add(btnIn);
        pnlButtons.add(btnDong);

        add(pnlButtons, BorderLayout.SOUTH);

        btnDong.addActionListener(e -> dispose());
        btnIn.addActionListener(e -> inBienLai());
    }

    private void loadBienLai(int maHoaDon) {
        DTO_BienLai bl = bll.getBienLai(maHoaDon);

        if (bl == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy biên lai!");
            dispose();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        lblMaHD.setText(String.valueOf(bl.getMaHoaDon()));
        lblTenKH.setText(bl.getTenKhachHang() != null ? bl.getTenKhachHang() : "[Không có dữ liệu]");
        lblTenPhong.setText(bl.getTenPhong() != null ? bl.getTenPhong() : "[Không có dữ liệu]");
        lblTongTien.setText(String.format("%,.0f VNĐ", bl.getTongTien()));
        lblNguoiThu.setText(bl.getNguoiThu() != null ? bl.getNguoiThu() : "Admin");
        
        // Kiểm tra null trước khi format date
        if (bl.getNgayThu() != null) {
            lblNgayThu.setText(sdf.format(bl.getNgayThu()));
        } else {
            lblNgayThu.setText("[Chưa thu tiền]");
        }
    }

    // Tạm thời in ra console (sau có thể xuất PDF)
    private void inBienLai() {
        System.out.println("===== BIÊN LAI =====");
        System.out.println("Mã HĐ: " + lblMaHD.getText());
        System.out.println("Khách hàng: " + lblTenKH.getText());
        System.out.println("Phòng: " + lblTenPhong.getText());
        System.out.println("Tổng tiền: " + lblTongTien.getText());
        System.out.println("Người thu: " + lblNguoiThu.getText());
        System.out.println("Ngày thu: " + lblNgayThu.getText());

        JOptionPane.showMessageDialog(this, "Đã gửi lệnh in (console)!");
    }
}

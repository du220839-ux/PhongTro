package GUI;

import BLL.BLL_ThuTien;
import DTO.DTO_BienLai;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;

public class GUI_ThuTien extends JPanel {

    private JTextField txtMaHoaDon;
    private JTextField txtNguoiThu;
    private JTextField txtSoTien;
    private JButton btnThuTien;
    private JButton btnInBienLai;
    private JButton btnMaQR;

    private BLL_ThuTien bll = new BLL_ThuTien();

    public GUI_ThuTien() {
        initUI();
    }

    // Constructor để khởi tạo với mã hóa đơn và người thu (prefill)
    public GUI_ThuTien(int maHoaDon, String nguoiThu) {
        initUI();
        try {
            txtMaHoaDon.setText(String.valueOf(maHoaDon));
            txtMaHoaDon.setEditable(false);
            if (nguoiThu != null) txtNguoiThu.setText(nguoiThu);
            
            // Lấy số tiền từ biên lai/hóa đơn nếu có
            DTO_BienLai bl = bll.getBienLai(maHoaDon);
            if (bl != null && bl.getTongTien() > 0) {
                NumberFormat vn = NumberFormat.getInstance(new Locale("vi", "VN"));
                txtSoTien.setText(vn.format(bl.getTongTien()) + " VNĐ");
                txtSoTien.setBackground(new Color(220, 240, 220));
            } else {
                txtSoTien.setText("0 VNĐ");
            }
        } catch (Exception ex) {
            System.err.println("Lỗi khi lấy biên lai: " + ex.getMessage());
            ex.printStackTrace();
            txtSoTien.setText("0 VNĐ");
        }
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ====== TITLE ======
        JLabel lblTitle = new JLabel("THU TIỀN PHÒNG - IN BIÊN LAI", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        // ====== FORM PANEL ======
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createTitledBorder("Thông tin thu tiền"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaHoaDon = new JTextField();
        txtNguoiThu = new JTextField();
        txtSoTien = new JTextField();
        txtSoTien.setEditable(false);


        // Mã hóa đơn
        gbc.gridx = 0;
        gbc.gridy = 0;
        pnlForm.add(new JLabel("Mã hóa đơn:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        pnlForm.add(txtMaHoaDon, gbc);

        // Người thu
        gbc.gridx = 0;
        gbc.gridy = 1;
        pnlForm.add(new JLabel("Người thu:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        pnlForm.add(txtNguoiThu, gbc);

        // Số tiền (hiển thị)
        gbc.gridx = 0;
        gbc.gridy = 2;
        pnlForm.add(new JLabel("Số tiền:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        pnlForm.add(txtSoTien, gbc);

        add(pnlForm, BorderLayout.CENTER);

        // ====== BUTTON PANEL ======
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        btnThuTien = new JButton("Thu tiền");
        btnInBienLai = new JButton("In biên lai");
        btnMaQR = new JButton("📱 Mã QR thanh toán");

        pnlButtons.add(btnMaQR);
        pnlButtons.add(btnThuTien);
        pnlButtons.add(btnInBienLai);

        add(pnlButtons, BorderLayout.SOUTH);

        // ====== EVENTS ======
        btnThuTien.addActionListener(e -> thuTien());
        btnInBienLai.addActionListener(e -> inBienLai());
        btnMaQR.addActionListener(e -> hienThiMaQR());
    }

    // ================= LOGIC =================

    private void thuTien() {
        try {
            int maHoaDon = Integer.parseInt(txtMaHoaDon.getText().trim());
            String nguoiThu = txtNguoiThu.getText().trim();

            if (nguoiThu.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập người thu!");
                return;
            }

            if (bll.thuTien(maHoaDon, nguoiThu)) {
                JOptionPane.showMessageDialog(this, "✅ Thu tiền thành công!");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Thu tiền thất bại!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa đơn không hợp lệ!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
        }
    }

    private void inBienLai() {
        try {
            int maHoaDon = Integer.parseInt(txtMaHoaDon.getText().trim());

            JFrame frm = new GUI_XemBienLai(maHoaDon);
            frm.setVisible(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nhập mã hóa đơn để in biên lai!");
        }
    }
    
    private void hienThiMaQR() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "MÃ QR THANH TOÁN", true);
        dialog.setSize(600, 650);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        
        // ========== TITLE ==========
        JLabel lblTitle = new JLabel("MÃ QR THANH TOÁN - QUÉT ĐỂ CHUYỂN KHOẢN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(new Color(0, 100, 200));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        dialog.add(lblTitle, BorderLayout.NORTH);
        
        // ========== CONTENT ==========
        JPanel pnlContent = new JPanel(new BorderLayout(10, 10));
        pnlContent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Tạo mã QR từ chuỗi MA_QR_ADMIN
        // Nếu bạn muốn dùng thư viện QR code, cần add dependency
        // Tạm thời hiển thị thông tin thanh toán
        
        JPanel pnlQR = new JPanel(new BorderLayout());
        pnlQR.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 200), 2));
        pnlQR.setBackground(Color.WHITE);
        
        // Hiển thị hình ảnh hoặc thông tin QR
        JLabel lblQRInfo = new JLabel("<html>" +
                "<div align='center'>" +
                "<font size='5'>📱</font><br><br>" +
                "<b>Quét mã QR bằng ứng dụng ngân hàng</b><br><br>" +
                "<font color='green'><b>Thông tin chuyển khoản:</b></font><br>" +
                "Ngân hàng: TECHCOMBANK <br>" +
                "Tài khoản: 1899999918530010<br>" +
                "Chủ tài khoản: THACH HOANG DU<br>" +
                "Nội dung: HÓA ĐƠN " + txtMaHoaDon.getText() + "<br>" +
                "Số tiền: " + txtSoTien.getText() + "<br><br>" +
                "<font color='red'><b>KHÔNG ĐƯỢC SAO CHÉP MÃ QR</b></font>" +
                "</div>" +
                "</html>", SwingConstants.CENTER);
        lblQRInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblQRInfo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        pnlQR.add(lblQRInfo, BorderLayout.CENTER);
        pnlContent.add(pnlQR, BorderLayout.CENTER);
        
        // ========== BUTTONS ==========
        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton btnSaoChep = new JButton("📋 Sao chép nội dung");
        JButton btnDong = new JButton("Đóng");
        
        btnSaoChep.addActionListener(e -> {
            String noiDung = "Ngân hàng: MB Bank\n" +
                           "Tài khoản: 1899999918530010\n" +
                           "Chủ tài khoản: TRỌNG THU NHAM\n" +
                           "Nội dung: HÓA ĐƠN " + txtMaHoaDon.getText() + "\n" +
                           "Số tiền: " + txtSoTien.getText();
            
            try {
                java.awt.datatransfer.StringSelection ss = new java.awt.datatransfer.StringSelection(noiDung);
                java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
                JOptionPane.showMessageDialog(dialog, "✅ Đã sao chép!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Lỗi sao chép!");
            }
        });
        
        btnDong.addActionListener(e -> dialog.dispose());
        
        pnlBtn.add(btnSaoChep);
        pnlBtn.add(btnDong);
        pnlContent.add(pnlBtn, BorderLayout.SOUTH);
        
        dialog.add(pnlContent, BorderLayout.CENTER);
        dialog.setVisible(true);
    }
}

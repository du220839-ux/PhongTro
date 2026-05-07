package GUI;

import DTO.DTO_HopDong;
import DTO.DTO_KhachHang;
import DTO.DTO_phong;
import util.CurrencyUtil;
import java.awt.*;
import java.awt.event.*;
import java.awt.print.PrinterJob;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.border.*;

public class GUI_HopDongForm extends JFrame {

    private DTO_HopDong hopDong;
    private DTO_KhachHang khachHang;
    private DTO_phong phong;
    
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);

    public GUI_HopDongForm(DTO_HopDong hopDong, DTO_KhachHang khachHang, DTO_phong phong) {
        this.hopDong = hopDong;
        this.khachHang = khachHang;
        this.phong = phong;
        
        initUI();
        setTitle("HỢP ĐỒNG THUÊ PHÒNG TRỌ");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 1200);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===== TOOLBAR =====
        JPanel toolBar = createToolbarPanel();
        mainPanel.add(toolBar, BorderLayout.NORTH);

        // ===== CONTRACT CONTENT =====
        JScrollPane scrollPane = new JScrollPane(createContractPanel());
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel createToolbarPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        JButton btnPrint = createButton("🖨 In hợp đồng", new Color(46, 204, 113));
        JButton btnExport = createButton("💾 Xuất PDF", new Color(155, 89, 182));
        JButton btnClose = createButton("✕ Đóng", new Color(231, 76, 60));

        btnPrint.addActionListener(e -> printContract());
        btnExport.addActionListener(e -> exportToPDF());
        btnClose.addActionListener(e -> dispose());

        panel.add(btnPrint);
        panel.add(btnExport);
        panel.add(btnClose);

        return panel;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(brightenColor(bgColor));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    private Color brightenColor(Color color) {
        return new Color(
            Math.min(color.getRed() + 30, 255),
            Math.min(color.getGreen() + 30, 255),
            Math.min(color.getBlue() + 30, 255)
        );
    }

    private JPanel createContractPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        // Header
        panel.add(createHeaderSection());
        panel.add(Box.createVerticalStrut(20));

        // Main content
        panel.add(createMainContentSection());

        return panel;
    }

    private JPanel createHeaderSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel lblTitle = new JLabel("HỢP ĐỒNG THUÊ PHÒNG TRỌ");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(PRIMARY_COLOR);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTitle);

        panel.add(Box.createVerticalStrut(5));

        // Subtitle
        JLabel lblSubtitle = new JLabel("(Mẫu Hợp Đồng Chuẩn)");
        lblSubtitle.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblSubtitle.setForeground(TEXT_COLOR);
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblSubtitle);

        panel.add(Box.createVerticalStrut(15));

        // Contract ID
        JLabel lblContractID = new JLabel("Mã hợp đồng: " + hopDong.getMaHopDong());
        lblContractID.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblContractID.setForeground(TEXT_COLOR);
        lblContractID.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lblContractID);

        return panel;
    }

    private JPanel createMainContentSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        // Section 1: Parties
        panel.add(createSectionTitle("I. CÁC BÊN THAM GIA HỢP ĐỒNG"));
        panel.add(createPartiesSection());
        panel.add(Box.createVerticalStrut(15));

        // Section 2: Contract Details
        panel.add(createSectionTitle("II. CHI TIẾT HỢP ĐỒNG"));
        panel.add(createDetailsSection());
        panel.add(Box.createVerticalStrut(15));

        // Section 3: Rental Terms
        panel.add(createSectionTitle("III. ĐIỀU KHOẢN THANH TOÁN"));
        panel.add(createPaymentTermsSection());
        panel.add(Box.createVerticalStrut(15));

        // Section 4: Tenant Obligations
        panel.add(createSectionTitle("IV. QUYỀN VÀ NGHĨA VỤ CỦA KHÁCH THUÊ"));
        panel.add(createTenantObligationsSection());
        panel.add(Box.createVerticalStrut(15));

        // Section 5: Landlord Obligations
        panel.add(createSectionTitle("V. QUYỀN VÀ NGHĨA VỤ CỦA CHỦ PHÒNG"));
        panel.add(createLandlordObligationsSection());
        panel.add(Box.createVerticalStrut(15));

        // Section 6: Terms and Conditions
        panel.add(createSectionTitle("VI. ĐIỀU KHOẢN CHUNG"));
        panel.add(createGeneralTermsSection());
        panel.add(Box.createVerticalStrut(20));

        // Section 7: Signatures
        panel.add(createSignatureSection());

        return panel;
    }

    private JLabel createSectionTitle(String title) {
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(PRIMARY_COLOR);
        lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_COLOR));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel createPartiesSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Tenant info
        panel.add(createInfoRow("Khách người thuê:", "  "));
        panel.add(createInfoRow("  Họ và tên:", khachHang != null ? khachHang.getHoTen() : "N/A"));
        panel.add(createInfoRow("  Số CMND/CCCD:", khachHang != null ? khachHang.getSoCCCD() : "N/A"));
        panel.add(createInfoRow("  Ghi chú:", khachHang != null ? khachHang.getGhiChu() : "N/A"));
        panel.add(createInfoRow("  Số điện thoại:", khachHang != null ? khachHang.getDienThoai() : "N/A"));

        panel.add(Box.createVerticalStrut(10));

        // Landlord info
        panel.add(createInfoRow("Chủ cho thuê:", "  "));
        panel.add(createInfoRow("  Họ và tên:", "Chủ phòng trọ"));
        panel.add(createInfoRow("  Địa chỉ:", "Phòng trọ được cho thuê"));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createDetailsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        panel.add(createInfoRow("Tên phòng:", phong != null ? phong.getTenPhong() : "N/A"));
        panel.add(createInfoRow("Địa chỉ phòng:", "Địa chỉ như trên"));
        panel.add(createInfoRow("Diện tích:", phong != null ? phong.getDientich() + " m²" : "N/A"));
        panel.add(createInfoRow("Ngày bắt đầu:", sdf.format(hopDong.getNgayBatDau())));
        panel.add(createInfoRow("Ngày kết thúc:", sdf.format(hopDong.getNgayKetThuc())));
        panel.add(createInfoRow("Thời hạn hợp đồng:", calculateDuration() + " tháng"));
        panel.add(createInfoRow("Giá thuê tháng (VNĐ):", CurrencyUtil.formatVNDNumber(hopDong.getGiaThue())));
        panel.add(createInfoRow("Tiền cọc (VNĐ):", CurrencyUtil.formatVNDNumber(hopDong.getTienCoc())));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createPaymentTermsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panel.add(createBulletPoint("Tiền thuê phòng phải được thanh toán vào ngày " +
                "1 của mỗi tháng"));
        panel.add(createBulletPoint("Thanh toán được thực hiện cho chủ phòng tại địa chỉ " +
                "phòng trọ hoặc theo thỏa thuận khác"));
        panel.add(createBulletPoint("Hình thức thanh toán: Tiền mặt hoặc chuyển khoản"));
        panel.add(createBulletPoint("Phí dịch vụ (nước, điện, etc.) sẽ được tính riêng " +
                "theo chỉ số đo được hàng tháng"));
        panel.add(createBulletPoint("Tiền cọc sẽ được hoàn lại trong vòng 7 ngày " +
                "kể từ ngày trả phòng"));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createTenantObligationsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panel.add(createBulletPoint("Thanh toán tiền thuê đầy đủ và đúng hạn mỗi tháng"));
        panel.add(createBulletPoint("Chỉ sử dụng phòng cho mục đích ở ăn, không kinh doanh " +
                "hoặc gây ô nhiễm"));
        panel.add(createBulletPoint("Giữ gìn sạch sẽ, an toàn và bảo vệ tài sản phòng trọ"));
        panel.add(createBulletPoint("Không được phép sửa chữa, cải tạo phòng mà không " +
                "có sự đồng ý của chủ phòng"));
        panel.add(createBulletPoint("Chịu trách nhiệm về mọi thiệt hại gây ra ngoài " +
                "hao mòn thông thường"));
        panel.add(createBulletPoint("Không được phép cho người khác ở nhờ permanant " +
                "mà không thông báo chủ phòng"));
        panel.add(createBulletPoint("Tuân thủ nội quy chung của phòng trọ"));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createLandlordObligationsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panel.add(createBulletPoint("Cung cấp phòng trở ở trong tình trạng sạch sẽ " +
                "và an toàn"));
        panel.add(createBulletPoint("Bảo đảm các thiết bị, tiện nghi được liệt kê " +
                "hoạt động tốt"));
        panel.add(createBulletPoint("Thực hiện các sửa chữa cần thiết để duy trì " +
                "chất lượng phòng trừ hao mòn"));
        panel.add(createBulletPoint("Tôn trọng quyền riêng tư của khách thuê"));
        panel.add(createBulletPoint("Không can thiệp vào hoạt động bình thường " +
                "của khách thuê"));
        panel.add(createBulletPoint("Hoàn trả tiền cọc đầy đủ khi hợp đồng chấm dứt " +
                "nếu khách thuê không gây thiệt hại"));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createGeneralTermsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panel.add(createBulletPoint("Nếu khách thuê muốn rời đi trước hạn, phải thông báo " +
                "trước 30 ngày"));
        panel.add(createBulletPoint("Chủ phòng có quyền chấm dứt hợp đồng nếu khách thuê " +
                "vi phạm nội quy"));
        panel.add(createBulletPoint("Trong trường hợp tranh chấp, hai bên sẽ thương lượng " +
                "để giải quyết"));
        panel.add(createBulletPoint("Hợp đồng này có hiệu lực từ ngày ký kết"));
        panel.add(createBulletPoint("Hợp đồng được lập thành 2 bản, mỗi bên giữ 1 bản"));
        panel.add(createBulletPoint("Hợp đồng này được điều chỉnh theo luật pháp " +
                "Việt Nam"));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createSignatureSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String currentDate = sdf.format(new java.util.Date());

        JLabel lblDate = new JLabel("Ngày ký kết: " + currentDate);
        lblDate.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDate.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lblDate);

        panel.add(Box.createVerticalStrut(20));

        // Signature lines
        JPanel signPanel = new JPanel(new GridLayout(1, 2, 50, 0));
        signPanel.setBackground(Color.WHITE);

        signPanel.add(createSignatureLine("Khách người thuê", "(Ký tên)"));
        signPanel.add(createSignatureLine("Chủ cho thuê", "(Ký tên)"));

        panel.add(signPanel);

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createSignatureLine(String label, String action) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        JLabel lblName = new JLabel(label);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblName);

        panel.add(Box.createVerticalStrut(40));

        JLabel lblSign = new JLabel(action);
        lblSign.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblSign.setForeground(new Color(100, 100, 100));
        lblSign.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblSign);

        return panel;
    }

    private JLabel createInfoRow(String label, String value) {
        JLabel lbl = new JLabel(label + " " + value);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(TEXT_COLOR);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JLabel createBulletPoint(String text) {
        JLabel lbl = new JLabel("\u2022 " + text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_COLOR);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private int calculateDuration() {
        long diffInMillis = hopDong.getNgayKetThuc().getTime() - hopDong.getNgayBatDau().getTime();
        long diffInDays = diffInMillis / (24 * 60 * 60 * 1000);
        return (int) (diffInDays / 30);
    }

    private void printContract() {
        try {
            PrinterJob printJob = PrinterJob.getPrinterJob();
            printJob.setPrintable(new ContractPrintable(this));
            if (printJob.printDialog()) {
                printJob.print();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi in hợp đồng: " + e.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportToPDF() {
        JOptionPane.showMessageDialog(this,
                "Tính năng xuất PDF sẽ được thêm vào trong phiên bản tới.\n" +
                        "Hiện tại, vui lòng sử dụng chức năng In để lưu thành PDF.",
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
}

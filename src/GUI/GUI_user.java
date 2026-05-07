package GUI;

import BLL.BLL_HoaDon;
import BLL.BLL_KhachHang;
import BLL.BLL_dangnhap;
import BLL.BLL_phong;
import DAO.DAO_HopDongDAO;
import DAO.DAO_phong;
import DTO.DTO_HoaDon;
import DTO.DTO_HopDong;
import DTO.DTO_KhachHang;
import DTO.DTO_phong;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;
import util.CurrencyUtil;
import util.UITheme;

public class GUI_user extends JFrame {

    private final JTextArea txtPhong = new JTextArea();
    private final JTextArea txtHopDong = new JTextArea();

    private final JButton btnThanhToan = new JButton("Thanh toán");
    private final JButton btnDoiMK = new JButton("Đổi mật khẩu");
    private final JLabel lblSoTienThanhToan = new JLabel();
    private final GUI_LichSuThanhToan historyPanel;

    private JPanel contentPanel;
    public GUI_user() {
        setTitle("Trang người thuê");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        UITheme.applyTheme();
        
        // Initialize historyPanel BEFORE initUI
        historyPanel = new GUI_LichSuThanhToan(0);
        
        initUI();
        loadData();

        // wire common actions
        btnThanhToan.addActionListener(e -> openThuTienForUser());
        btnDoiMK.addActionListener(e -> moDoiMatKhau());
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(getWidth(), 56));
        topBar.setBackground(UITheme.PRIMARY);
        JLabel title = new JLabel("NGƯỜI THUÊ - TRANG QUẢN LÝ", SwingConstants.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.CENTER);
        add(topBar, BorderLayout.NORTH);

        // sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBackground(UITheme.SIDEBAR_BG);
        sidebar.setLayout(new GridLayout(10,1,0,6));

        JLabel lbl = new JLabel("Xin chào, Người thuê", SwingConstants.CENTER);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(UITheme.subtitleFont());

        JButton btnTrangChu = createMenuButton("Trang chủ");
        JButton btnThongTin = createMenuButton("Thông tin phòng");
        JButton btnHopDong = createMenuButton("Hợp đồng");
        JButton btnThuTien = createMenuButton("Thu tiền");
        JButton btnLichSu = createMenuButton("Lịch sử thanh toán");
        JButton btnDoiMKMenu = createMenuButton("Đổi mật khẩu");
        JButton btnThoat = createMenuButton("Đăng xuất");

        sidebar.add(lbl);
        sidebar.add(btnTrangChu);
        sidebar.add(btnThongTin);
        sidebar.add(btnHopDong);
        sidebar.add(btnThuTien);
        sidebar.add(btnLichSu);
        sidebar.add(btnDoiMKMenu);
        sidebar.add(btnThoat);

        add(sidebar, BorderLayout.WEST);

        // content panel
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UITheme.BACKGROUND);
        add(contentPanel, BorderLayout.CENTER);

        // default view
        btnTrangChu.addActionListener(e -> showDashboard());
        btnThongTin.addActionListener(e -> showInfo());
        btnHopDong.addActionListener(e -> showContract());
        btnThuTien.addActionListener(e -> openThuTienForUser());
        btnLichSu.addActionListener(e -> showHistory());
        btnDoiMKMenu.addActionListener(e -> moDoiMatKhau());
        btnThoat.addActionListener(e -> { dispose(); });

        showDashboard();
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.bodyFont());
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(UITheme.SIDEBAR_BG);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8,12,8,8));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(UITheme.PRIMARY);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(UITheme.SIDEBAR_BG);
            }
        });
        
        return btn;
    }

    private void setContent(JComponent comp) {
        contentPanel.removeAll();
        contentPanel.add(comp, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showDashboard() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(UITheme.BACKGROUND);
        p.setBorder(new EmptyBorder(20,20,20,20));
        
        // Top section: 2 cards side by side (Room + Contract)
        JPanel topCards = new JPanel(new GridLayout(1, 2, 20, 0));
        topCards.setBackground(UITheme.BACKGROUND);
        topCards.add(createCard("Thông tin phòng", txtPhong));
        topCards.add(createCard("Hợp đồng", txtHopDong));
        
        p.add(topCards, BorderLayout.NORTH);
        
        // Bottom section: Payment + History
        historyPanel.refresh();
        JPanel bottomPanel = createPaymentAndHistoryPanel();
        p.add(bottomPanel, BorderLayout.CENTER);
        
        setContent(p);
    }

    private void showInfo(){
        setContent(createCard("Thông tin phòng", txtPhong));
    }

    private void showContract(){
        try {
            int maKH = BLL_dangnhap.userLogin.getMaKH();
            if (maKH == 0) {
                JPanel errorPanel = new JPanel(new BorderLayout());
                errorPanel.setBackground(UITheme.BACKGROUND);
                JLabel lblError = new JLabel("Bạn chưa có hợp đồng!", SwingConstants.CENTER);
                lblError.setFont(UITheme.headingFont());
                lblError.setForeground(UITheme.DANGER);
                errorPanel.add(lblError, BorderLayout.CENTER);
                setContent(errorPanel);
                return;
            }

            // Get contract info
            DAO_HopDongDAO dao = new DAO_HopDongDAO();
            DTO_HopDong hopDong = dao.getHopDongTheoKH(maKH);
            if (hopDong == null) {
                JPanel errorPanel = new JPanel(new BorderLayout());
                errorPanel.setBackground(UITheme.BACKGROUND);
                JLabel lblError = new JLabel("Chưa có hợp đồng!", SwingConstants.CENTER);
                lblError.setFont(UITheme.headingFont());
                lblError.setForeground(UITheme.DANGER);
                errorPanel.add(lblError, BorderLayout.CENTER);
                setContent(errorPanel);
                return;
            }

            // Get customer info
            DTO_KhachHang khachHang = BLL_KhachHang.getKhachHangById(maKH);
            
            // Get room info
            BLL_phong bllPhong = new BLL_phong();
            DTO_phong phong = bllPhong.getPhongById(hopDong.getMaPhong());

            // Create and show contract panel directly
            JPanel contractPanel = createDetailedContractPanel(hopDong, khachHang, phong);
            setContent(contractPanel);

        } catch (Exception e) {
            JPanel errorPanel = new JPanel(new BorderLayout());
            errorPanel.setBackground(UITheme.BACKGROUND);
            JLabel lblError = new JLabel("Lỗi khi tải hợp đồng: " + e.getMessage(), SwingConstants.CENTER);
            lblError.setFont(UITheme.subtitleFont());
            lblError.setForeground(UITheme.DANGER);
            errorPanel.add(lblError, BorderLayout.CENTER);
            setContent(errorPanel);
        }
    }

    private void showHistory(){
        historyPanel.refresh();  // Refresh dữ liệu từ DB trước khi hiển thị
        setContent(historyPanel);
    }

    // Mở form ThuTien cho người dùng (tự tìm hóa đơn chưa thanh toán)
    private void openThuTienForUser() {
        try {
            int maKH = BLL_dangnhap.userLogin.getMaKH();
            if (maKH == 0) {
                JOptionPane.showMessageDialog(this, "Bạn chưa có hợp đồng!");
                return;
            }

            DAO_HopDongDAO dao = new DAO_HopDongDAO();
            DTO_HopDong hd = dao.getHopDongTheoKH(maKH);
            if (hd == null) {
                JOptionPane.showMessageDialog(this, "Chưa có hợp đồng!");
                return;
            }

            // Tìm hóa đơn chưa thanh toán cho hợp đồng này
            int maHoaDon = -1;
            for (DTO_HoaDon h : new BLL_HoaDon().getAll()) {
                if (h.getMaHopDong() == hd.getMaHopDong()
                        && "Chưa thanh toán".equalsIgnoreCase(h.getTrangThai())) {
                    maHoaDon = h.getMaHoaDon();
                    break;
                }
            }

            if (maHoaDon == -1) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn chưa thanh toán!");
                return;
            }

            String nguoiThu = BLL_dangnhap.userLogin != null ? BLL_dangnhap.userLogin.getHovaten() : "";

            GUI_ThuTien_Frame frm = new GUI_ThuTien_Frame(maHoaDon, nguoiThu);
            frm.setVisible(true);

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi mở chức năng thu tiền.");
        }
    }

    //================ CARD =================
    private JPanel createCard(String title, JTextArea area){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            new EmptyBorder(12,12,12,12)));
        panel.setPreferredSize(new Dimension(400, 250));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JLabel lbl = new JLabel(title);
        lbl.setFont(UITheme.headingFont());
        lbl.setForeground(UITheme.TEXT_PRIMARY);
        lbl.setBorder(new EmptyBorder(6,6,10,6));
        head.add(lbl, BorderLayout.WEST);

        panel.add(head, BorderLayout.NORTH);

        area.setEditable(false);
        area.setFont(UITheme.bodyFont());
        area.setForeground(UITheme.TEXT_PRIMARY);
        area.setBorder(new EmptyBorder(8,8,8,8));
        area.setBackground(Color.WHITE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(null);
        panel.add(sp, BorderLayout.CENTER);

        return panel;
    }

    //================ DETAILED CONTRACT PANEL =================
    private JPanel createDetailedContractPanel(DTO_HopDong hopDong, DTO_KhachHang khachHang, DTO_phong phong) {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        // Create wrapper for centering content
        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setBackground(new Color(245, 247, 250));

        // Create contract content with fixed max width
        JPanel contractContentPanel = new JPanel();
        contractContentPanel.setLayout(new BoxLayout(contractContentPanel, BoxLayout.Y_AXIS));
        contractContentPanel.setBackground(new Color(245, 247, 250));
        contractContentPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        contractContentPanel.setPreferredSize(new Dimension(1100, 1800));

        // Header Panel with background
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(UITheme.PRIMARY);
        headerPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblTitle = new JLabel("HỢP ĐỒNG THUÊ PHÒNG TRỌ");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(lblTitle);

        headerPanel.add(Box.createVerticalStrut(8));

        JLabel lblSubtitle = new JLabel("(Mẫu Hợp Đồng Chuẩn)");
        lblSubtitle.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblSubtitle.setForeground(new Color(230, 240, 255));
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(lblSubtitle);

        headerPanel.add(Box.createVerticalStrut(12));

        JLabel lblContractID = new JLabel("Mã hợp đồng: " + hopDong.getMaHopDong());
        lblContractID.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblContractID.setForeground(Color.WHITE);
        lblContractID.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(lblContractID);

        contractContentPanel.add(headerPanel);
        contractContentPanel.add(Box.createVerticalStrut(25));

        // Section 1: Parties
        contractContentPanel.add(createSectionTitle("I. CÁC BÊN THAM GIA HỢP ĐỒNG"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createPartiesSection(khachHang));
        contractContentPanel.add(Box.createVerticalStrut(20));

        // Section 2: Contract Details
        contractContentPanel.add(createSectionTitle("II. CHI TIẾT HỢP ĐỒNG"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createDetailsSection(hopDong, phong));
        contractContentPanel.add(Box.createVerticalStrut(20));

        // Section 3: Payment Terms
        contractContentPanel.add(createSectionTitle("III. ĐIỀU KHOẢN THANH TOÁN"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createPaymentTermsSection());
        contractContentPanel.add(Box.createVerticalStrut(20));

        // Section 4: Tenant Obligations
        contractContentPanel.add(createSectionTitle("IV. QUYỀN VÀ NGHĨA VỤ CỦA KHÁCH THUÊ"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createTenantObligationsSection());
        contractContentPanel.add(Box.createVerticalStrut(20));

        // Section 5: Landlord Obligations
        contractContentPanel.add(createSectionTitle("V. QUYỀN VÀ NGHĨA VỤ CỦA CHỦ PHÒNG"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createLandlordObligationsSection());
        contractContentPanel.add(Box.createVerticalStrut(20));

        // Section 6: General Terms
        contractContentPanel.add(createSectionTitle("VI. ĐIỀU KHOẢN CHUNG"));
        contractContentPanel.add(Box.createVerticalStrut(10));
        contractContentPanel.add(createGeneralTermsSection());
        contractContentPanel.add(Box.createVerticalStrut(25));

        // Section 7: Signatures
        contractContentPanel.add(createSignatureSection());
        contractContentPanel.add(Box.createVerticalStrut(30));

        // Add content panel to wrapper with constraints for centering
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        wrapperPanel.add(contractContentPanel, gbc);

        JScrollPane scrollPane = new JScrollPane(wrapperPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        return mainPanel;
    }

    private JLabel createSectionTitle(String title) {
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(UITheme.PRIMARY);
        lbl.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, UITheme.PRIMARY),
            new EmptyBorder(5, 0, 8, 0)
        ));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel createPartiesSection(DTO_KhachHang khachHang) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
                BorderFactory.createMatteBorder(0, 3, 0, 0, UITheme.PRIMARY)
            ),
            new EmptyBorder(15, 18, 15, 18)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(createInfoLabel("Khách người thuê:", true));
        panel.add(Box.createVerticalStrut(8));
        panel.add(createInfoLabel("  Họ và tên: " + (khachHang != null ? khachHang.getHoTen() : "N/A"), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("  Số CMND/CCCD: " + (khachHang != null ? khachHang.getSoCCCD() : "N/A"), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("  Ghi chú: " + (khachHang != null ? (khachHang.getGhiChu() != null && !khachHang.getGhiChu().isEmpty() ? khachHang.getGhiChu() : "Không có") : "N/A"), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("  Số điện thoại: " + (khachHang != null ? khachHang.getDienThoai() : "N/A"), false));

        panel.add(Box.createVerticalStrut(15));

        panel.add(createInfoLabel("Chủ cho thuê:", true));
        panel.add(Box.createVerticalStrut(8));
        panel.add(createInfoLabel("  Họ và tên: Chủ phòng trọ", false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("  Địa chỉ: Phòng trọ được cho thuê", false));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createDetailsSection(DTO_HopDong hopDong, DTO_phong phong) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
                BorderFactory.createMatteBorder(0, 3, 0, 0, UITheme.PRIMARY)
            ),
            new EmptyBorder(15, 18, 15, 18)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");

        panel.add(createInfoLabel("Tên phòng: " + (phong != null ? phong.getTenPhong() : "N/A"), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Địa chỉ phòng: Địa chỉ như trên", false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Diện tích: " + (phong != null ? phong.getDientich() + " m²" : "N/A"), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Ngày bắt đầu: " + sdf.format(hopDong.getNgayBatDau()), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Ngày kết thúc: " + sdf.format(hopDong.getNgayKetThuc()), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Giá thuê tháng (VNĐ): " + CurrencyUtil.formatVNDNumber(hopDong.getGiaThue()), false));
        panel.add(Box.createVerticalStrut(5));
        panel.add(createInfoLabel("Tiền cọc (VNĐ): " + CurrencyUtil.formatVNDNumber(hopDong.getTienCoc()), false));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JPanel createPaymentTermsSection() {
        return createBulletSection(new String[]{
            "Tiền thuê phòng phải được thanh toán vào ngày 1 của mỗi tháng",
            "Thanh toán được thực hiện cho chủ phòng tại địa chỉ phòng trọ",
            "Hình thức thanh toán: Tiền mặt hoặc chuyển khoản",
            "Phí dịch vụ (nước, điện, etc.) sẽ được tính riêng theo chỉ số đo được",
            "Tiền cọc sẽ được hoàn lại trong vòng 7 ngày kể từ ngày trả phòng"
        });
    }

    private JPanel createTenantObligationsSection() {
        return createBulletSection(new String[]{
            "Thanh toán tiền thuê đầy đủ và đúng hạn mỗi tháng",
            "Chỉ sử dụng phòng cho mục đích ở ăn, không kinh doanh hoặc gây ô nhiễm",
            "Giữ gìn sạch sẽ, an toàn và bảo vệ tài sản phòng trọ",
            "Không được phép sửa chữa, cải tạo phòng mà không có sự đồng ý của chủ phòng",
            "Chịu trách nhiệm về mọi thiệt hại gây ra ngoài hao mòn thông thường",
            "Tuân thủ nội quy chung của phòng trọ"
        });
    }

    private JPanel createLandlordObligationsSection() {
        return createBulletSection(new String[]{
            "Cung cấp phòng trở ở trong tình trạng sạch sẽ và an toàn",
            "Bảo đảm các thiết bị, tiện nghi được liệt kê hoạt động tốt",
            "Thực hiện các sửa chữa cần thiết để duy trì chất lượng phòng",
            "Tôn trọng quyền riêng tư của khách thuê",
            "Hoàn trả tiền cọc đầy đủ khi hợp đồng chấm dứt nếu không có thiệt hại"
        });
    }

    private JPanel createGeneralTermsSection() {
        return createBulletSection(new String[]{
            "Nếu khách thuê muốn rời đi trước hạn, phải thông báo trước 30 ngày",
            "Chủ phòng có quyền chấm dứt hợp đồng nếu khách thuê vi phạm nội quy",
            "Trong trường hợp tranh chấp, hai bên sẽ thương lượng để giải quyết",
            "Hợp đồng này có hiệu lực từ ngày ký kết",
            "Hợp đồng được lập thành 2 bản, mỗi bên giữ 1 bản",
            "Hợp đồng này được điều chỉnh theo luật pháp Việt Nam"
        });
    }

    private JPanel createSignatureSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
                BorderFactory.createMatteBorder(0, 3, 0, 0, UITheme.PRIMARY)
            ),
            new EmptyBorder(20, 18, 20, 18)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String currentDate = sdf.format(new java.util.Date());

        JLabel lblDate = new JLabel("Ngày ký kết: " + currentDate);
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDate.setForeground(UITheme.PRIMARY);
        lblDate.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lblDate);

        panel.add(Box.createVerticalStrut(30));

        JPanel signPanel = new JPanel(new GridLayout(1, 2, 80, 0));
        signPanel.setBackground(Color.WHITE);
        signPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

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
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblName.setForeground(UITheme.TEXT_PRIMARY);
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblName);

        panel.add(Box.createVerticalStrut(50));

        JLabel lblSign = new JLabel(action);
        lblSign.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblSign.setForeground(UITheme.TEXT_SECONDARY);
        lblSign.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblSign);

        return panel;
    }

    private JPanel createBulletSection(String[] items) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
                BorderFactory.createMatteBorder(0, 3, 0, 0, UITheme.PRIMARY)
            ),
            new EmptyBorder(15, 18, 15, 18)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (int i = 0; i < items.length; i++) {
            panel.add(createBulletLabel(items[i]));
            if (i < items.length - 1) {
                panel.add(Box.createVerticalStrut(6));
            }
        }

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JLabel createInfoLabel(String text, boolean isBold) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(isBold ? new Font("Segoe UI", Font.BOLD, 13) : new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(isBold ? UITheme.PRIMARY : UITheme.TEXT_PRIMARY);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JLabel createBulletLabel(String text) {
        JLabel lbl = new JLabel("• " + text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(UITheme.TEXT_PRIMARY);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    //================ PAYMENT AND HISTORY PANEL =================
    private JPanel createPaymentAndHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 0));
        panel.setBackground(UITheme.BACKGROUND);
        panel.setBorder(new EmptyBorder(20,0,0,0));
        
        // Left: Payment Summary Card
        JPanel paymentCard = new JPanel(new BorderLayout());
        paymentCard.setBackground(Color.WHITE);
        paymentCard.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1), 
            new EmptyBorder(20,20,20,20)));
        paymentCard.setPreferredSize(new Dimension(350, 250));
        
        JLabel titlePayment = new JLabel("Thanh toán", SwingConstants.CENTER);
        titlePayment.setFont(UITheme.headingFont());
        titlePayment.setForeground(UITheme.TEXT_PRIMARY);
        paymentCard.add(titlePayment, BorderLayout.NORTH);
        
        JPanel paymentContent = new JPanel();
        paymentContent.setLayout(new BoxLayout(paymentContent, BoxLayout.Y_AXIS));
        paymentContent.setBackground(Color.WHITE);
        paymentContent.setBorder(new EmptyBorder(15,10,15,10));
        
        JLabel info = new JLabel("Số tiền cần thanh toán (gần nhất)");
        info.setFont(UITheme.bodyFont());
        info.setForeground(UITheme.TEXT_SECONDARY);
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        lblSoTienThanhToan.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSoTienThanhToan.setFont(UITheme.titleFont());
        lblSoTienThanhToan.setHorizontalAlignment(SwingConstants.CENTER);
        
        UITheme.styleButton(btnThanhToan, UITheme.PRIMARY);
        UITheme.addButtonHoverEffect(btnThanhToan, UITheme.PRIMARY);
        btnThanhToan.setFont(UITheme.subtitleFont());
        btnThanhToan.setPreferredSize(new Dimension(160, 45));
        btnThanhToan.setMaximumSize(new Dimension(160, 45));
        btnThanhToan.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        paymentContent.add(Box.createVerticalStrut(10));
        paymentContent.add(info);
        paymentContent.add(Box.createVerticalStrut(15));
        paymentContent.add(lblSoTienThanhToan);
        paymentContent.add(Box.createVerticalStrut(20));
        paymentContent.add(btnThanhToan);
        paymentContent.add(Box.createVerticalGlue());
        
        paymentCard.add(paymentContent, BorderLayout.CENTER);
        
        // Right: History Table
        JPanel historyCard = new JPanel(new BorderLayout());
        historyCard.setBackground(Color.WHITE);
        historyCard.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            new EmptyBorder(15,15,15,15)));
        
        JLabel titleHistory = new JLabel("Lịch sử thanh toán");
        titleHistory.setFont(UITheme.headingFont());
        titleHistory.setForeground(UITheme.TEXT_PRIMARY);
        titleHistory.setBorder(new EmptyBorder(5,5,10,5));
        historyCard.add(titleHistory, BorderLayout.NORTH);
        
        historyCard.add(historyPanel, BorderLayout.CENTER);
        
        panel.add(paymentCard, BorderLayout.WEST);
        panel.add(historyCard, BorderLayout.CENTER);
        
        return panel;
    }

    //================ LOAD DATA =================
    private void loadData(){

        txtPhong.setText("");
        txtHopDong.setText("");
        lblSoTienThanhToan.setText("0 VNĐ");

        try{
            if (BLL_dangnhap.userLogin == null) {
                txtPhong.setText("Bạn chưa đăng nhập!");
                txtHopDong.setText("Vui lòng đăng nhập để xem thông tin.");
                lblSoTienThanhToan.setText("0 VNĐ");
                return;
            }

            int maKH = BLL_dangnhap.userLogin.getMaKH();

            if(maKH==0){
                txtPhong.setText("Bạn chưa có hợp đồng!");
                txtHopDong.setText("");
                lblSoTienThanhToan.setText("0 VNĐ");
                return;
            }

            DAO_HopDongDAO dao = new DAO_HopDongDAO();
            DTO_HopDong hd = dao.getHopDongTheoKH(maKH);

            if(hd==null){
                txtHopDong.setText("Chưa có hợp đồng!");
                return;
            }

            NumberFormat vn =
                    NumberFormat.getInstance(new Locale("vi","VN"));

            txtHopDong.append("Mã HĐ: "+hd.getMaHopDong()+"\n");
            txtHopDong.append("Giá thuê: "+
                    CurrencyUtil.formatVND(hd.getGiaThue())+"\n");
                txtHopDong.append("Tiền cọc: "+
                    CurrencyUtil.formatVND(hd.getTienCoc())+"\n");
            txtHopDong.append("Ngày bắt đầu: "+
                    hd.getNgayBatDau()+"\n");
            txtHopDong.append("Ngày kết thúc: "+
                    hd.getNgayKetThuc()+"\n");

            // HIỂN THỊ HÓA ĐƠN GẦN NHẤT / CHƯA CÓ HÓA ĐƠN
            BLL_HoaDon bllHd = new BLL_HoaDon();
            DTO_HoaDon found = null;
            for (DTO_HoaDon h : bllHd.getAll()) {
                if (h.getMaHopDong() == hd.getMaHopDong()) {
                    if (found == null) found = h;
                    else {
                        // chọn hóa đơn gần nhất theo năm/tháng
                        if (h.getNam() > found.getNam() || (h.getNam() == found.getNam() && h.getThang() > found.getThang())) {
                            found = h;
                        }
                    }
                }
            }

    
            if (found != null) {
                    lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ");
                    if ("Chưa thanh toán".equalsIgnoreCase(found.getTrangThai())){
                        lblSoTienThanhToan.setForeground(UITheme.DANGER);
                        lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ — CHƯA THANH TOÁN");
                    } else {
                        lblSoTienThanhToan.setForeground(UITheme.SUCCESS);
                        lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ — ĐÃ THANH TOÁN");
                    }
            } else {
                // Nếu admin chưa lập hóa đơn, hiển thị tạm tính dựa trên giá thuê
                txtHopDong.append("Chưa có hóa đơn được lập cho hợp đồng này.\n");
                txtHopDong.append("Tiền phòng (tạm tính): "+vn.format(hd.getGiaThue())+" VNĐ\n");
                txtHopDong.append("Tiền điện: 0 VNĐ\n");
                txtHopDong.append("Tiền nước: 0 VNĐ\n");
                txtHopDong.append("Internet: 0 VNĐ\n");
                txtHopDong.append("Rác: 0 VNĐ\n");
                txtHopDong.append("Tổng (tạm tính): "+CurrencyUtil.formatVND(hd.getGiaThue())+"\n");
            }

            DTO_phong p = DAO_phong.getById(hd.getMaPhong());

            if(p!=null){
                txtPhong.append("Tên phòng: "+p.getTenPhong()+"\n");
                txtPhong.append("Giá phòng: "+
                        CurrencyUtil.formatVND(p.getGia())+"\n");
                txtPhong.append("Trạng thái: "+
                        p.getTrangthai()+"\n");
            }

            // Cập nhật lịch sử thanh toán để hiển thị các hóa đơn của hợp đồng này
            try {
                if (historyPanel != null) historyPanel.setMaHopDong(hd.getMaHopDong());
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, "Không thể tải lịch sử thanh toán.");
            }

            // (Duplicate invoice-display block removed — already handled above)

        } catch (RuntimeException e) {
            txtPhong.setText("Lỗi load dữ liệu!");
            txtHopDong.setText("Lỗi load dữ liệu!");
            lblSoTienThanhToan.setText("0 VNĐ");
        }
    }

    //================ ĐỔI MẬT KHẨU =================
    private void moDoiMatKhau(){

        JPasswordField mkCu = new JPasswordField();
        JPasswordField mkMoi = new JPasswordField();
        JPasswordField mkNhapLai = new JPasswordField();

        Object[] msg = {
                "Mật khẩu cũ:", mkCu,
                "Mật khẩu mới:", mkMoi,
                "Nhập lại mật khẩu:", mkNhapLai
        };

        int ok = JOptionPane.showConfirmDialog(
                this,msg,"Đổi mật khẩu",
                JOptionPane.OK_CANCEL_OPTION);

        if(ok==JOptionPane.OK_OPTION){

            boolean kq = BLL_dangnhap.DoiMK(
                    String.valueOf(mkCu.getPassword()),
                    String.valueOf(mkMoi.getPassword()),
                    String.valueOf(mkNhapLai.getPassword())
            );

            if(kq)
                JOptionPane.showMessageDialog(this,
                        "Đổi mật khẩu thành công!");
        }
    }

}
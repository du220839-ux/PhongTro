package GUI;

import DAO.DAO_phong;
import util.CurrencyUtil;
import util.UITheme;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;

public class GUI_main extends JFrame {

    private JPanel contentPanel;
    private JButton activeButton = null;

    public GUI_main() {
        setTitle("QUẢN LÝ NHÀ TRỌ");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        UITheme.applyTheme();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BACKGROUND);

        // ================== TOP BAR ==================
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(getWidth(), 60));
        topBar.setBackground(UITheme.TOPBAR_BG);
        topBar.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JLabel lblIcon = new JLabel("");
        lblIcon.setFont(new Font("Arial", Font.PLAIN, 28));
        
        JLabel lblTitle = new JLabel("PHẦN MỀM QUẢN LÝ NHÀ TRỌ");
        lblTitle.setFont(UITheme.subtitleFont());
        lblTitle.setForeground(UITheme.TOPBAR_TEXT);

        // User info panel
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        JLabel lblUser = new JLabel("👤 Admin");
        lblUser.setFont(UITheme.bodyFont());
        lblUser.setForeground(UITheme.TOPBAR_TEXT);
        userPanel.add(lblUser);

        JPanel topLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topLeft.setOpaque(false);
        topLeft.add(lblIcon);
        topLeft.add(lblTitle);
        
        topBar.add(topLeft, BorderLayout.WEST);
        topBar.add(userPanel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // ================== SIDEBAR ==================
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBackground(UITheme.SIDEBAR_BG);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Welcome section
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(UITheme.SIDEBAR_BG);
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));
        
        JLabel lblWelcome = new JLabel("Xin chào,");
        lblWelcome.setFont(UITheme.captionFont());
        lblWelcome.setForeground(UITheme.TEXT_SECONDARY);
        lblWelcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblAdmin = new JLabel("Administrator");
        lblAdmin.setFont(UITheme.subtitleFont());
        lblAdmin.setForeground(Color.WHITE);
        lblAdmin.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        welcomePanel.add(lblWelcome);
        welcomePanel.add(Box.createVerticalStrut(5));
        welcomePanel.add(lblAdmin);
        
        sidebar.add(welcomePanel);
        sidebar.add(Box.createVerticalStrut(10));

        // Menu buttons
        JButton btnTrangChu = createMenuButton("Trang chủ");
        JButton btnPhong = createMenuButton("Phòng");
        JButton btnKhach = createMenuButton("Khách thuê");
        JButton btnHopDong = createMenuButton("Hợp đồng");
        JButton btnHoaDon = createMenuButton("Hóa đơn");
        JButton btnTaiKhoan = createMenuButton("Tài khoản");
        JButton btnThongKe = createMenuButton("Thống kê");
        
        sidebar.add(btnTrangChu);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnPhong);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnKhach);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnHopDong);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnHoaDon);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnTaiKhoan);
        sidebar.add(Box.createVerticalStrut(2));
        sidebar.add(btnThongKe);
        
        sidebar.add(Box.createVerticalGlue());
        
        // Separator
        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(250, 1));
        separator.setBackground(new Color(52, 73, 94));
        sidebar.add(separator);
        sidebar.add(Box.createVerticalStrut(10));
        
        JButton btnThoat = createMenuButton("Thoát");
        btnThoat.setBackground(UITheme.DANGER);
        sidebar.add(btnThoat);

        add(sidebar, BorderLayout.WEST);

        // ================== CONTENT ==================
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UITheme.BACKGROUND);
        add(contentPanel, BorderLayout.CENTER);

        // Set active button
        activeButton = btnTrangChu;
        setActiveButton(btnTrangChu);
        showTrangChu();

        // ================== EVENTS ==================
        btnTrangChu.addActionListener(e -> {
            setActiveButton(btnTrangChu);
            showTrangChu();
        });
        btnPhong.addActionListener(e -> {
            setActiveButton(btnPhong);
            setContent(new GUI_phong());
        });
        btnKhach.addActionListener(e -> {
            setActiveButton(btnKhach);
            setContent(new GUI_khachhang());
        });
        btnHopDong.addActionListener(e -> {
            setActiveButton(btnHopDong);
            setContent(new GUI_hopdong());
        });
        btnHoaDon.addActionListener(e -> {
            setActiveButton(btnHoaDon);
            setContent(new GUI_HoaDon());
        });
        btnTaiKhoan.addActionListener(e -> {
            setActiveButton(btnTaiKhoan);
            setContent(new GUI_taikhoan());
        });
        btnThongKe.addActionListener(e -> {
            setActiveButton(btnThongKe);
            setContent(new GUI_ThongKePanel());
        });
        btnThoat.addActionListener(e -> thoat());

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent evt) {
                thoat();
            }
        });
    }

    private void setActiveButton(JButton btn) {
        if (activeButton != null && activeButton != btn) {
            activeButton.setBackground(UITheme.SIDEBAR_BG);
        }
        activeButton = btn;
        btn.setBackground(UITheme.SIDEBAR_ACTIVE);
    }

    private void setContent(JComponent comp) {
        contentPanel.removeAll();
        contentPanel.add(comp, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

   private void showTrangChu() {

    JPanel home = new JPanel(new GridLayout(0, 4, 20, 20));
    home.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
    home.setBackground(UITheme.BACKGROUND);

    ArrayList<String[]> ds = DAO_phong.thongTinPhongTrangChu();

    if (ds == null || ds.isEmpty()) {
        JPanel emptyPanel = new JPanel(new BorderLayout());
        emptyPanel.setBackground(Color.WHITE);
        emptyPanel.setBorder(new LineBorder(new Color(189, 195, 199), 2, true));
        
        JLabel lbl = new JLabel("Chưa có phòng nào trong hệ thống", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lbl.setForeground(new Color(149, 165, 166));
        emptyPanel.add(lbl, BorderLayout.CENTER);
        
        setContent(emptyPanel);
        return;
    }

    for (String[] p : ds) {

        String tenPhong = p[0];
        String gia = p[1];
        String tenKH = p[2];

        home.add(createPhongCard(tenPhong, tenKH, gia));
    }

    JScrollPane scroll = new JScrollPane(home);
    scroll.setBorder(null);
    scroll.getVerticalScrollBar().setUnitIncrement(16);
    scroll.getHorizontalScrollBar().setUnitIncrement(16);

    setContent(scroll);
}

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.bodyFont());
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(UITheme.SIDEBAR_BG);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        btn.setMaximumSize(new Dimension(250, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(UITheme.SIDEBAR_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(UITheme.SIDEBAR_BG);
                }
            }
        });
        
        return btn;
    }

    private void thoat() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn thoát?\nCác thay đổi chưa lưu sẽ bị mất!",
                "Xác nhận thoát",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (option == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private JPanel createPhongCard(String tenPhong, String tenKH, String gia) {

    // ===== FIX lỗi final =====
    final String khDisplay = (tenKH == null || tenKH.trim().isEmpty())
            ? "Chưa có người thuê"
            : tenKH;

    // Xác định trạng thái dựa trên việc có khách thuê hay không
    final String ttDisplay = (tenKH == null || tenKH.trim().isEmpty() || tenKH.equals("Chưa có người thuê")) 
            ? "Phòng trống" 
            : "Đang được thuê";

    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setPreferredSize(new Dimension(250, 160));
    card.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

    // ===== PANEL TRONG =====
    JPanel inside = new JPanel();
    inside.setLayout(new BorderLayout());
    inside.setBorder(new LineBorder(new Color(189, 195, 199), 2, true));

    // ===== HEADER =====
    JPanel header = new JPanel(new BorderLayout());
    header.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
    
    // ===== MÀU TRẠNG THÁI =====
    if (khDisplay.equals("Chưa có người thuê")) {
        header.setBackground(UITheme.SUCCESS);
    } else {
        header.setBackground(UITheme.DANGER);
    }

    JLabel lblPhong = new JLabel(tenPhong);
    lblPhong.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblPhong.setForeground(Color.WHITE);

    JLabel lblStatus = new JLabel(khDisplay.equals("Chưa có người thuê") ? "Trống" : "Đã thuê");
    lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    lblStatus.setForeground(Color.WHITE);

    header.add(lblPhong, BorderLayout.WEST);
    header.add(lblStatus, BorderLayout.EAST);

    // ===== BODY =====
    JPanel body = new JPanel();
    body.setLayout(new GridLayout(3, 1, 0, 8));
    body.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    body.setBackground(Color.WHITE);

    JLabel lblKH = new JLabel(khDisplay);
    JLabel lblGia = new JLabel(CurrencyUtil.formatVNDNumber(Double.parseDouble(gia)) + " VNĐ/tháng");
    JLabel lblTT = new JLabel(ttDisplay);

    lblKH.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    lblGia.setFont(new Font("Segoe UI", Font.BOLD, 13));
    lblGia.setForeground(UITheme.PRIMARY);
    lblTT.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    lblTT.setForeground(new Color(149, 165, 166));

    body.add(lblKH);
    body.add(lblGia);
    body.add(lblTT);

    inside.add(header, BorderLayout.NORTH);
    inside.add(body, BorderLayout.CENTER);

    card.add(inside, BorderLayout.CENTER);

    // ===== HOVER EFFECT =====
    card.setCursor(new Cursor(Cursor.HAND_CURSOR));
    card.addMouseListener(new MouseAdapter() {

        LineBorder normalBorder = new LineBorder(new Color(189, 195, 199), 2, true);
        LineBorder hoverBorder = new LineBorder(UITheme.PRIMARY, 2, true);

        @Override
        public void mouseEntered(MouseEvent e) {
            inside.setBorder(hoverBorder);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            inside.setBorder(normalBorder);
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            JOptionPane.showMessageDialog(null,
                    """
                    THÔNG TIN PHÒNG

                    Tên phòng: %s
                    Khách thuê: %s
                    Giá thuê: %s VNĐ/tháng
                    Trạng thái: %s
                    """.formatted(tenPhong, khDisplay, gia, ttDisplay),
                    "Chi tiết phòng " + tenPhong,
                    JOptionPane.INFORMATION_MESSAGE);
        }
    });

    return card;
}
}

package GUI;

import DAO.DAO_phong;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class GUI_main extends JFrame {

    private JPanel contentPanel;

    public GUI_main() {
        setTitle("QUẢN LÝ NHÀ TRỌ");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ================== TOP BAR ==================
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(getWidth(), 55));
        topBar.setBackground(new Color(52, 152, 219));

        JLabel lblTitle = new JLabel("PHẦN MỀM QUẢN LÝ NHÀ TRỌ", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);

        topBar.add(lblTitle, BorderLayout.CENTER);
        add(topBar, BorderLayout.NORTH);

        // ================== SIDEBAR ==================
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setLayout(new GridLayout(12, 1, 0, 5));

        JLabel lblUser = new JLabel("Xin chào, Admin", SwingConstants.CENTER);
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JButton btnTrangChu = createMenuButton("Trang chủ");
        JButton btnPhong = createMenuButton("Phòng");
        JButton btnKhach = createMenuButton("Khách thuê");
        JButton btnHopDong = createMenuButton("Hợp đồng");
        JButton btnHoaDon = createMenuButton("Hóa đơn");
        JButton btnTaiKhoan = createMenuButton("Tài khoản");
        JButton btnThongKe = createMenuButton("Thống kê");
        JButton btnThoat = createMenuButton("Thoát");

        sidebar.add(lblUser);
        sidebar.add(btnTrangChu);
        sidebar.add(btnPhong);
        sidebar.add(btnKhach);
        sidebar.add(btnHopDong);
        sidebar.add(btnHoaDon);
        sidebar.add(btnTaiKhoan);
        sidebar.add(btnThongKe);
        sidebar.add(btnThoat);

        add(sidebar, BorderLayout.WEST);

        // ================== CONTENT ==================
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);

        showTrangChu();

        // ================== EVENTS ==================
        btnTrangChu.addActionListener(e -> showTrangChu());
        btnPhong.addActionListener(e -> setContent(new GUI_phong()));
        btnKhach.addActionListener(e -> setContent(new GUI_khachhang()));
        btnHopDong.addActionListener(e -> setContent(new GUI_hopdong()));
        btnHoaDon.addActionListener(e -> setContent(new GUI_HoaDon()));
        btnTaiKhoan.addActionListener(e -> setContent(new GUI_taikhoan()));
        btnThongKe.addActionListener(e -> setContent(new GUI_ThongKePanel()));
        btnThoat.addActionListener(e -> thoat());

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                thoat();
            }
        });
    }

    private void setContent(JComponent comp) {
        contentPanel.removeAll();
        contentPanel.add(comp, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

   private void showTrangChu() {

    JPanel home = new JPanel(new GridLayout(0, 4, 15, 15));
    home.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
    home.setBackground(new Color(240,240,240));

    ArrayList<String[]> ds = DAO_phong.thongTinPhongTrangChu();

    if (ds == null || ds.isEmpty()) {
        JLabel lbl = new JLabel("Chưa có phòng nào", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        setContent(lbl);
        return;
    }

    for (String[] p : ds) {

        String tenPhong = p[0];
        String gia = p[1];
        String tenKH = p[2];
        String trangThai = p.length > 3 ? p[3] : "";

        home.add(createPhongCard(tenPhong, tenKH, gia, trangThai));
    }

    JScrollPane scroll = new JScrollPane(home);
    scroll.setBorder(null);
    scroll.getVerticalScrollBar().setUnitIncrement(16);

    setContent(scroll);
}
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(new Color(44, 62, 80));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        return btn;
    }

    private JPanel createHomeCard(String icon, String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        JLabel lblIcon = new JLabel(icon, SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        card.add(lblIcon, BorderLayout.CENTER);
        card.add(lblTitle, BorderLayout.SOUTH);

        return card;
    }

    private void thoat() {
        int nutbam = JOptionPane.showConfirmDialog(
                this,
                "Bạn chắc chắn muốn thoát?",
                "Thoát",
                JOptionPane.OK_CANCEL_OPTION
        );
        if (nutbam == JOptionPane.OK_OPTION) {
            System.exit(0);
        }
    }
    private JPanel createPhongCard(String tenPhong, String tenKH, String gia, String trangThai) {

    // ===== FIX lỗi final =====
    final String khDisplay = (tenKH == null || tenKH.trim().isEmpty())
            ? "Chưa có người thuê"
            : tenKH;

    final String ttDisplay = (trangThai == null) ? "" : trangThai;

    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setPreferredSize(new Dimension(230, 140));
    card.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

    // ===== PANEL TRONG =====
    JPanel inside = new JPanel();
    inside.setLayout(new GridLayout(4,1,0,5));
    inside.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200,200,200)),
            BorderFactory.createEmptyBorder(10,10,10,10)
    ));

    // ===== MÀU TRẠNG THÁI =====
    if (khDisplay.equals("Chưa có người thuê")) {
        inside.setBackground(new Color(220,255,220)); // xanh
    } else {
        inside.setBackground(new Color(255,230,230)); // đỏ
    }

    JLabel lblPhong = new JLabel(tenPhong);
    JLabel lblKH    = new JLabel("👤 " + khDisplay);
    JLabel lblGia   = new JLabel("💰 " + gia + " VNĐ");
    JLabel lblTT    = new JLabel("📌 " + ttDisplay);

    lblPhong.setFont(new Font("Segoe UI", Font.BOLD, 16));

    inside.add(lblPhong);
    inside.add(lblKH);
    inside.add(lblGia);
    inside.add(lblTT);

    card.add(inside, BorderLayout.CENTER);

    // ===== HOVER EFFECT =====
    card.setCursor(new Cursor(Cursor.HAND_CURSOR));
    card.addMouseListener(new java.awt.event.MouseAdapter() {

        Color old = inside.getBackground();

        public void mouseEntered(java.awt.event.MouseEvent e) {
            inside.setBackground(old.darker());
        }

        public void mouseExited(java.awt.event.MouseEvent e) {
            inside.setBackground(old);
        }

        public void mouseClicked(java.awt.event.MouseEvent e) {
            JOptionPane.showMessageDialog(null,
                    "PHÒNG: " + tenPhong +
                    "\nKHÁCH: " + khDisplay +
                    "\nGIÁ: " + gia + " VNĐ" +
                    "\nTRẠNG THÁI: " + ttDisplay,
                    "Thông tin phòng",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    });

    return card;
}
private JPanel createStatCard(String title, int value, Color color) {

    JPanel p = new JPanel(new BorderLayout());
    p.setBackground(color);
    p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    JLabel lblTitle = new JLabel(title);
    lblTitle.setForeground(Color.WHITE);

    JLabel lblValue = new JLabel(value + "", SwingConstants.RIGHT);
    lblValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
    lblValue.setForeground(Color.WHITE);

    p.add(lblTitle, BorderLayout.NORTH);
    p.add(lblValue, BorderLayout.SOUTH);

    return p;
}
}

package GUI;

import DAO.connection;
import DTO.DTO_user;
import java.awt.*;
import javax.swing.*;
import util.UITheme;

public class GUI_dangnhap extends JFrame {

    public static String quyen;
    public static connection con = new connection();

    private JTextField txt_tendangnhap;
    private JPasswordField txt_mk;
    private JButton btn_dangnhap;
    private JButton btn_dk;

    public GUI_dangnhap() {
        setTitle("Đăng nhập - Quản lý nhà trọ");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        UITheme.applyTheme();
        initUI();
        getRootPane().setDefaultButton(btn_dangnhap);
    }

    private void initUI() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BACKGROUND);

        // ===== TOP PANEL (BRANDING) =====
        JPanel topPanel = new JPanel();
        topPanel.setBackground(UITheme.PRIMARY);
        topPanel.setPreferredSize(new Dimension(700, 100));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIcon = new JLabel("");
        lblIcon.setFont(new Font("Arial", Font.PLAIN, 40));
        lblIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblTitle = new JLabel("QUẢN LÝ NHÀ TRỌ", SwingConstants.CENTER);
        lblTitle.setFont(UITheme.titleFont());
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        topPanel.add(lblIcon);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(lblTitle);
        add(topPanel, BorderLayout.NORTH);

        // ===== CENTER PANEL (FORM) =====
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(UITheme.BACKGROUND);
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Username
        JLabel lblUser = new JLabel("TÊN ĐĂNG NHẬP");
        lblUser.setFont(UITheme.subtitleFont());
        lblUser.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridy = 0;
        centerPanel.add(lblUser, gbc);

        txt_tendangnhap = new JTextField();
        txt_tendangnhap.setFont(UITheme.bodyFont());
        txt_tendangnhap.setPreferredSize(new Dimension(300, 45));
        txt_tendangnhap.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridy = 1;
        centerPanel.add(txt_tendangnhap, gbc);

        // Password
        JLabel lblPass = new JLabel("Mật khẩu");
        lblPass.setFont(UITheme.subtitleFont());
        lblPass.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridy = 2;
        centerPanel.add(lblPass, gbc);

        txt_mk = new JPasswordField();
        txt_mk.setFont(UITheme.bodyFont());
        txt_mk.setPreferredSize(new Dimension(300, 45));
        txt_mk.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridy = 3;
        centerPanel.add(txt_mk, gbc);

        // Buttons panel
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        btnPanel.setBackground(UITheme.BACKGROUND);
        
        btn_dangnhap = UITheme.createPrimaryButton("ĐĂNG NHẬP");
        btn_dangnhap.setFont(UITheme.subtitleFont());
        btn_dangnhap.setPreferredSize(new Dimension(150, 50));
        btn_dangnhap.addActionListener(e -> dangNhap());
        
        btn_dk = new JButton("TẠO TÀI KHOẢN MỚI");
        UITheme.styleButton(btn_dk, UITheme.SECONDARY);
        UITheme.addButtonHoverEffect(btn_dk, UITheme.SECONDARY);
        btn_dk.setFont(UITheme.bodyFont());
        btn_dk.setPreferredSize(new Dimension(150, 50));
        btn_dk.addActionListener(e -> moDangKy());
        
        btnPanel.add(btn_dangnhap);
        btnPanel.add(btn_dk);
        
        gbc.gridy = 4;
        gbc.insets = new Insets(30, 0, 0, 0);
        centerPanel.add(btnPanel, gbc);
        
        add(centerPanel, BorderLayout.CENTER);
    }

    private void dangNhap() {
        String user = txt_tendangnhap.getText().trim();
        String pass = String.valueOf(txt_mk.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        DTO_user dn = new DTO_user();
        dn.setTendangnhap(user);
        dn.setMk(pass);

        boolean kt = BLL.BLL_dangnhap.Ktra_DN(dn);

        if (kt) {
            if (BLL.BLL_dangnhap.userLogin.isBatBuocDoiMatKhau()) {
                boolean daDoi = batBuocDoiMatKhauLanDau();
                if (!daDoi) {
                    JOptionPane.showMessageDialog(this,
                            "BẠN PHẢI ĐỔI MẬT KHẨU ĐỂ TIẾP TỤC SỬ DỤNG ỨNG DỤNG!");
                    txt_mk.setText("");
                    txt_mk.requestFocus();
                    return;
                }
            }

            this.dispose();

            String role = BLL.BLL_dangnhap.userLogin.getRole();
            if ("admin".equalsIgnoreCase(role) || "quanly".equalsIgnoreCase(role)) {
                new GUI_main().setVisible(true);
            } else {
                new GUI_user().setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!");
            txt_mk.setText("");
            txt_mk.requestFocus();
        }
    }

    private boolean batBuocDoiMatKhauLanDau() {
        while (true) {
            JPasswordField mkCu = new JPasswordField();
            JPasswordField mkMoi = new JPasswordField();
            JPasswordField mkNhapLai = new JPasswordField();

            Object[] msg = {
                "Tài khoản đang dùng mật khẩu mặc định. Vui lòng đổi mật khẩu.",
                "Mật khẩu cũ:", mkCu,
                "Mật khẩu mới:", mkMoi,
                "Nhập lại mật khẩu:", mkNhapLai
            };

            int chon = JOptionPane.showConfirmDialog(
                    this,
                    msg,
                    "Bắt buộc đổi mật khẩu",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (chon != JOptionPane.OK_OPTION) {
                return false;
            }

            boolean kq = BLL.BLL_dangnhap.DoiMK(
                    String.valueOf(mkCu.getPassword()),
                    String.valueOf(mkMoi.getPassword()),
                    String.valueOf(mkNhapLai.getPassword())
            );

            if (kq) {
                BLL.BLL_dangnhap.userLogin.setBatBuocDoiMatKhau(false);
                return true;
            }
        }
    }

    private void moDangKy() {
        GUI_dangky frm = new GUI_dangky();
        frm.setLocationRelativeTo(this);
        frm.setVisible(true);
    }
}

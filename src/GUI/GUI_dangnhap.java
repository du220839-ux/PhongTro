package GUI;

import DAO.connection;
import DTO.DTO_user;
import java.awt.*;
import javax.swing.*;

public class GUI_dangnhap extends JFrame {

    public static String quyen;
    public static connection con = new connection();

    private JTextField txt_tendangnhap;
    private JPasswordField txt_mk;
    private JButton btn_dangnhap;
    private JButton btn_dk;

    public GUI_dangnhap() {
        setTitle("Đăng nhập hệ thống");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        getRootPane().setDefaultButton(btn_dangnhap);
    }

    // ================== UI ==================
    private void initUI() {
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("ĐĂNG NHẬP", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Courier New", Font.BOLD, 36));
        lblTitle.setForeground(new Color(0, 0, 180));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitle, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(new Color(102, 102, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Tên đăng nhập:");
        lblUser.setFont(new Font("Tahoma", Font.PLAIN, 18));

        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Tahoma", Font.PLAIN, 18));

        txt_tendangnhap = new JTextField(20);
        txt_tendangnhap.setFont(new Font("Tahoma", Font.BOLD, 14));

        txt_mk = new JPasswordField(20);
        txt_mk.setFont(new Font("Tahoma", Font.BOLD, 14));

        btn_dangnhap = new JButton("Đăng nhập");
        btn_dangnhap.setFont(new Font("Tahoma", Font.BOLD, 18));

        btn_dk = new JButton("Đăng ký tài khoản mới");
        btn_dk.setFont(new Font("Tahoma", Font.BOLD, 13));

        // ===== Layout =====
        gbc.gridx = 0; gbc.gridy = 0;
        center.add(lblUser, gbc);
        gbc.gridx = 1;
        center.add(txt_tendangnhap, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        center.add(lblPass, gbc);
        gbc.gridx = 1;
        center.add(txt_mk, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        center.add(btn_dangnhap, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        center.add(btn_dk, gbc);

        add(center, BorderLayout.CENTER);

        // ================== EVENTS ==================
        btn_dangnhap.addActionListener(e -> dangNhap());
        btn_dk.addActionListener(e -> moDangKy());
    }

    // ================== LOGIC ==================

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
        this.dispose();

        if (BLL.BLL_dangnhap.userLogin.getRole().equalsIgnoreCase("admin")) {
            new GUI_main().setVisible(true);
        } else {
            new GUI_user().setVisible(true);
        }
    }
    else {
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!");
            txt_mk.setText("");
            txt_mk.requestFocus();
        }
    }

    private void moDangKy() {
        GUI_dangky frm = new GUI_dangky();
        frm.setLocationRelativeTo(this);
        frm.setVisible(true);
    }

}

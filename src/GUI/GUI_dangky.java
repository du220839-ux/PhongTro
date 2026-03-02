package GUI;

import DTO.DTO_user;
import java.awt.*;
import javax.swing.*;

public class GUI_dangky extends JFrame {

    private JButton btn_dk;
    private JButton btn_huy;
    private JCheckBox chb_dongy;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JPanel jPanel1;
    private JTextField txt_email;
    private JTextField txt_hovaten;
    private JPasswordField txt_mk;
    private JPasswordField txt_nhailai_mk;
    private JTextField txt_tendangnhap;

    public GUI_dangky() {
        setTitle("Đăng ký tài khoản");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        jLabel1 = new JLabel("ĐĂNG KÝ TÀI KHOẢN", SwingConstants.CENTER);
        jLabel1.setFont(new Font("Courier New", Font.BOLD, 32));
        add(jLabel1, BorderLayout.NORTH);

        jPanel1 = new JPanel();
        jPanel1.setBackground(new Color(102, 102, 255));

        jLabel2 = new JLabel("Họ và tên:");
        jLabel3 = new JLabel("Tên đăng nhập:");
        jLabel4 = new JLabel("Mật khẩu:");
        jLabel5 = new JLabel("Nhập lại mật khẩu:");
        jLabel6 = new JLabel("Email:");

        Font f = new Font("Tahoma", Font.PLAIN, 18);
        jLabel2.setFont(f);
        jLabel3.setFont(f);
        jLabel4.setFont(f);
        jLabel5.setFont(f);
        jLabel6.setFont(f);

        txt_hovaten = new JTextField();
        txt_tendangnhap = new JTextField();
        txt_email = new JTextField();
        txt_mk = new JPasswordField();
        txt_nhailai_mk = new JPasswordField();

        btn_dk = new JButton("Đăng ký");
        btn_dk.setEnabled(false);

        btn_huy = new JButton("Hủy");

        chb_dongy = new JCheckBox("Tôi đồng ý với các điều khoản");

        chb_dongy.addChangeListener(e -> {
            btn_dk.setEnabled(chb_dongy.isSelected());
        });

        btn_dk.addActionListener(e -> dangKy());
        btn_huy.addActionListener(e -> quayVeDangNhap());

        GroupLayout layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(txt_hovaten)
                    .addComponent(txt_tendangnhap)
                    .addComponent(txt_mk)
                    .addComponent(txt_nhailai_mk)
                    .addComponent(txt_email)
                    .addComponent(chb_dongy)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_dk, 120, 120, 120)
                        .addComponent(btn_huy, 120, 120, 120)))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txt_hovaten, 40, 40, 40))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txt_tendangnhap, 40, 40, 40))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txt_mk, 40, 40, 40))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txt_nhailai_mk, 40, 40, 40))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txt_email, 40, 40, 40))
                .addComponent(chb_dongy)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_dk, 40, 40, 40)
                    .addComponent(btn_huy, 40, 40, 40))
        );

        add(jPanel1, BorderLayout.CENTER);
    }

    private void dangKy() {
        DTO_user DN1 = new DTO_user();
        DN1.setHovaten(txt_hovaten.getText().trim());
        DN1.setTendangnhap(txt_tendangnhap.getText().trim());
        DN1.setMk(String.valueOf(txt_mk.getPassword()));
        DN1.setEmail(txt_email.getText().trim());

        String nhailai_mk = String.valueOf(txt_nhailai_mk.getPassword());

        boolean kt = BLL.BLL_dangky.KTra_DK(DN1, nhailai_mk);
        if (kt) {
            JOptionPane.showMessageDialog(this, "Đăng ký thành công! Vui lòng đăng nhập.");
            quayVeDangNhap();
        }
    }

    private void quayVeDangNhap() {
        this.dispose();
        new GUI_dangnhap().setVisible(true);
    }
}

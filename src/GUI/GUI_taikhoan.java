package GUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GUI_taikhoan extends JPanel {

    private JTable tblUser;
    private DefaultTableModel model;

    private JButton btnSua;
    private JButton btnXoa;

    public static String tendangnhap;

    public GUI_taikhoan() {
        setLayout(new BorderLayout(10, 10));
        initUI();
        loadTable();
    }

    private void initUI() {
        // ===== TITLE =====
        JLabel lblTitle = new JLabel("Quản lý tài khoản", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        add(lblTitle, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{
                "STT", "Tên đăng nhập", "Họ và tên", "Email"
        }, 0);

        tblUser = new JTable(model);
        JScrollPane scroll = new JScrollPane(tblUser);
        add(scroll, BorderLayout.CENTER);

        // ===== BUTTONS =====
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));

        btnSua = new JButton("Sửa");
        btnSua.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnSua.setEnabled(false);

        btnXoa = new JButton("Xóa");
        btnXoa.setFont(new Font("Tahoma", Font.BOLD, 18));

        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);

        add(pnlButtons, BorderLayout.SOUTH);

        // ===== EVENTS =====
        tblUser.getSelectionModel().addListSelectionListener(e -> {
            btnSua.setEnabled(tblUser.getSelectedRow() != -1);
            if (tblUser.getSelectedRow() != -1) {
                tendangnhap = model.getValueAt(tblUser.getSelectedRow(), 1).toString();
            }
        });

        btnSua.addActionListener(e -> suaTaiKhoan());
        btnXoa.addActionListener(e -> xoaTaiKhoan());
    }

    private void loadTable() {
        model.setRowCount(0);
        BLL.BLL_dodulieu_TaiKhoan.dodulieu(tblUser);
    }

    private void suaTaiKhoan() {
        if (tblUser.getSelectedRow() == -1) {
            thongbao.thongbao("Chọn 1 tài khoản để sửa", "Thông báo");
            return;
        }

        GUI_suataikhoan frm = new GUI_suataikhoan();
        frm.setVisible(true);
    }

    private void xoaTaiKhoan() {
        int[] rows = tblUser.getSelectedRows();
        if (rows.length == 0) {
            thongbao.thongbao("Chọn ít nhất 1 tài khoản để xóa", "Thông báo");
            return;
        }

        int nutbam = JOptionPane.showConfirmDialog(
                this,
                "Bạn chắc chắn muốn xóa?",
                "Xóa",
                JOptionPane.YES_NO_OPTION
        );

        if (nutbam == JOptionPane.YES_OPTION) {
            for (int row : rows) {
                String user = model.getValueAt(row, 1).toString();
                DAO.DAO_user.xoaUser(user);
            }
            loadTable();
        }
    }
}

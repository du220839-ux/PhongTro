package GUI;

import DTO.DTO_NV;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GUI_nhanvien extends JPanel {

    private JTextField txtTen, txtNgaySinh, txtSDT, txtNgayLam, txtLuong, txtDiaChi, txtGhiChu, txtTimKiem;
    private JComboBox<String> cboGioiTinh;
    private JTable tblNhanVien;
    private DefaultTableModel model;

    private JButton btnThem, btnXoa, btnSua;

    private String maNV = null;

    public GUI_nhanvien() {
        setLayout(new BorderLayout(10, 10));
        initUI();
        loadTable();
    }

    private void initUI() {
        // ===== TITLE =====
        JLabel lblTitle = new JLabel("Quản lý nhân viên", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        add(lblTitle, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel pnlForm = new JPanel(new GridLayout(8, 2, 10, 10));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));

        txtTen = new JTextField();
        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ", "Khác"});
        txtNgaySinh = new JTextField();
        txtSDT = new JTextField();
        txtNgayLam = new JTextField();
        txtLuong = new JTextField();
        txtDiaChi = new JTextField();
        txtGhiChu = new JTextField();

        pnlForm.add(new JLabel("Tên nhân viên:"));
        pnlForm.add(txtTen);

        pnlForm.add(new JLabel("Giới tính:"));
        pnlForm.add(cboGioiTinh);

        pnlForm.add(new JLabel("Ngày sinh:"));
        pnlForm.add(txtNgaySinh);

        pnlForm.add(new JLabel("Số điện thoại:"));
        pnlForm.add(txtSDT);

        pnlForm.add(new JLabel("Ngày làm:"));
        pnlForm.add(txtNgayLam);

        pnlForm.add(new JLabel("Lương:"));
        pnlForm.add(txtLuong);

        pnlForm.add(new JLabel("Địa chỉ:"));
        pnlForm.add(txtDiaChi);

        pnlForm.add(new JLabel("Ghi chú:"));
        pnlForm.add(txtGhiChu);

        // ===== BUTTONS =====
        JPanel pnlButtons = new JPanel(new GridLayout(3, 1, 10, 10));
        pnlButtons.setBorder(BorderFactory.createTitledBorder("Chức năng"));

        btnThem = new JButton("Thêm");
        btnXoa = new JButton("Xóa");
        btnSua = new JButton("Sửa");
        btnSua.setEnabled(false);

        pnlButtons.add(btnThem);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnSua);

        JPanel pnlCenter = new JPanel(new BorderLayout(10, 10));
        pnlCenter.add(pnlForm, BorderLayout.CENTER);
        pnlCenter.add(pnlButtons, BorderLayout.EAST);

        add(pnlCenter, BorderLayout.CENTER);

        // ===== TABLE + SEARCH =====
        JPanel pnlBottom = new JPanel(new BorderLayout(5, 5));

        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlSearch.add(new JLabel("Tìm kiếm:"));
        txtTimKiem = new JTextField(20);
        pnlSearch.add(txtTimKiem);

        model = new DefaultTableModel(new String[]{
                "STT", "Mã NV", "Tên", "Giới tính", "Ngày sinh",
                "SĐT", "Ngày làm", "Lương", "Địa chỉ", "Ghi chú"
        }, 0);

        tblNhanVien = new JTable(model);
        JScrollPane scroll = new JScrollPane(tblNhanVien);

        pnlBottom.add(pnlSearch, BorderLayout.NORTH);
        pnlBottom.add(scroll, BorderLayout.CENTER);

        add(pnlBottom, BorderLayout.SOUTH);

        // ===== EVENTS =====
        btnThem.addActionListener(e -> themNV());
        btnXoa.addActionListener(e -> xoaNV());
        btnSua.addActionListener(e -> suaNV());

        tblNhanVien.getSelectionModel().addListSelectionListener(e -> chonDong());

        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                timKiem();
            }
        });
    }

    // ================== LOGIC ==================

    private void loadTable() {
        model.setRowCount(0);
        BLL.BLL_dodulieuNV.dodulieuNV(tblNhanVien);
    }

    private void themNV() {
        DTO_NV nv = new DTO_NV();
        nv.setTen(txtTen.getText());
        nv.setGioitinh(cboGioiTinh.getSelectedItem().toString());
        nv.setNgaysinh(txtNgaySinh.getText());
        nv.setSdt(txtSDT.getText());
        nv.setNgaylam(txtNgayLam.getText());
        nv.setLuong(BLL.ChuyenDoi.ChuyenSangSo(txtLuong.getText()));
        nv.setDiachi(txtDiaChi.getText());
        nv.setGhichu(txtGhiChu.getText());

        if (BLL.BLL_NV.ktNV(nv)) {
            DAO.DAO_nhanvien.themNV(nv);
            loadTable();
            lamMoi();
            JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
        }
    }

    private void xoaNV() {
        int[] rows = tblNhanVien.getSelectedRows();
        if (rows.length == 0) {
            JOptionPane.showMessageDialog(this, "Chọn nhân viên cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (int row : rows) {
                int ma = Integer.parseInt(model.getValueAt(row, 1).toString());
                DAO.DAO_nhanvien.xoaNV(ma);
            }
            loadTable();
            lamMoi();
        }
    }

    private void suaNV() {
        if (maNV == null) {
            JOptionPane.showMessageDialog(this, "Chọn 1 nhân viên để sửa!");
            return;
        }

        DTO_NV nv = new DTO_NV();
        nv.setTen(txtTen.getText());
        nv.setGioitinh(cboGioiTinh.getSelectedItem().toString());
        nv.setNgaysinh(txtNgaySinh.getText());
        nv.setSdt(txtSDT.getText());
        nv.setNgaylam(txtNgayLam.getText());
        nv.setLuong(BLL.ChuyenDoi.ChuyenSangSo(txtLuong.getText()));
        nv.setDiachi(txtDiaChi.getText());
        nv.setGhichu(txtGhiChu.getText());

        if (BLL.BLL_NV.ktNV_sua(nv)) {
            DAO.DAO_nhanvien.suaNV(nv, maNV);
            loadTable();
            lamMoi();
            JOptionPane.showMessageDialog(this, "Sửa nhân viên thành công!");
        }
    }

    private void chonDong() {
        int row = tblNhanVien.getSelectedRow();
        if (row == -1) {
            btnSua.setEnabled(false);
            maNV = null;
            return;
        }

        btnSua.setEnabled(true);

        txtTen.setText(model.getValueAt(row, 2).toString());
        cboGioiTinh.setSelectedItem(model.getValueAt(row, 3));
        txtNgaySinh.setText(model.getValueAt(row, 4).toString());
        txtSDT.setText(model.getValueAt(row, 5).toString());
        txtNgayLam.setText(model.getValueAt(row, 6).toString());
        txtLuong.setText(model.getValueAt(row, 7).toString());
        txtDiaChi.setText(model.getValueAt(row, 8).toString());
        txtGhiChu.setText(model.getValueAt(row, 9).toString());

        maNV = model.getValueAt(row, 1).toString();
    }

    private void timKiem() {
        String tuKhoa = txtTimKiem.getText();
        BLL.BLL_dodulieuNV.dodulieuNV_Timkiem(tblNhanVien, tuKhoa);
    }

    private void lamMoi() {
        txtTen.setText("");
        txtNgaySinh.setText("");
        txtSDT.setText("");
        txtNgayLam.setText("");
        txtLuong.setText("");
        txtDiaChi.setText("");
        txtGhiChu.setText("");
        maNV = null;
        btnSua.setEnabled(false);
    }
}

package GUI;

import BLL.BLL_KhachHang;
import DTO.DTO_KhachHang;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

public class GUI_khachhang extends JPanel {

    private JTextField txtTen, txtSDT, txtCMND, txtTuoi, txtTimKiem;
    private JComboBox<String> cboGioiTinh;
    private JTable tblKH;
    private DefaultTableModel model;

    private int maKHDangChon = -1;

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(230, 126, 34);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_khachhang() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND_COLOR);
        initUI();
        loadTable();
    }

    private void initUI() {

        // ===== TITLE PANEL =====
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(PRIMARY_COLOR);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitle = new JLabel("QUẢN LÝ KHÁCH HÀNG");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT =====
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===== FORM PANEL =====
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.NORTH);

        // ===== SEARCH & TABLE PANEL =====
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = createButtonPanel();
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1, true));
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Create input fields
        txtTen = createStyledTextField();
        txtTuoi = createStyledTextField();
        txtSDT = createStyledTextField();
        txtCMND = createStyledTextField();

        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ", "Khác"});
        styleComboBox(cboGioiTinh);

        // Create labels
        JLabel lblTen = createStyledLabel("Tên khách hàng:");
        JLabel lblTuoi = createStyledLabel("Tuổi:");
        JLabel lblSDT = createStyledLabel("Số điện thoại:");
        JLabel lblCMND = createStyledLabel("CMND/CCCD:");
        JLabel lblGioiTinh = createStyledLabel("Giới tính:");

        // Layout configuration
        layout.setHorizontalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblTen)
                .addComponent(lblSDT))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(txtTen, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addComponent(txtSDT, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblTuoi)
                .addComponent(lblCMND))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(txtTuoi, GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addComponent(txtCMND, GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblGioiTinh))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(cboGioiTinh, GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblTen)
                .addComponent(txtTen, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblTuoi)
                .addComponent(txtTuoi, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblGioiTinh)
                .addComponent(cboGioiTinh, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblSDT)
                .addComponent(txtSDT, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblCMND)
                .addComponent(txtCMND, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        );

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);

        // ===== SEARCH PANEL =====
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JLabel lblSearch = new JLabel("🔍 Tìm kiếm:");
        lblSearch.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSearch.setForeground(TEXT_COLOR);

        txtTimKiem = createStyledTextField();
        txtTimKiem.setPreferredSize(new Dimension(300, 35));

        searchPanel.add(lblSearch, BorderLayout.WEST);
        searchPanel.add(txtTimKiem, BorderLayout.CENTER);

        panel.add(searchPanel, BorderLayout.NORTH);

        // ===== TABLE PANEL =====
        JPanel tblPanel = new JPanel(new BorderLayout(10, 10));
        tblPanel.setBackground(Color.WHITE);
        tblPanel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        tblPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{
                "Mã KH", "Tên khách hàng", "Tuổi", "Giới tính", "Số điện thoại", "CMND/CCCD"
        }, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { 
                return false; 
            }
        };

        tblKH = new JTable(model);
        tblKH.setRowHeight(32);
        tblKH.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblKH.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblKH.getTableHeader().setBackground(PRIMARY_COLOR);
        tblKH.getTableHeader().setForeground(Color.WHITE);
        tblKH.setSelectionBackground(PRIMARY_LIGHT);
        tblKH.setSelectionForeground(Color.WHITE);
        tblKH.setGridColor(LIGHT_GRAY);
        tblKH.setShowGrid(true);
        tblKH.setIntercellSpacing(new Dimension(1, 1));

        // Center align table cells
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblKH.getColumnCount(); i++) {
            tblKH.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Adjust column widths
        tblKH.getColumnModel().getColumn(0).setPreferredWidth(50);
        tblKH.getColumnModel().getColumn(1).setPreferredWidth(150);
        tblKH.getColumnModel().getColumn(2).setPreferredWidth(50);
        tblKH.getColumnModel().getColumn(3).setPreferredWidth(80);
        tblKH.getColumnModel().getColumn(4).setPreferredWidth(120);
        tblKH.getColumnModel().getColumn(5).setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(tblKH);
        scrollPane.setBorder(new LineBorder(LIGHT_GRAY, 1));
        tblPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(tblPanel, BorderLayout.CENTER);

        // ===== EVENTS =====
        tblKH.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());

        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { 
                timKiem(); 
            }
            @Override
            public void removeUpdate(DocumentEvent e) { 
                timKiem(); 
            }
            @Override
            public void changedUpdate(DocumentEvent e) { 
                timKiem(); 
            }
        });

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 8, 10);
        panel.setLayout(layout);

        JButton btnThem = createStyledButton("+ Thêm", SUCCESS_COLOR);
        JButton btnSua = createStyledButton("✓ Sửa", PRIMARY_COLOR);
        JButton btnXoa = createStyledButton("✕ Xóa", DANGER_COLOR);
        JButton btnLamMoi = createStyledButton("↻ Làm mới", new Color(149, 165, 166));

        panel.add(btnThem);
        panel.add(btnSua);
        panel.add(btnXoa);
        panel.add(btnLamMoi);

        // ===== EVENTS =====
        btnThem.addActionListener(e -> themKH());
        btnSua.addActionListener(e -> suaKH());
        btnXoa.addActionListener(e -> xoaKH());
        btnLamMoi.addActionListener(e -> lamMoi());

        return panel;
    }

    // ===== STYLING HELPERS =====
    private JTextField createStyledTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tf.setBorder(new LineBorder(LIGHT_GRAY, 1));
        tf.setPreferredSize(new Dimension(200, 35));
        tf.setForeground(TEXT_COLOR);
        return tf;
    }

    private JLabel createStyledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(TEXT_COLOR);
        return lbl;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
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

    private void styleComboBox(JComboBox<String> cmb) {
        cmb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmb.setBackground(Color.WHITE);
        cmb.setForeground(TEXT_COLOR);
        cmb.setBorder(new LineBorder(LIGHT_GRAY, 1));
        cmb.setPreferredSize(new Dimension(150, 35));
    }

    private Color brightenColor(Color color) {
        return new Color(
            Math.min(color.getRed() + 30, 255),
            Math.min(color.getGreen() + 30, 255),
            Math.min(color.getBlue() + 30, 255)
        );
    }

    // ================= LOAD TABLE =================
    private void loadTable() {
        model.setRowCount(0);
        for (DTO_KhachHang kh : BLL_KhachHang.getAllKhachHang()) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getHoTen(),
                    kh.getTuoi(),
                    kh.getGioiTinh(),
                    kh.getDienThoai(),
                    kh.getSoCCCD()
            });
        }
    }

    // ================= CRUD OPERATIONS =================
    private void themKH() {
        try {
            String hoTen = txtTen.getText().trim();
            if (hoTen.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            DTO_KhachHang kh = getFormData();
            if (BLL_KhachHang.insert(kh)) {
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho tuổi!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaKH() {
        if (maKHDangChon == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để sửa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String hoTen = txtTen.getText().trim();
            if (hoTen.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            DTO_KhachHang kh = getFormData();
            kh.setMaKH(maKHDangChon);

            if (BLL_KhachHang.update(kh)) {
                JOptionPane.showMessageDialog(this, "Cập nhật khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật khách hàng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho tuổi!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaKH() {
        if (maKHDangChon == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa khách hàng này?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            try {
                if (BLL_KhachHang.delete(maKHDangChon)) {
                    JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                    loadTable();
                    lamMoi();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa khách hàng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ================= HELPER METHODS =================
    private DTO_KhachHang getFormData() {
        DTO_KhachHang kh = new DTO_KhachHang();
        kh.setHoTen(txtTen.getText().trim());
        kh.setTuoi(Integer.parseInt(txtTuoi.getText().trim()));
        kh.setGioiTinh(cboGioiTinh.getSelectedItem().toString());
        kh.setDienThoai(txtSDT.getText().trim());
        kh.setSoCCCD(txtCMND.getText().trim());

        kh.setMaloaiKH(1); // Default category
        kh.setGhiChu("");

        return kh;
    }

    private void fillFormFromTable() {
        int row = tblKH.getSelectedRow();
        if (row == -1) return;

        maKHDangChon = Integer.parseInt(model.getValueAt(row, 0).toString());
        txtTen.setText(model.getValueAt(row, 1).toString());
        txtTuoi.setText(model.getValueAt(row, 2).toString());
        cboGioiTinh.setSelectedItem(model.getValueAt(row, 3).toString());
        txtSDT.setText(model.getValueAt(row, 4).toString());
        txtCMND.setText(model.getValueAt(row, 5).toString());
    }

    private void lamMoi() {
        maKHDangChon = -1;
        txtTen.setText("");
        txtTuoi.setText("");
        txtSDT.setText("");
        txtCMND.setText("");
        cboGioiTinh.setSelectedIndex(0);
        tblKH.clearSelection();
        txtTimKiem.setText("");
    }

    private void timKiem() {
        model.setRowCount(0);
        for (DTO_KhachHang kh : BLL_KhachHang.search(txtTimKiem.getText())) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getHoTen(),
                    kh.getTuoi(),
                    kh.getGioiTinh(),
                    kh.getDienThoai(),
                    kh.getSoCCCD()
            });
        }
    }
}

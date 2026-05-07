package GUI;

import BLL.BLL_HopDongBLL;
import BLL.BLL_KhachHang;
import BLL.BLL_phong;
import DTO.DTO_HopDong;
import DTO.DTO_KhachHang;
import DTO.DTO_phong;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import util.CurrencyUtil;

public class GUI_hopdong extends JPanel {

    private JComboBox<DTO_phong> cboPhong;
    private JComboBox<DTO_KhachHang> cboKH;

    private JTextField txtGiaThue, txtTienCoc;
    private JSpinner spNgayBD, spNgayKT;

    private JTable tblHopDong;
    private DefaultTableModel model;

    private final BLL_HopDongBLL bllHopDong = new BLL_HopDongBLL();
    private final BLL_phong bllPhong = new BLL_phong();
    // Demo: giả sử admin = NV có mã = 1
    private final int maNV_DangNhap = 3;

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_hopdong() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND_COLOR);
        initUI();
        loadComboPhongTrong();
        loadComboKH();
        loadTable();
    }

    private void initUI() {
        // ===== TITLE PANEL =====
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(PRIMARY_COLOR);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitle = new JLabel("QUẢN LÝ HỢP ĐỒNG");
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

        // ===== TABLE PANEL =====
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
        cboPhong = new JComboBox<>();
        cboKH = new JComboBox<>();
        styleComboBox(cboPhong);
        styleComboBox(cboKH);

        txtGiaThue = createStyledTextField();
        txtGiaThue.setEditable(false);

        txtTienCoc = createStyledTextField();

        spNgayBD = new JSpinner(new SpinnerDateModel());
        spNgayBD.setEditor(new JSpinner.DateEditor(spNgayBD, "yyyy-MM-dd"));
        styleSpinner(spNgayBD);

        spNgayKT = new JSpinner(new SpinnerDateModel());
        spNgayKT.setEditor(new JSpinner.DateEditor(spNgayKT, "yyyy-MM-dd"));
        styleSpinner(spNgayKT);

        // Create labels
        JLabel lblPhong = createStyledLabel("Phòng trống:");
        JLabel lblKH = createStyledLabel("Khách hàng:");
        JLabel lblNgayBD = createStyledLabel("Ngày bắt đầu:");
        JLabel lblNgayKT = createStyledLabel("Ngày kết thúc:");
        JLabel lblGiaThue = createStyledLabel("Giá thuê (VNĐ):");
        JLabel lblTienCoc = createStyledLabel("Tiền cọc (VNĐ):");

        // Layout configuration
        layout.setHorizontalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblPhong)
                .addComponent(lblNgayBD)
                .addComponent(lblGiaThue))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(cboPhong, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addComponent(spNgayBD, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addComponent(txtGiaThue, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblKH)
                .addComponent(lblNgayKT)
                .addComponent(lblTienCoc))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(cboKH, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addComponent(spNgayKT, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addComponent(txtTienCoc, GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblPhong)
                .addComponent(cboPhong, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblKH)
                .addComponent(cboKH, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblNgayBD)
                .addComponent(spNgayBD, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblNgayKT)
                .addComponent(spNgayKT, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblGiaThue)
                .addComponent(txtGiaThue, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblTienCoc)
                .addComponent(txtTienCoc, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        );

        // Event listeners
        cboPhong.addActionListener(e -> autoFillGiaPhong());

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{
                "Mã HD", "Mã KH", "Mã Phòng",
                "Ngày BD", "Ngày KT",
                "Giá thuê", "Tiền cọc"
        }, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tblHopDong = new JTable(model);
        tblHopDong.setRowHeight(32);
        tblHopDong.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblHopDong.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblHopDong.getTableHeader().setBackground(PRIMARY_COLOR);
        tblHopDong.getTableHeader().setForeground(Color.WHITE);
        tblHopDong.setSelectionBackground(PRIMARY_LIGHT);
        tblHopDong.setSelectionForeground(Color.WHITE);
        tblHopDong.setGridColor(LIGHT_GRAY);
        tblHopDong.setShowGrid(true);
        tblHopDong.setIntercellSpacing(new Dimension(1, 1));

        // Center align table cells
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblHopDong.getColumnCount(); i++) {
            tblHopDong.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Adjust column widths
        tblHopDong.getColumnModel().getColumn(0).setPreferredWidth(50);
        tblHopDong.getColumnModel().getColumn(1).setPreferredWidth(50);
        tblHopDong.getColumnModel().getColumn(2).setPreferredWidth(60);
        tblHopDong.getColumnModel().getColumn(3).setPreferredWidth(80);
        tblHopDong.getColumnModel().getColumn(4).setPreferredWidth(80);
        tblHopDong.getColumnModel().getColumn(5).setPreferredWidth(100);
        tblHopDong.getColumnModel().getColumn(6).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(tblHopDong);
        scrollPane.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 8, 10);
        panel.setLayout(layout);

        JButton btnThem = createStyledButton("+ Lập hợp đồng", SUCCESS_COLOR);
        JButton btnXem = createStyledButton("👁 Xem hợp đồng", PRIMARY_COLOR);
        JButton btnLamMoi = createStyledButton("↻ Làm mới", new Color(149, 165, 166));

        panel.add(btnThem);
        panel.add(btnXem);
        panel.add(btnLamMoi);

        // ===== EVENTS =====
        btnThem.addActionListener(e -> themHopDong());
        btnXem.addActionListener(e -> xemHopDong());
        btnLamMoi.addActionListener(e -> loadAll());

        return panel;
    }

    // ===== STYLING HELPERS =====
    private JTextField createStyledTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tf.setBorder(new LineBorder(LIGHT_GRAY, 1));
        tf.setPreferredSize(new Dimension(220, 35));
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

    private void styleComboBox(JComboBox<?> cmb) {
        cmb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmb.setBackground(Color.WHITE);
        cmb.setForeground(TEXT_COLOR);
        cmb.setBorder(new LineBorder(LIGHT_GRAY, 1));
        cmb.setPreferredSize(new Dimension(220, 35));
    }

    private void styleSpinner(JSpinner spinner) {
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        spinner.setBorder(new LineBorder(LIGHT_GRAY, 1));
        spinner.setPreferredSize(new Dimension(220, 35));
    }

    private Color brightenColor(Color color) {
        return new Color(
            Math.min(color.getRed() + 30, 255),
            Math.min(color.getGreen() + 30, 255),
            Math.min(color.getBlue() + 30, 255)
        );
    }

    // ================= LOAD COMBO =================

    private void loadComboPhongTrong() {
        cboPhong.removeAllItems();
        for (DTO_phong p : bllPhong.getPhongTrong()) {
            cboPhong.addItem(p);
        }
    }

    private void loadComboKH() {
        cboKH.removeAllItems();
        for (DTO_KhachHang kh : BLL_KhachHang.getAllKhachHang()) {
            cboKH.addItem(kh);
        }
    }

    private void autoFillGiaPhong() {
        DTO_phong p = (DTO_phong) cboPhong.getSelectedItem();
        if (p != null) {
            txtGiaThue.setText(CurrencyUtil.formatVNDNumber(p.getGia()));
        }
    }

    // ================= LOAD TABLE =================

    private void loadTable() {
        model.setRowCount(0);
        for (DTO_HopDong hd : bllHopDong.getAllHopDong()) {
            model.addRow(new Object[]{
                    hd.getMaHopDong(),
                    hd.getMaKH(),
                    hd.getMaPhong(),
                    hd.getNgayBatDau(),
                    hd.getNgayKetThuc(),
                    CurrencyUtil.formatVNDNumber(hd.getGiaThue()),
                    CurrencyUtil.formatVNDNumber(hd.getTienCoc())
            });
        }
    }

    private void loadAll() {
        loadComboPhongTrong();
        loadComboKH();
        loadTable();
    }

    // ================= THÊM HỢP ĐỒNG =================

    private void themHopDong() {
        try {
            DTO_phong phong = (DTO_phong) cboPhong.getSelectedItem();
            DTO_KhachHang kh = (DTO_KhachHang) cboKH.getSelectedItem();

            if (phong == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (kh == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String tienCocTxt = txtTienCoc.getText().trim();
            if (tienCocTxt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tiền cọc", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double tienCoc = CurrencyUtil.parseVND(tienCocTxt);

            // Validate dates
            java.util.Date bdDate = (java.util.Date) spNgayBD.getValue();
            java.util.Date ktDate = (java.util.Date) spNgayKT.getValue();

            if (bdDate.after(ktDate)) {
                JOptionPane.showMessageDialog(this, "Ngày bắt đầu phải trước ngày kết thúc", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            DTO_HopDong hd = new DTO_HopDong();
            hd.setMaPhong(phong.getMaphong());
            hd.setMaKH(kh.getMaKH());
            hd.setMaNV(maNV_DangNhap);
            hd.setNgayBatDau(new Date(bdDate.getTime()));
            hd.setNgayKetThuc(new Date(ktDate.getTime()));
            hd.setGiaThue(CurrencyUtil.parseVND(txtGiaThue.getText()));
            hd.setTienCoc(tienCoc);

            if (bllHopDong.themHopDong(hd)) {
                JOptionPane.showMessageDialog(this, "Lập hợp đồng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadAll();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Lập hợp đồng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho tiền cọc!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtTienCoc.setText("");
        cboPhong.setSelectedIndex(-1);
        cboKH.setSelectedIndex(-1);
    }

    // ================= XEM HỢP ĐỒNG =================

    private void xemHopDong() {
        int selectedRow = tblHopDong.getSelectedRow();
        
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hợp đồng cần xem", 
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int maHD = (int) model.getValueAt(selectedRow, 0);
            
            // Get contract details
            DTO_HopDong hopDong = bllHopDong.getHopDongById(maHD);
            if (hopDong == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy hợp đồng", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Get customer info
            DTO_KhachHang khachHang = BLL_KhachHang.getKhachHangById(hopDong.getMaKH());
            
            // Get room info
            DTO_phong phong = bllPhong.getPhongById(hopDong.getMaPhong());

            // Open contract form
            GUI_HopDongForm contractForm = new GUI_HopDongForm(hopDong, khachHang, phong);
            contractForm.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}

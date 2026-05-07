package GUI;

import BLL.BLL_phong;
import DTO.DTO_phong;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import util.CurrencyUtil;

public class GUI_phong extends JPanel {

    private JTable tblPhong;
    private DefaultTableModel model;

    private JTextField txtTenPhong, txtDienTich, txtGia, txtGhiChu;
    private JComboBox<String> cboTrangThai;
    private JComboBox<String> cboTrangThaiNhanh;

    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnSuaTrangThai;

    private int maPhongDangChon = -1;
    private final BLL_phong bll = new BLL_phong();

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(230, 126, 34);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_phong() {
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
        
        JLabel lblTitle = new JLabel("QUẢN LÝ PHÒNG TRỌ");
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
        txtTenPhong = createStyledTextField();
        txtDienTich = createStyledTextField();
        txtGia = createStyledTextField();
        txtGhiChu = createStyledTextField();

        cboTrangThai = new JComboBox<>(new String[]{
                "Trống", "Đang thuê", "Bảo trì"
        });
        styleComboBox(cboTrangThai);

        // Create labels
        JLabel lblTenPhong = createStyledLabel("Tên phòng:");
        JLabel lblDienTich = createStyledLabel("Diện tích (m²):");
        JLabel lblGia = createStyledLabel("Giá thuê (VNĐ):");
        JLabel lblTrangThai = createStyledLabel("Trạng thái:");
        JLabel lblGhiChu = createStyledLabel("Ghi chú:");

        // Layout configuration
        layout.setHorizontalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblTenPhong)
                .addComponent(lblDienTich)
                .addComponent(lblGia))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(txtTenPhong, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(txtDienTich, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(txtGia, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lblTrangThai)
                .addComponent(lblGhiChu))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                .addComponent(cboTrangThai, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(txtGhiChu, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblTenPhong)
                .addComponent(txtTenPhong, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblTrangThai)
                .addComponent(cboTrangThai, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblDienTich)
                .addComponent(txtDienTich, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                .addComponent(lblGhiChu)
                .addComponent(txtGhiChu, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblGia)
                .addComponent(txtGia, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        );

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{
                "Mã", "Tên phòng", "Diện tích", "Giá", "Trạng thái", "Ghi chú"
        }, 0);

        tblPhong = new JTable(model);
        tblPhong.setRowHeight(32);
        tblPhong.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblPhong.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblPhong.getTableHeader().setBackground(PRIMARY_COLOR);
        tblPhong.getTableHeader().setForeground(Color.WHITE);
        tblPhong.setSelectionBackground(PRIMARY_LIGHT);
        tblPhong.setSelectionForeground(Color.WHITE);
        tblPhong.setGridColor(LIGHT_GRAY);
        tblPhong.setShowGrid(true);
        tblPhong.setIntercellSpacing(new Dimension(1, 1));

        // Center align table cells
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblPhong.getColumnCount(); i++) {
            tblPhong.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Adjust column widths
        tblPhong.getColumnModel().getColumn(0).setPreferredWidth(40);
        tblPhong.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblPhong.getColumnModel().getColumn(2).setPreferredWidth(60);
        tblPhong.getColumnModel().getColumn(3).setPreferredWidth(80);
        tblPhong.getColumnModel().getColumn(4).setPreferredWidth(80);
        tblPhong.getColumnModel().getColumn(5).setPreferredWidth(150);

        JScrollPane scrollPane = new JScrollPane(tblPhong);
        scrollPane.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        // ===== EVENTS =====
        tblPhong.getSelectionModel().addListSelectionListener(e -> fillForm());

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 8, 10);
        panel.setLayout(layout);

        btnThem = createStyledButton("+ Thêm", SUCCESS_COLOR);
        btnSua = createStyledButton("Sửa", PRIMARY_COLOR);
        btnXoa = createStyledButton("✕ Xóa", DANGER_COLOR);
        btnLamMoi = createStyledButton("↻ Làm mới", new Color(149, 165, 166));

        cboTrangThaiNhanh = new JComboBox<>(new String[]{
                "Trống", "Đang thuê", "Bảo trì"
        });
        styleComboBox(cboTrangThaiNhanh);
        
        btnSuaTrangThai = createStyledButton("Đổi trạng thái", WARNING_COLOR);

        panel.add(btnThem);
        panel.add(btnSua);
        panel.add(btnXoa);
        panel.add(btnLamMoi);
        
        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setPreferredSize(new Dimension(2, 35));
        panel.add(sep);
        
        JLabel lblStatus = new JLabel("Trạng thái:");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setForeground(TEXT_COLOR);
        panel.add(lblStatus);
        panel.add(cboTrangThaiNhanh);
        panel.add(btnSuaTrangThai);

        // ===== EVENTS =====
        btnThem.addActionListener(e -> themPhong());
        btnSua.addActionListener(e -> suaPhong());
        btnXoa.addActionListener(e -> xoaPhong());
        btnLamMoi.addActionListener(e -> lamMoi());
        btnSuaTrangThai.addActionListener(e -> suaTrangThaiNhanh());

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
        cmb.setPreferredSize(new Dimension(200, 35));
    }

    private Color brightenColor(Color color) {
        return new Color(
            Math.min(color.getRed() + 30, 255),
            Math.min(color.getGreen() + 30, 255),
            Math.min(color.getBlue() + 30, 255)
        );
    }

    // ================= LOAD TABLE =================
    private void loadTable(){
        model.setRowCount(0);
        for(DTO_phong p : bll.getAll()){
            model.addRow(new Object[]{
                    p.getMaphong(),
                    p.getTenPhong(),
                    p.getDientich(),
                    CurrencyUtil.formatVNDNumber(p.getGia()),
                    p.getTrangthai(),
                    p.getGhichu()
            });
        }
    }

    private DTO_phong getForm(){
        DTO_phong p = new DTO_phong();
        p.setTenPhong(txtTenPhong.getText());
        p.setDientich(Integer.parseInt(txtDienTich.getText()));
        p.setGia(CurrencyUtil.parseVND(txtGia.getText()));
        p.setTrangthai(cboTrangThai.getSelectedItem().toString());
        p.setGhichu(txtGhiChu.getText());
        return p;
    }

    private void fillForm(){
        int row = tblPhong.getSelectedRow();
        if(row==-1) return;

        maPhongDangChon = Integer.parseInt(model.getValueAt(row,0).toString());
        txtTenPhong.setText(model.getValueAt(row,1).toString());
        txtDienTich.setText(model.getValueAt(row,2).toString());
        txtGia.setText(model.getValueAt(row,3).toString());
        cboTrangThai.setSelectedItem(model.getValueAt(row,4).toString());
        txtGhiChu.setText(model.getValueAt(row,5).toString());
    }

    // ================= ACTION =================
    private void themPhong(){
        try{
            String tenPhong = txtTenPhong.getText().trim();
            if(tenPhong.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phòng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if(bll.themPhong(getForm())){
                JOptionPane.showMessageDialog(this, "Thêm phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm phòng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }catch(RuntimeException e){
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaPhong(){
        if(maPhongDangChon==-1){
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng để sửa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try{
            String tenPhong = txtTenPhong.getText().trim();
            if(tenPhong.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phòng", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            DTO_phong p = getForm();
            p.setMaphong(maPhongDangChon);
            if(bll.capNhatPhong(p)){
                JOptionPane.showMessageDialog(this, "Cập nhật phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật phòng thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }catch(RuntimeException e){
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaPhong(){
        if(maPhongDangChon==-1){
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng để xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int option = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa phòng này?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        
        if(option == JOptionPane.YES_OPTION){
            try {
                bll.xoaPhong(maPhongDangChon);
                JOptionPane.showMessageDialog(this, "Xóa phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                lamMoi();
            } catch(RuntimeException e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void suaTrangThaiNhanh(){
        if(maPhongDangChon==-1){
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng trước", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tt = cboTrangThaiNhanh.getSelectedItem().toString();
        if(bll.capNhatTrangThai(maPhongDangChon, tt)){
            JOptionPane.showMessageDialog(this, "Đã cập nhật trạng thái phòng!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật trạng thái thất bại", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void lamMoi(){
        maPhongDangChon=-1;
        txtTenPhong.setText("");
        txtDienTich.setText("");
        txtGia.setText("");
        txtGhiChu.setText("");
        cboTrangThai.setSelectedIndex(0);
        cboTrangThaiNhanh.setSelectedIndex(0);
        tblPhong.clearSelection();
    }
}

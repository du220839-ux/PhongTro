package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class GUI_taikhoan extends JPanel {

    private JTable tblUser;
    private DefaultTableModel model;
    private JTextField txtTimKiem;

    public static String tendangnhap;

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_taikhoan() {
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
        
        JLabel lblTitle = new JLabel("QUẢN LÝ TÀI KHOẢN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT =====
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===== SEARCH & TABLE PANEL =====
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = createButtonPanel();
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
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
                "STT", "Tên đăng nhập", "Họ và tên", "Email"
        }, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { 
                return false; 
            }
        };

        tblUser = new JTable(model);
        tblUser.setRowHeight(32);
        tblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblUser.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblUser.getTableHeader().setBackground(PRIMARY_COLOR);
        tblUser.getTableHeader().setForeground(Color.WHITE);
        tblUser.setSelectionBackground(PRIMARY_LIGHT);
        tblUser.setSelectionForeground(Color.WHITE);
        tblUser.setGridColor(LIGHT_GRAY);
        tblUser.setShowGrid(true);
        tblUser.setIntercellSpacing(new Dimension(1, 1));

        // Center align table cells
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblUser.getColumnCount(); i++) {
            tblUser.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Adjust column widths
        tblUser.getColumnModel().getColumn(0).setPreferredWidth(50);
        tblUser.getColumnModel().getColumn(1).setPreferredWidth(150);
        tblUser.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblUser.getColumnModel().getColumn(3).setPreferredWidth(200);

        JScrollPane scrollPane = new JScrollPane(tblUser);
        scrollPane.setBorder(new LineBorder(LIGHT_GRAY, 1));
        tblPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(tblPanel, BorderLayout.CENTER);

        // ===== EVENTS =====
        tblUser.getSelectionModel().addListSelectionListener(e -> {
            if (tblUser.getSelectedRow() != -1) {
                tendangnhap = model.getValueAt(tblUser.getSelectedRow(), 1).toString();
            }
        });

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

        JButton btnSua = createStyledButton("Sửa", PRIMARY_COLOR);
        JButton btnXoa = createStyledButton("✕ Xóa", DANGER_COLOR);
        JButton btnLamMoi = createStyledButton("↻ Làm mới", new Color(149, 165, 166));

        panel.add(btnSua);
        panel.add(btnXoa);
        panel.add(btnLamMoi);

        // ===== EVENTS =====
        btnSua.addActionListener(e -> suaTaiKhoan());
        btnXoa.addActionListener(e -> xoaTaiKhoan());
        btnLamMoi.addActionListener(e -> {
            tblUser.clearSelection();
            txtTimKiem.setText("");
            loadTable();
        });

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

    private Color brightenColor(Color color) {
        return new Color(
            Math.min(color.getRed() + 30, 255),
            Math.min(color.getGreen() + 30, 255),
            Math.min(color.getBlue() + 30, 255)
        );
    }

    // ================== LOGIC ==================

    private void loadTable() {
        model.setRowCount(0);
        BLL.BLL_dodulieu_TaiKhoan.dodulieu(tblUser);
    }

    private void suaTaiKhoan() {
        if (tblUser.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản để sửa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            GUI_suataikhoan frm = new GUI_suataikhoan();
            frm.setVisible(true);
            
            // Reload table when the edit window is closed
            frm.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    loadTable();
                }
            });
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi mở form sửa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaTaiKhoan() {
        int[] rows = tblUser.getSelectedRows();
        if (rows.length == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa " + rows.length + " tài khoản?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);

        if (option == JOptionPane.YES_OPTION) {
            try {
                for (int row : rows) {
                    String user = model.getValueAt(row, 1).toString();
                    DAO.DAO_user.xoaUser(user);
                }
                loadTable();
                tblUser.clearSelection();
                JOptionPane.showMessageDialog(this, "Xóa tài khoản thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void timKiem() {
        String tuKhoa = txtTimKiem.getText().trim().toLowerCase();
        if (tuKhoa.isEmpty()) {
            loadTable();
            return;
        }

        model.setRowCount(0);
        int stt = 0;
        
        // Lấy toàn bộ data và filter
        DefaultTableModel tempModel = new DefaultTableModel(new String[]{
                "STT", "Tên đăng nhập", "Họ và tên", "Email"
        }, 0);
        BLL.BLL_dodulieu_TaiKhoan.dodulieu(tblUser);
        
        for (int i = 0; i < tblUser.getRowCount(); i++) {
            String tenDN = model.getValueAt(i, 1).toString().toLowerCase();
            String hoTen = model.getValueAt(i, 2).toString().toLowerCase();
            String email = model.getValueAt(i, 3).toString().toLowerCase();
            
            if (tenDN.contains(tuKhoa) || hoTen.contains(tuKhoa) || email.contains(tuKhoa)) {
                tempModel.addRow(new Object[]{
                    ++stt,
                    model.getValueAt(i, 1),
                    model.getValueAt(i, 2),
                    model.getValueAt(i, 3)
                });
            }
        }
        
        model.setRowCount(0);
        for (int i = 0; i < tempModel.getRowCount(); i++) {
            model.addRow(new Object[]{
                tempModel.getValueAt(i, 0),
                tempModel.getValueAt(i, 1),
                tempModel.getValueAt(i, 2),
                tempModel.getValueAt(i, 3)
            });
        }
    }
}

package GUI;

import BLL.BLL_ChiSoDienNuoc;
import BLL.BLL_HopDongBLL;
import DTO.DTO_ChiSoDienNuoc;
import DTO.DTO_HopDong;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class GUI_ChiSoDienNuoc extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private final BLL_ChiSoDienNuoc bll = new BLL_ChiSoDienNuoc();

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_ChiSoDienNuoc() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND_COLOR);
        initUI();
        loadTable();
    }

    // ================= INIT UI =================
    private void initUI() {
        // ===== TITLE PANEL =====
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(PRIMARY_COLOR);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitle = new JLabel("QUẢN LÝ CHỈ SỐ ĐIỆN/NƯỚC");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT =====
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===== TABLE PANEL =====
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = createButtonPanel();
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{
                "Mã CS", "Mã HĐ", "Tháng", "Năm",
                "Số cũ Điện", "Số mới Điện", "Lượng Điện",
                "Số cũ Nước", "Số mới Nước", "Lượng Nước", "Ngày ghi"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(LIGHT_GRAY);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));

        // Center align
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 8, 10);
        panel.setLayout(layout);

        JButton btnThemMoi = createStyledButton("+ Thêm mới", SUCCESS_COLOR);
        JButton btnChinhSua = createStyledButton("Chỉnh sửa", PRIMARY_COLOR);
        JButton btnXoa = createStyledButton("✕ Xóa", DANGER_COLOR);
        JButton btnReload = createStyledButton("↻ Tải lại", new Color(149, 165, 166));

        panel.add(btnThemMoi);
        panel.add(btnChinhSua);
        panel.add(btnXoa);
        panel.add(btnReload);

        // ===== EVENTS =====
        btnReload.addActionListener(e -> loadTable());
        btnThemMoi.addActionListener(e -> openThemMoi());
        btnChinhSua.addActionListener(e -> openChinhSua());
        btnXoa.addActionListener(e -> xoa());

        return panel;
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

    // ================= LOAD TABLE =================
    private void loadTable() {
        model.setRowCount(0);
        for (DTO_ChiSoDienNuoc cs : bll.getAll()) {
            model.addRow(new Object[]{
                    cs.getMaChiSo(),
                    cs.getMaHopDong(),
                    cs.getThang(),
                    cs.getNam(),
                    cs.getChiSoTruocDoDien(),
                    cs.getChiSoHienTaiDien(),
                    cs.getLuongDienTieuThu(),
                    cs.getChiSoTruocDoNuoc(),
                    cs.getChiSoHienTaiNuoc(),
                    cs.getLuongNuocTieuThu(),
                    cs.getNgayGhi()
            });
        }
    }

    // ================= THÊM MỚI =================
    private void openThemMoi() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                "Thêm chỉ số điện nước", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ====== FORM ======
        JComboBox<DTO_HopDong> cboHopDong = new JComboBox<>();
        cboHopDong.addItem(null);
        for (DTO_HopDong hd : new BLL_HopDongBLL().getHopDongHieuLuc()) {
            cboHopDong.addItem(hd);
        }

        LocalDate now = LocalDate.now();
        JTextField txtThang = new JTextField(String.valueOf(now.getMonthValue()));
        JTextField txtNam = new JTextField(String.valueOf(now.getYear()));

        JTextField txtChiSoCuDien = new JTextField("0");
        JTextField txtChiSoMoiDien = new JTextField("0");
        JTextField txtChiSoCuNuoc = new JTextField("0");
        JTextField txtChiSoMoiNuoc = new JTextField("0");

        form.add(new JLabel("Hợp đồng:"));
        form.add(cboHopDong);
        form.add(new JLabel("Tháng:"));
        form.add(txtThang);
        form.add(new JLabel("Năm:"));
        form.add(txtNam);
        form.add(new JLabel("Số chỉ cũ Điện:"));
        form.add(txtChiSoCuDien);
        form.add(new JLabel("Số chỉ mới Điện:"));
        form.add(txtChiSoMoiDien);
        form.add(new JLabel("Số chỉ cũ Nước:"));
        form.add(txtChiSoCuNuoc);
        form.add(new JLabel("Số chỉ mới Nước:"));
        form.add(txtChiSoMoiNuoc);

        dialog.add(form, BorderLayout.CENTER);

        JButton btnOK = new JButton("Lưu");
        JButton btnCancel = new JButton("Hủy");

        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBtn.add(btnOK);
        pnlBtn.add(btnCancel);
        dialog.add(pnlBtn, BorderLayout.SOUTH);

        btnCancel.addActionListener(e -> dialog.dispose());

        btnOK.addActionListener(e -> {
            try {
                DTO_HopDong hd = (DTO_HopDong) cboHopDong.getSelectedItem();
                if (hd == null) {
                    JOptionPane.showMessageDialog(dialog, "Vui lòng chọn hợp đồng!");
                    return;
                }

                int thang = Integer.parseInt(txtThang.getText());
                int nam = Integer.parseInt(txtNam.getText());

                if (bll.existsChiSo(hd.getMaHopDong(), thang, nam)) {
                    JOptionPane.showMessageDialog(dialog, "❌ Tháng này đã có chỉ số!");
                    return;
                }

                double chiSoCuDien = Double.parseDouble(txtChiSoCuDien.getText());
                double chiSoMoiDien = Double.parseDouble(txtChiSoMoiDien.getText());
                double chiSoCuNuoc = Double.parseDouble(txtChiSoCuNuoc.getText());
                double chiSoMoiNuoc = Double.parseDouble(txtChiSoMoiNuoc.getText());

                if (chiSoMoiDien < chiSoCuDien || chiSoMoiNuoc < chiSoCuNuoc) {
                    JOptionPane.showMessageDialog(dialog, "❌ Số mới phải lớn hơn số cũ!");
                    return;
                }

                DTO_ChiSoDienNuoc cs = new DTO_ChiSoDienNuoc(
                        hd.getMaHopDong(), thang, nam,
                        chiSoMoiDien, chiSoMoiNuoc,
                        chiSoCuDien, chiSoCuNuoc
                );

                if (bll.lapChiSo(cs)) {
                    JOptionPane.showMessageDialog(dialog, "✅ Ghi chỉ số thành công!");
                    dialog.dispose();
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(dialog, "❌ Ghi chỉ số thất bại!");
                }

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Dữ liệu không hợp lệ!");
            }
        });

        dialog.setVisible(true);
    }

    // ================= CHỈNH SỬA =================
    private void openChinhSua() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chỉ số!");
            return;
        }

        // TODO: Implement edit dialog
        JOptionPane.showMessageDialog(this, "Chức năng chỉnh sửa sẽ được cập nhật");
    }

    // ================= XÓA =================
    private void xoa() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chỉ số!");
            return;
        }

        int maChiSo = Integer.parseInt(model.getValueAt(row, 0).toString());

        if (JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa chỉ số #" + maChiSo + "?",
                "Xác nhận",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        if (bll.deleteChiSo(maChiSo)) {
            JOptionPane.showMessageDialog(this, "✅ Xóa thành công!");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Xóa thất bại!");
        }
    }
}

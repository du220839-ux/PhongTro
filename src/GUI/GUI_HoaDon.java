package GUI;

import BLL.BLL_ChiSoDienNuoc;
import BLL.BLL_HoaDon;
import BLL.BLL_HopDongBLL;
import DTO.DTO_ChiSoDienNuoc;
import DTO.DTO_HoaDon;
import DTO.DTO_HopDong;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import util.CurrencyUtil;

public class GUI_HoaDon extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private final BLL_HoaDon bll = new BLL_HoaDon();
    private final BLL_ChiSoDienNuoc bllChiSo = new BLL_ChiSoDienNuoc();
    
    // Giá đơn vị (có thể thay đổi theo nhu cầu)
    private static final double GIA_DIEN = 3500;     // VNĐ/kWh
    private static final double GIA_NUOC = 20000;    // VNĐ/m³

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color PRIMARY_LIGHT = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(230, 126, 34);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color LIGHT_GRAY = new Color(189, 195, 199);

    public GUI_HoaDon() {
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
        
        JLabel lblTitle = new JLabel("QUẢN LÝ HÓA ĐƠN TIỀN PHÒNG");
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
                "Mã HD", "Mã HĐ", "Tháng", "Năm",
                "Tiền phòng", "Điện", "Nước", "Internet", "Rác", "Tổng", "Trạng thái"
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

        JButton btnTao = createStyledButton("Tạo hóa đơn", SUCCESS_COLOR);
        JButton btnThu = createStyledButton("Thu tiền", WARNING_COLOR);
        JButton btnReload = createStyledButton("Tải lại", new Color(149, 165, 166));

        panel.add(btnTao);
        panel.add(btnThu);
        panel.add(btnReload);

        // ===== EVENTS =====
        btnReload.addActionListener(e -> loadTable());
        btnThu.addActionListener(e -> thuTien());
        btnTao.addActionListener(e -> taoHoaDon());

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
        for (DTO_HoaDon hd : bll.getAll()) {
            model.addRow(new Object[]{
                    hd.getMaHoaDon(),
                    hd.getMaHopDong(),
                    hd.getThang(),
                    hd.getNam(),
                    hd.getTienPhong(),
                    hd.getTienDien(),
                    hd.getTienNuoc(),
                    hd.getTienInternet(),
                    hd.getPhiRac(),
                    hd.getTongTien(),
                    hd.getTrangThai()
            });
        }
    }

    // ================= THU TIỀN =================
    private void thuTien() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn!");
            return;
        }

        int maHD = Integer.parseInt(model.getValueAt(row, 0).toString());

        if (JOptionPane.showConfirmDialog(this,
                "Xác nhận thu tiền hóa đơn #" + maHD + "?",
                "Xác nhận",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        if (bll.thuTien(maHD)) {
            JOptionPane.showMessageDialog(this, "✅ Thu tiền thành công!");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Thu tiền thất bại!");
        }
    }

    // ================= TẠO HÓA ĐƠN =================
    private void taoHoaDon() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                "LẬP HÓA ĐƠN TIỀN PHÒNG", true);
        dialog.setSize(600, 750);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // ========== TITLE ==========
        JLabel lblTitle = new JLabel("LẬP HÓA ĐƠN TIỀN PHÒNG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        dialog.add(lblTitle, BorderLayout.NORTH);

        // ========== MAIN CONTENT ==========
        JPanel pnlContent = new JPanel();
        pnlContent.setLayout(new BoxLayout(pnlContent, BoxLayout.Y_AXIS));
        pnlContent.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // ------- PHẦN 1: THÔNG TIN HỢP ĐỒNG -------
        JPanel pnl1 = createSection("📋 THÔNG TIN HỢP ĐỒNG");
        
        JComboBox<DTO_HopDong> cboHopDong = new JComboBox<>();
        for (DTO_HopDong hd : new BLL_HopDongBLL().getHopDongHieuLuc()) {
            cboHopDong.addItem(hd);
        }
        cboHopDong.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        LocalDate now = LocalDate.now();
        JTextField txtThang = new JTextField(String.valueOf(now.getMonthValue()));
        JTextField txtNam = new JTextField(String.valueOf(now.getYear()));
        JTextField txtTienPhong = new JTextField();
        txtTienPhong.setEditable(false);
        txtTienPhong.setBackground(new Color(240, 240, 240));

        pnl1.add(createRow("Hợp đồng:", cboHopDong));
        pnl1.add(createRow("Tháng:", txtThang));
        pnl1.add(createRow("Năm:", txtNam));
        pnl1.add(createRow("Tiền phòng:", txtTienPhong));
        
        pnlContent.add(pnl1);
        pnlContent.add(Box.createVerticalStrut(10));

        // ------- PHẦN 2: NHẬP CHỈ SỐ -------
        JPanel pnl2 = createSection("NHẬP CHỈ SỐ ĐIỆN NƯỚC");
        
        JTextField txtChiSoDien = new JTextField();
        JTextField txtChiSoNuoc = new JTextField();

        pnl2.add(createRow("Chỉ số điện (kWh):", txtChiSoDien));
        pnl2.add(createRow("Chỉ số nước (m³):", txtChiSoNuoc));
        
        pnlContent.add(pnl2);
        pnlContent.add(Box.createVerticalStrut(10));

        // ------- PHẦN 3: CHI TIẾT TÍNH TOÁN -------
        JPanel pnl3 = createSection("CHI TIẾT TÍNH TOÁN");
        
        JLabel lblSuDungDien = new JLabel("Sử dụng điện: 0 kWh (Giá: 3.500 VNĐ/kWh)");
        JLabel lblSuDungNuoc = new JLabel("Sử dụng nước: 0 m³ (Giá: 20.000 VNĐ/m³)");
        lblSuDungDien.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSuDungNuoc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSuDungDien.setForeground(new Color(100, 100, 100));
        lblSuDungNuoc.setForeground(new Color(100, 100, 100));

        JTextField txtDien = new JTextField();
        txtDien.setEditable(false);
        txtDien.setBackground(new Color(220, 240, 220));
        txtDien.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtDien.setText("0");
        
        JTextField txtNuoc = new JTextField();
        txtNuoc.setEditable(false);
        txtNuoc.setBackground(new Color(220, 240, 220));
        txtNuoc.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtNuoc.setText("0");

        pnl3.add(lblSuDungDien);
        pnl3.add(createRow("Tiền điện:", txtDien));
        pnl3.add(lblSuDungNuoc);
        pnl3.add(createRow("Tiền nước:", txtNuoc));
        
        pnlContent.add(pnl3);
        pnlContent.add(Box.createVerticalStrut(10));

        // ------- PHẦN 4: CHI PHÍ KHÁC -------
        JPanel pnl4 = createSection("CHI PHÍ KHÁC");
        
        JTextField txtInternet = new JTextField("0");
        JTextField txtRac = new JTextField("0");

        pnl4.add(createRow("Internet:", txtInternet));
        pnl4.add(createRow("Phí rác:", txtRac));
        
        pnlContent.add(pnl4);
        pnlContent.add(Box.createVerticalStrut(10));

        // ------- PHẦN 5: TỔNG CỘNG -------
        JPanel pnl5 = new JPanel();
        pnl5.setLayout(new BoxLayout(pnl5, BoxLayout.X_AXIS));
        pnl5.setBorder(BorderFactory.createLineBorder(new Color(200, 0, 0), 2));
        pnl5.setBackground(new Color(255, 240, 240));
        
        JLabel lblTongTitle = new JLabel("TỔNG HÓA ĐƠN:");
        lblTongTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTongTitle.setForeground(new Color(200, 0, 0));
        
        JTextField txtTong = new JTextField();
        txtTong.setEditable(false);
        txtTong.setBackground(new Color(255, 240, 240));
        txtTong.setFont(new Font("Segoe UI", Font.BOLD, 16));
        txtTong.setForeground(new Color(200, 0, 0));
        txtTong.setText("0");
        
        pnl5.add(Box.createHorizontalStrut(10));
        pnl5.add(lblTongTitle);
        pnl5.add(Box.createHorizontalStrut(10));
        pnl5.add(txtTong);
        pnl5.add(Box.createHorizontalStrut(10));
        pnl5.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        pnlContent.add(pnl5);

        // ========== SCROLL PANE ==========
        JScrollPane scroll = new JScrollPane(pnlContent);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        dialog.add(scroll, BorderLayout.CENTER);

        // ========== BUTTONS ==========
        JButton btnOK = new JButton("LẬP HÓA ĐƠN");
        JButton btnCancel = new JButton("✕ HỦY");
        btnOK.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnCancel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnlBtn.add(btnOK);
        pnlBtn.add(btnCancel);
        dialog.add(pnlBtn, BorderLayout.SOUTH);

        // ====== EVENTS ======

        cboHopDong.addActionListener(e -> {
            taoCboHopDongAction(cboHopDong, txtTienPhong);
            tinhTienDienNuoc(cboHopDong, txtThang, txtNam, txtChiSoDien, txtChiSoNuoc,
                txtDien, txtNuoc, lblSuDungDien, lblSuDungNuoc, txtInternet, txtRac, txtTong);
        });
        
        txtThang.getDocument().addDocumentListener(new SimpleDocumentListener(() -> {
            taoCboHopDongAction(cboHopDong, txtTienPhong);
            tinhTienDienNuoc(cboHopDong, txtThang, txtNam, txtChiSoDien, txtChiSoNuoc,
                txtDien, txtNuoc, lblSuDungDien, lblSuDungNuoc, txtInternet, txtRac, txtTong);
        }));

        txtNam.getDocument().addDocumentListener(new SimpleDocumentListener(() -> {
            taoCboHopDongAction(cboHopDong, txtTienPhong);
            tinhTienDienNuoc(cboHopDong, txtThang, txtNam, txtChiSoDien, txtChiSoNuoc,
                txtDien, txtNuoc, lblSuDungDien, lblSuDungNuoc, txtInternet, txtRac, txtTong);
        }));

        // Khi nhập số chỉ mới, tính tự động tiền
        DocumentListener dlChiSo = new SimpleDocumentListener(() ->
                tinhTienDienNuoc(cboHopDong, txtThang, txtNam, txtChiSoDien, txtChiSoNuoc, 
                                 txtDien, txtNuoc, lblSuDungDien, lblSuDungNuoc, txtInternet, txtRac, txtTong));

        txtChiSoDien.getDocument().addDocumentListener(dlChiSo);
        txtChiSoNuoc.getDocument().addDocumentListener(dlChiSo);
        
        DocumentListener dlInternet = new SimpleDocumentListener(() ->
                tinhTong(txtTienPhong, txtDien, txtNuoc, txtInternet, txtRac, txtTong));

        txtInternet.getDocument().addDocumentListener(dlInternet);
        txtRac.getDocument().addDocumentListener(dlInternet);

        // Tính giá trị ban đầu khi mở form
        taoCboHopDongAction(cboHopDong, txtTienPhong);
        tinhTienDienNuoc(cboHopDong, txtThang, txtNam, txtChiSoDien, txtChiSoNuoc,
            txtDien, txtNuoc, lblSuDungDien, lblSuDungNuoc, txtInternet, txtRac, txtTong);

        btnCancel.addActionListener(e -> dialog.dispose());

        btnOK.addActionListener(e -> {
            try {
                DTO_HopDong hopDong = (DTO_HopDong) cboHopDong.getSelectedItem();
                if (hopDong == null) {
                    JOptionPane.showMessageDialog(dialog, "❌ Vui lòng chọn hợp đồng!");
                    return;
                }

                int thang = Integer.parseInt(txtThang.getText());
                int nam = Integer.parseInt(txtNam.getText());

                if (thang < 1 || thang > 12) {
                    JOptionPane.showMessageDialog(dialog, "❌ Tháng không hợp lệ!");
                    return;
                }

                if (nam < 2000) {
                    JOptionPane.showMessageDialog(dialog, "❌ Năm không hợp lệ!");
                    return;
                }

                if (bll.existsHoaDon(hopDong.getMaHopDong(), thang, nam)) {
                    JOptionPane.showMessageDialog(dialog,
                            "❌ Hợp đồng đã có hóa đơn tháng này!");
                    return;
                }

                double phong = CurrencyUtil.parseVND(txtTienPhong.getText());
                double dien = CurrencyUtil.parseVND(txtDien.getText());
                double nuoc = CurrencyUtil.parseVND(txtNuoc.getText());
                double internet = CurrencyUtil.parseVND(txtInternet.getText());
                double rac = CurrencyUtil.parseVND(txtRac.getText());
                double tong = phong + dien + nuoc + internet + rac;
                
                // Lấy số chỉ mới từ form
                double chiSoDienMoi = Double.parseDouble(txtChiSoDien.getText().trim());
                double chiSoNuocMoi = Double.parseDouble(txtChiSoNuoc.getText().trim());

                // ================== BƯỚC 1: LƯU CHỈ SỐ ĐIỆN NƯỚC ==================
                DTO_ChiSoDienNuoc chiSoHienTai = bllChiSo.getByMonth(hopDong.getMaHopDong(), thang, nam);
                boolean daTaoMoiChiSo = false;
                int maChiSoMoi = -1;

                double backupDienMoi = 0;
                double backupNuocMoi = 0;

                boolean luuChiSo;
                if (chiSoHienTai != null) {
                    backupDienMoi = chiSoHienTai.getChiSoHienTaiDien();
                    backupNuocMoi = chiSoHienTai.getChiSoHienTaiNuoc();

                    if (chiSoDienMoi < chiSoHienTai.getChiSoTruocDoDien()
                            || chiSoNuocMoi < chiSoHienTai.getChiSoTruocDoNuoc()) {
                        JOptionPane.showMessageDialog(dialog,
                                "❌ Số mới phải lớn hơn hoặc bằng số cũ của tháng này!");
                        return;
                    }

                    luuChiSo = bllChiSo.updateChiSoHienTai(
                            chiSoHienTai.getMaChiSo(),
                            chiSoDienMoi,
                            chiSoNuocMoi
                    );
                } else {
                    DTO_ChiSoDienNuoc chiSoNew = new DTO_ChiSoDienNuoc();
                    chiSoNew.setMaHopDong(hopDong.getMaHopDong());
                    chiSoNew.setThang(thang);
                    chiSoNew.setNam(nam);
                    chiSoNew.setChiSoHienTaiDien(chiSoDienMoi);
                    chiSoNew.setChiSoHienTaiNuoc(chiSoNuocMoi);

                    DTO_ChiSoDienNuoc chiSoTruoc = bllChiSo.getPreviousMonth(hopDong.getMaHopDong(), thang, nam);
                    if (chiSoTruoc != null) {
                        chiSoNew.setChiSoTruocDoDien(chiSoTruoc.getChiSoHienTaiDien());
                        chiSoNew.setChiSoTruocDoNuoc(chiSoTruoc.getChiSoHienTaiNuoc());
                    }

                    if (chiSoDienMoi < chiSoNew.getChiSoTruocDoDien()
                            || chiSoNuocMoi < chiSoNew.getChiSoTruocDoNuoc()) {
                        JOptionPane.showMessageDialog(dialog,
                                "❌ Số mới phải lớn hơn hoặc bằng số tháng trước!");
                        return;
                    }

                    luuChiSo = bllChiSo.lapChiSo(chiSoNew);
                    if (luuChiSo) {
                        DTO_ChiSoDienNuoc chiSoDaTao = bllChiSo.getByMonth(hopDong.getMaHopDong(), thang, nam);
                        if (chiSoDaTao != null) {
                            daTaoMoiChiSo = true;
                            maChiSoMoi = chiSoDaTao.getMaChiSo();
                        }
                    }
                }

                if (!luuChiSo) {
                    JOptionPane.showMessageDialog(dialog,
                            "❌ Không thể lưu chỉ số điện nước. Hóa đơn chưa được tạo.");
                    return;
                }

                DTO_HoaDon hd = new DTO_HoaDon();
                hd.setMaHopDong(hopDong.getMaHopDong());
                hd.setThang(thang);
                hd.setNam(nam);
                hd.setTienPhong(phong);
                hd.setTienDien(dien);
                hd.setTienNuoc(nuoc);
                hd.setTienInternet(internet);
                hd.setPhiRac(rac);
                hd.setTongTien(tong);
                hd.setTrangThai("Chưa thanh toán");

                // ================== BƯỚC 2: LẬP HÓA ĐƠN ==================
                if (bll.lapHoaDon(hd)) {
                    JOptionPane.showMessageDialog(dialog, "✅ Lập hóa đơn thành công!");
                    dialog.dispose();
                    loadTable();
                } else {
                    // Rollback mềm dữ liệu chỉ số nếu hóa đơn thất bại
                    if (daTaoMoiChiSo && maChiSoMoi > 0) {
                        bllChiSo.deleteChiSo(maChiSoMoi);
                    } else if (chiSoHienTai != null) {
                        bllChiSo.updateChiSoHienTai(chiSoHienTai.getMaChiSo(), backupDienMoi, backupNuocMoi);
                    }

                    JOptionPane.showMessageDialog(dialog, "❌ Lập hóa đơn thất bại!");
                }

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Dữ liệu không hợp lệ!");
            }
        });

        dialog.setVisible(true);
    }
    
    // ================= HELPER: TẠO SECTION =================
    private JPanel createSection(String title) {
        JPanel pnl = new JPanel();
        pnl.setLayout(new BoxLayout(pnl, BoxLayout.Y_AXIS));
        pnl.setBackground(Color.WHITE);
        pnl.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(title),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return pnl;
    }
    
    // ================= HELPER: TẠO HÀNG LBL + INPUT =================
    private JPanel createRow(String label, JComponent input) {
        JPanel pnl = new JPanel();
        pnl.setLayout(new BoxLayout(pnl, BoxLayout.X_AXIS));
        pnl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        pnl.setOpaque(false);
        
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(150, 30));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        
        pnl.add(lbl);
        pnl.add(Box.createHorizontalStrut(5));
        
        if (input != null) {
            input.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            pnl.add(input);
        }
        
        pnl.add(Box.createHorizontalStrut(5));
        return pnl;
    }

    // ================= TÍNH TỔNG =================
    private void tinhTong(JTextField txtPhong, JTextField txtDien,
                          JTextField txtNuoc, JTextField txtInternet,
                          JTextField txtRac, JTextField txtTong) {
        try {
            double phong = CurrencyUtil.parseVND(txtPhong.getText());
            double dien = CurrencyUtil.parseVND(txtDien.getText());
            double nuoc = CurrencyUtil.parseVND(txtNuoc.getText());
            double internet = CurrencyUtil.parseVND(txtInternet.getText());
            double rac = CurrencyUtil.parseVND(txtRac.getText());

            txtTong.setText(CurrencyUtil.formatVNDNumber(phong + dien + nuoc + internet + rac));
        } catch (NumberFormatException ignored) {
        }
    }
    
    // ================= CẬP NHẬT CHỈ SỐ ĐIỆN NƯỚC =================
    private void taoCboHopDongAction(JComboBox<DTO_HopDong> cboHopDong, 
                                     JTextField txtTienPhong) {
        DTO_HopDong hopDong = (DTO_HopDong) cboHopDong.getSelectedItem();
        if (hopDong == null) {
            return;
        }
        txtTienPhong.setText(CurrencyUtil.formatVNDNumber(hopDong.getGiaThue()));
    }
    
    // ================= TÍNH TIỀN ĐIỆN NƯỚC =================
    private void tinhTienDienNuoc(JComboBox<DTO_HopDong> cboHopDong,
                                  JTextField txtThang, JTextField txtNam,
                                  JTextField txtChiSoDien, JTextField txtChiSoNuoc,
                                  JTextField txtDien, JTextField txtNuoc,
                                  JLabel lblSuDungDien, JLabel lblSuDungNuoc,
                                  JTextField txtInternet, JTextField txtRac, JTextField txtTong) {
        try {
            DTO_HopDong hopDong = (DTO_HopDong) cboHopDong.getSelectedItem();
            if (hopDong == null) return;
            
            int maHopDong = hopDong.getMaHopDong();
            int thang = Integer.parseInt(txtThang.getText());
            int nam = Integer.parseInt(txtNam.getText());
            
            // Lấy số cũ từ tháng trước
            DTO_ChiSoDienNuoc chiSoTruoc = bllChiSo.getByMonth(maHopDong, thang - 1 <= 0 ? 12 : thang - 1, 
                                                                thang - 1 <= 0 ? nam - 1 : nam);
            
            double chiSoDienCu = 0;
            double chiSoNuocCu = 0;
            
            if (chiSoTruoc != null) {
                chiSoDienCu = chiSoTruoc.getChiSoHienTaiDien();
                chiSoNuocCu = chiSoTruoc.getChiSoHienTaiNuoc();
            }

            // Lấy số chỉ mới từ form
            // Nếu đang để trống thì mặc định bằng số cũ để tránh tổng tiền bị "nhảy" khi người dùng đang nhập
            String dienMoiText = txtChiSoDien.getText().trim();
            String nuocMoiText = txtChiSoNuoc.getText().trim();
            double chiSoDienMoi = dienMoiText.isEmpty() ? chiSoDienCu : Double.parseDouble(dienMoiText);
            double chiSoNuocMoi = nuocMoiText.isEmpty() ? chiSoNuocCu : Double.parseDouble(nuocMoiText);
            
            // Tính sử dụng = số mới - số cũ
            double suDungDien = Math.max(0, chiSoDienMoi - chiSoDienCu);
            double suDungNuoc = Math.max(0, chiSoNuocMoi - chiSoNuocCu);
            
            // Tính tiền = sử dụng × giá đơn vị
            double tienDien = suDungDien * GIA_DIEN;
            double tienNuoc = suDungNuoc * GIA_NUOC;
            
            // Cập nhật thông tin chi tiết
lblSuDungDien.setText(String.format("Sử dụng điện: %.1f kWh (Giá: 3.500 VNĐ/kWh) = %s", 
                    suDungDien, CurrencyUtil.formatVND((long)tienDien)));
        lblSuDungNuoc.setText(String.format("Sử dụng nước: %.1f m³ (Giá: 20.000 VNĐ/m³) = %s", 
                    suDungNuoc, CurrencyUtil.formatVND((long)tienNuoc)));

            txtDien.setText(CurrencyUtil.formatVNDNumber(tienDien));
            txtNuoc.setText(CurrencyUtil.formatVNDNumber(tienNuoc));
            
            // Tính lại tổng tiền
            tinhTong(new JTextField(CurrencyUtil.formatVNDNumber(hopDong.getGiaThue())), txtDien, txtNuoc, txtInternet, txtRac, txtTong);
            
        } catch (NumberFormatException ignored) {
        }
    }

    // ================= DOCUMENT LISTENER HELPER =================
    static class SimpleDocumentListener implements DocumentListener {
        private final Runnable callback;

        public SimpleDocumentListener(Runnable callback) {
            this.callback = callback;
        }

        @Override
        public void insertUpdate(DocumentEvent e) { callback.run(); }
        @Override
        public void removeUpdate(DocumentEvent e) { callback.run(); }
        @Override
        public void changedUpdate(DocumentEvent e) { callback.run(); }
    }
}

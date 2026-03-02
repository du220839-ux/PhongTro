package GUI;

import BLL.BLL_ChiSoDienNuoc;
import BLL.BLL_HopDongBLL;
import DTO.DTO_ChiSoDienNuoc;
import DTO.DTO_HopDong;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GUI_ChiSoDienNuoc extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private BLL_ChiSoDienNuoc bll = new BLL_ChiSoDienNuoc();

    public GUI_ChiSoDienNuoc() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        initUI();
        loadTable();
    }

    // ================= INIT UI =================
    private void initUI() {
        JLabel lbl = new JLabel("QUẢN LÝ CHỈ SỐ ĐIỆN/NƯỚC", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(lbl, BorderLayout.NORTH);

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
        table.setRowHeight(26);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        pnl.setBackground(Color.WHITE);

        JButton btnThemMoi = new JButton("➕ Thêm mới");
        JButton btnChinhSua = new JButton("✏️ Chỉnh sửa");
        JButton btnXoa = new JButton("🗑️ Xóa");
        JButton btnReload = new JButton("🔄 Tải lại");

        pnl.add(btnThemMoi);
        pnl.add(btnChinhSua);
        pnl.add(btnXoa);
        pnl.add(btnReload);
        add(pnl, BorderLayout.SOUTH);

        btnReload.addActionListener(e -> loadTable());
        btnThemMoi.addActionListener(e -> openThemMoi());
        btnChinhSua.addActionListener(e -> openChinhSua());
        btnXoa.addActionListener(e -> xoa());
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

            } catch (Exception ex) {
                ex.printStackTrace();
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

        int maChiSo = Integer.parseInt(model.getValueAt(row, 0).toString());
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

package GUI;

import BLL.BLL_HoaDon;
import DTO.DTO_HoaDon;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GUI_LichSuThanhToan extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private int maHopDong;
    private final BLL_HoaDon bll = new BLL_HoaDon();

    public GUI_LichSuThanhToan(int maHopDong) {
        this.maHopDong = maHopDong;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        initUI();
        loadTable();
    }

    private void initUI() {
        JLabel lbl = new JLabel("LỊCH SỬ THANH TOÁN", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
        add(lbl, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{
                "Mã HD", "Tháng", "Năm", "Tiền phòng", "Điện", "Nước", "Internet", "Rác", "Tổng", "Trạng thái"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefresh = new JButton("Tải lại");
        JButton btnXemBienLai = new JButton("Xem biên lai");
        pnl.add(btnXemBienLai);
        pnl.add(btnRefresh);
        add(pnl, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadTable());
        btnXemBienLai.addActionListener(e -> xemBienLai());
    }

    private void loadTable() {
        model.setRowCount(0);
        ArrayList<DTO_HoaDon> all = bll.getAll();
        for (DTO_HoaDon hd : all) {
            if (hd.getMaHopDong() != maHopDong) continue;
            model.addRow(new Object[]{
                    hd.getMaHoaDon(),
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

    // Cho phép cập nhật mã hợp đồng và refresh bảng
    public void setMaHopDong(int maHopDong) {
        this.maHopDong = maHopDong;
        loadTable();
    }

    // Refresh dữ liệu từ cơ sở dữ liệu
    public void refresh() {
        loadTable();
    }

    private void xemBienLai() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 hóa đơn để xem biên lai!");
            return;
        }

        int maHD = Integer.parseInt(model.getValueAt(row, 0).toString());
        String trangThai = model.getValueAt(row, 9).toString();

        if (!"Đã thanh toán".equalsIgnoreCase(trangThai)) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Hóa đơn chưa thanh toán. Bạn vẫn muốn mở xem biên lai (nếu có)?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;
        }

        JFrame frm = new GUI_XemBienLai(maHD);
        frm.setVisible(true);
    }
}

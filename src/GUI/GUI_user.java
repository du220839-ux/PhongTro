package GUI;

import BLL.BLL_HoaDon;
import BLL.BLL_dangnhap;
import DAO.DAO_HopDongDAO;
import DAO.DAO_phong;
import DTO.DTO_HoaDon;
import DTO.DTO_HopDong;
import DTO.DTO_phong;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;

public class GUI_user extends JFrame {

    private JLabel lblUser = new JLabel();
    private JTextArea txtPhong = new JTextArea();
    private JTextArea txtHopDong = new JTextArea();

    private JButton btnThanhToan = new JButton("Thanh toán");
    private JButton btnDoiMK = new JButton("Đổi mật khẩu");
    private JLabel lblSoTienThanhToan = new JLabel();
    private GUI_LichSuThanhToan historyPanel;

    private JPanel contentPanel;
    public GUI_user() {
        setTitle("Trang người thuê");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Initialize historyPanel BEFORE initUI
        historyPanel = new GUI_LichSuThanhToan(0);
        
        initUI();
        loadData();

        // wire common actions
        btnThanhToan.addActionListener(e -> openThuTienForUser());
        btnDoiMK.addActionListener(e -> moDoiMatKhau());
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(getWidth(), 56));
        topBar.setBackground(new Color(52,152,219));
        JLabel title = new JLabel("NGƯỜI THUÊ - TRANG QUẢN LÝ", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.CENTER);
        add(topBar, BorderLayout.NORTH);

        // sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBackground(new Color(44,62,80));
        sidebar.setLayout(new GridLayout(10,1,0,6));

        JLabel lbl = new JLabel("Xin chào, Người thuê", SwingConstants.CENTER);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JButton btnTrangChu = createMenuButton("Trang chủ");
        JButton btnThongTin = createMenuButton("Thông tin phòng");
        JButton btnHopDong = createMenuButton("Hợp đồng");
        JButton btnThuTien = createMenuButton("Thu tiền");
        JButton btnLichSu = createMenuButton("Lịch sử thanh toán");
        JButton btnDoiMKMenu = createMenuButton("Đổi mật khẩu");
        JButton btnThoat = createMenuButton("Đăng xuất");

        sidebar.add(lbl);
        sidebar.add(btnTrangChu);
        sidebar.add(btnThongTin);
        sidebar.add(btnHopDong);
        sidebar.add(btnThuTien);
        sidebar.add(btnLichSu);
        sidebar.add(btnDoiMKMenu);
        sidebar.add(btnThoat);

        add(sidebar, BorderLayout.WEST);

        // content panel
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);

        // default view
        btnTrangChu.addActionListener(e -> showDashboard());
        btnThongTin.addActionListener(e -> showInfo());
        btnHopDong.addActionListener(e -> showContract());
        btnThuTien.addActionListener(e -> openThuTienForUser());
        btnLichSu.addActionListener(e -> showHistory());
        btnDoiMKMenu.addActionListener(e -> moDoiMatKhau());
        btnThoat.addActionListener(e -> { dispose(); });

        showDashboard();
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(new Color(44,62,80));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8,12,8,8));
        return btn;
    }

    private void setContent(JComponent comp) {
        contentPanel.removeAll();
        contentPanel.add(comp, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showDashboard() {
        JPanel p = new JPanel(new GridLayout(1,1));
        p.setBackground(Color.WHITE);
        JPanel center = new JPanel(new GridLayout(1,3,20,20));
        center.setBorder(new EmptyBorder(20,20,10,20));
        center.setBackground(Color.WHITE);
        center.add(createCard("Thông tin phòng", txtPhong));
        center.add(createCard("Hợp đồng", txtHopDong));
        historyPanel.refresh();  // Refresh dữ liệu từ DB khi hiển thị dashboard
        center.add(createRightCard());
        p.add(center);
        setContent(p);
    }

    private void showInfo(){
        setContent(createCard("Thông tin phòng", txtPhong));
    }

    private void showContract(){
        setContent(createCard("Hợp đồng", txtHopDong));
    }

    private void showHistory(){
        historyPanel.refresh();  // Refresh dữ liệu từ DB trước khi hiển thị
        setContent(historyPanel);
    }

    // Mở form ThuTien cho người dùng (tự tìm hóa đơn chưa thanh toán)
    private void openThuTienForUser() {
        try {
            int maKH = BLL_dangnhap.userLogin.getMaKH();
            if (maKH == 0) {
                JOptionPane.showMessageDialog(this, "Bạn chưa có hợp đồng!");
                return;
            }

            DAO_HopDongDAO dao = new DAO_HopDongDAO();
            DTO_HopDong hd = dao.getHopDongTheoKH(maKH);
            if (hd == null) {
                JOptionPane.showMessageDialog(this, "Chưa có hợp đồng!");
                return;
            }

            // Tìm hóa đơn chưa thanh toán cho hợp đồng này
            int maHoaDon = -1;
            for (DTO_HoaDon h : new BLL_HoaDon().getAll()) {
                if (h.getMaHopDong() == hd.getMaHopDong()
                        && "Chưa thanh toán".equalsIgnoreCase(h.getTrangThai())) {
                    maHoaDon = h.getMaHoaDon();
                    break;
                }
            }

            if (maHoaDon == -1) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn chưa thanh toán!");
                return;
            }

            String nguoiThu = "";
            try { nguoiThu = BLL_dangnhap.userLogin.getHovaten(); } catch (Exception ex) {}

            GUI_ThuTien_Frame frm = new GUI_ThuTien_Frame(maHoaDon, nguoiThu);
            frm.setVisible(true);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi mở thu tiền: " + ex.getMessage());
        }
    }

    //================ CARD =================
    private JPanel createCard(String title, JTextArea area){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new ShadowBorder(),
            new EmptyBorder(12,12,12,12)));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setBorder(new EmptyBorder(6,6,6,6));
        head.add(lbl, BorderLayout.WEST);

        panel.add(head, BorderLayout.NORTH);

        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setBorder(new EmptyBorder(8,8,8,8));
        area.setBackground(Color.WHITE);

        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(null);
        panel.add(sp, BorderLayout.CENTER);

        return panel;
    }

    //================ PAYMENT CARD =================
    private JPanel createPaymentCard(){
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
                new ShadowBorder(),
                new EmptyBorder(10,10,10,10)));

        JLabel lbl = new JLabel("Thanh toán", SwingConstants.LEFT);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setBorder(new EmptyBorder(10,10,10,10));


        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(Color.WHITE);

        lblSoTienThanhToan.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblSoTienThanhToan.setHorizontalAlignment(SwingConstants.CENTER);
        lblSoTienThanhToan.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInfo = new JLabel("Số tiền cần thanh toán (hóa đơn gần nhất)", SwingConstants.CENTER);
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(Box.createVerticalStrut(8));
        center.add(lblInfo);
        center.add(Box.createVerticalStrut(8));
        center.add(lblSoTienThanhToan);
        center.add(Box.createVerticalStrut(12));

        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBtn.setBackground(Color.WHITE);
        btnThanhToan.setPreferredSize(new Dimension(150,38));
        btnThanhToan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlBtn.add(btnThanhToan);

        center.add(pnlBtn);

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    //================ RIGHT COMBINED CARD (PAYMENT + HISTORY) =================
    private JPanel createRightCard(){
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new ShadowBorder(), new EmptyBorder(10,10,10,10)));

        // top: payment summary
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel lbl = new JLabel("Thanh toán", SwingConstants.LEFT);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setBorder(new EmptyBorder(6,6,6,6));
        top.add(lbl, BorderLayout.NORTH);

        JPanel summ = new JPanel();
        summ.setLayout(new BoxLayout(summ, BoxLayout.Y_AXIS));
        summ.setOpaque(false);
        JLabel info = new JLabel("Số tiền cần thanh toán (gần nhất)", SwingConstants.CENTER);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSoTienThanhToan.setAlignmentX(Component.CENTER_ALIGNMENT);
        summ.add(info);
        summ.add(Box.createVerticalStrut(8));
        summ.add(lblSoTienThanhToan);
        summ.add(Box.createVerticalStrut(10));

        JPanel btnp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnp.setOpaque(false);
        btnp.add(btnThanhToan);
        summ.add(btnp);

        top.add(summ, BorderLayout.CENTER);

        panel.add(top, BorderLayout.NORTH);

        // bottom: history table (embed panel)
        historyPanel.setBorder(new EmptyBorder(8,0,0,0));
        panel.add(historyPanel, BorderLayout.CENTER);

        return panel;
    }

    //================ BUTTON =================
    private void styleButton(JButton btn, Color color){
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(180,42));
        btn.setBorder(new LineBorder(color.darker(),1,true));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleButtonSmall(JButton btn, Color color){
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(120,34));
        btn.setBorder(new LineBorder(color.darker(),1,true));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    //================ LOAD DATA =================
    private void loadData(){

        txtPhong.setText("");
        txtHopDong.setText("");
        lblSoTienThanhToan.setText("0 VNĐ");

        try{
            if (BLL_dangnhap.userLogin == null) {
                txtPhong.setText("Bạn chưa đăng nhập!");
                txtHopDong.setText("Vui lòng đăng nhập để xem thông tin.");
                lblSoTienThanhToan.setText("0 VNĐ");
                return;
            }

            int maKH = BLL_dangnhap.userLogin.getMaKH();

            if(maKH==0){
                txtPhong.setText("Bạn chưa có hợp đồng!");
                txtHopDong.setText("");
                lblSoTienThanhToan.setText("0 VNĐ");
                return;
            }

            DAO_HopDongDAO dao = new DAO_HopDongDAO();
            DTO_HopDong hd = dao.getHopDongTheoKH(maKH);

            if(hd==null){
                txtHopDong.setText("Chưa có hợp đồng!");
                return;
            }

            NumberFormat vn =
                    NumberFormat.getInstance(new Locale("vi","VN"));

            txtHopDong.append("Mã HĐ: "+hd.getMaHopDong()+"\n");
            txtHopDong.append("Giá thuê: "+
                    vn.format(hd.getGiaThue())+" VNĐ\n");
            txtHopDong.append("Tiền cọc: "+
                    vn.format(hd.getTienCoc())+" VNĐ\n");
            txtHopDong.append("Ngày bắt đầu: "+
                    hd.getNgayBatDau()+"\n");
            txtHopDong.append("Ngày kết thúc: "+
                    hd.getNgayKetThuc()+"\n");

            // HIỂN THỊ HÓA ĐƠN GẦN NHẤT / CHƯA CÓ HÓA ĐƠN
            BLL_HoaDon bllHd = new BLL_HoaDon();
            DTO_HoaDon found = null;
            for (DTO_HoaDon h : bllHd.getAll()) {
                if (h.getMaHopDong() == hd.getMaHopDong()) {
                    if (found == null) found = h;
                    else {
                        // chọn hóa đơn gần nhất theo năm/tháng
                        if (h.getNam() > found.getNam() || (h.getNam() == found.getNam() && h.getThang() > found.getThang())) {
                            found = h;
                        }
                    }
                }
            }

    
            if (found != null) {
                    lblSoTienThanhToan.setFont(new Font("Segoe UI", Font.BOLD, 20));
                    lblSoTienThanhToan.setHorizontalAlignment(SwingConstants.CENTER);
                    lblSoTienThanhToan.setAlignmentX(Component.CENTER_ALIGNMENT);
                    lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ");
                    if ("Chưa thanh toán".equalsIgnoreCase(found.getTrangThai())){
                        lblSoTienThanhToan.setForeground(new Color(220,53,69));
                        lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ — CHƯA THANH TOÁN");
                    } else {
                        lblSoTienThanhToan.setForeground(new Color(40,167,69));
                        lblSoTienThanhToan.setText(vn.format(found.getTongTien())+" VNĐ — ĐÃ THANH TOÁN");
                    }
            } else {
                // Nếu admin chưa lập hóa đơn, hiển thị tạm tính dựa trên giá thuê
                txtHopDong.append("Chưa có hóa đơn được lập cho hợp đồng này.\n");
                txtHopDong.append("Tiền phòng (tạm tính): "+vn.format(hd.getGiaThue())+" VNĐ\n");
                txtHopDong.append("Tiền điện: 0 VNĐ\n");
                txtHopDong.append("Tiền nước: 0 VNĐ\n");
                txtHopDong.append("Internet: 0 VNĐ\n");
                txtHopDong.append("Rác: 0 VNĐ\n");
                txtHopDong.append("Tổng (tạm tính): "+vn.format(hd.getGiaThue())+" VNĐ\n");
            }

            DTO_phong p = DAO_phong.getById(hd.getMaPhong());

            if(p!=null){
                txtPhong.append("Tên phòng: "+p.getTenPhong()+"\n");
                txtPhong.append("Giá phòng: "+
                        vn.format(p.getGia())+" VNĐ\n");
                txtPhong.append("Trạng thái: "+
                        p.getTrangthai()+"\n");
            }

            // Cập nhật lịch sử thanh toán để hiển thị các hóa đơn của hợp đồng này
            try {
                if (historyPanel != null) historyPanel.setMaHopDong(hd.getMaHopDong());
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // (Duplicate invoice-display block removed — already handled above)

        }catch(Exception e){
            txtPhong.setText("Lỗi load dữ liệu!");
            txtHopDong.setText("Lỗi load dữ liệu!");
            lblSoTienThanhToan.setText("0 VNĐ");
            e.printStackTrace();
        }
    }

    //================ ĐỔI MẬT KHẨU =================
    private void moDoiMatKhau(){

        JPasswordField mkCu = new JPasswordField();
        JPasswordField mkMoi = new JPasswordField();
        JPasswordField mkNhapLai = new JPasswordField();

        Object[] msg = {
                "Mật khẩu cũ:", mkCu,
                "Mật khẩu mới:", mkMoi,
                "Nhập lại mật khẩu:", mkNhapLai
        };

        int ok = JOptionPane.showConfirmDialog(
                this,msg,"Đổi mật khẩu",
                JOptionPane.OK_CANCEL_OPTION);

        if(ok==JOptionPane.OK_OPTION){

            boolean kq = BLL_dangnhap.DoiMK(
                    String.valueOf(mkCu.getPassword()),
                    String.valueOf(mkMoi.getPassword()),
                    String.valueOf(mkNhapLai.getPassword())
            );

            if(kq)
                JOptionPane.showMessageDialog(this,
                        "Đổi mật khẩu thành công 👍");
        }
    }

    //================ SHADOW =================
    class ShadowBorder extends AbstractBorder {
        public void paintBorder(Component c, Graphics g,
                                int x,int y,int w,int h){
            g.setColor(new Color(200,200,200));
            g.drawRoundRect(x,y,w-1,h-1,20,20);
        }
    }
}
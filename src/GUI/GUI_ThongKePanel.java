package GUI;

import BLL.BLL_ThongKe;
import DTO.DTO_ThongKe;
import util.CurrencyUtil;
import java.awt.*;
import javax.swing.*;

public class GUI_ThongKePanel extends JPanel {

    // ===== COLOR PALETTE =====
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color INFO_COLOR = new Color(155, 89, 182);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);

    public GUI_ThongKePanel() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND_COLOR);
        initUI();
    }

    private void initUI() {
        // ===== TITLE PANEL =====
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(PRIMARY_COLOR);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitle = new JLabel("THỐNG KÊ TỔNG QUAN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);

        // ===== STATS PANEL =====
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        statsPanel.setBackground(BACKGROUND_COLOR);

        BLL_ThongKe bll = new BLL_ThongKe();
        DTO_ThongKe tk = bll.getThongKe();

        statsPanel.add(new GUI_CardPanel("Tổng phòng", tk.getTongPhong() + "",
                PRIMARY_COLOR));

        statsPanel.add(new GUI_CardPanel("Phòng đang thuê", tk.getPhongDangThue() + "",
                SUCCESS_COLOR));

        statsPanel.add(new GUI_CardPanel("Phòng trống", tk.getPhongTrong() + "",
                DANGER_COLOR));

        statsPanel.add(new GUI_CardPanel("Hợp đồng hiệu lực", tk.getHopDongHieuLuc() + "",
                INFO_COLOR));

        statsPanel.add(new GUI_CardPanel("Doanh thu tháng",
                CurrencyUtil.formatVND(tk.getTongTienThang()),
                WARNING_COLOR));

        statsPanel.add(createInfoCard());

        add(statsPanel, BorderLayout.CENTER);
    }

    private JPanel createInfoCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(52, 73, 94));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Hệ thống");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblStatus = new JLabel("Đang hoạt động");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblStatus.setForeground(new Color(46, 204, 113));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblStatus, BorderLayout.CENTER);

        return card;
    }
}

package GUI;

import BLL.BLL_ThongKe;
import DTO.DTO_ThongKe;
import java.awt.*;
import javax.swing.*;

public class GUI_ThongKePanel extends JPanel {

    public GUI_ThongKePanel() {

        setLayout(new GridLayout(2,3,20,20));
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        setBackground(new Color(240,240,240));

        BLL_ThongKe bll = new BLL_ThongKe();
        DTO_ThongKe tk = bll.getThongKe();

        add(new GUI_CardPanel("Tổng phòng", tk.getTongPhong()+"",
                new Color(52,152,219)));

        add(new GUI_CardPanel("Phòng đang thuê", tk.getPhongDangThue()+"",
                new Color(46,204,113)));

        add(new GUI_CardPanel("Phòng trống", tk.getPhongTrong()+"",
                new Color(231,76,60)));

        add(new GUI_CardPanel("Hợp đồng hiệu lực", tk.getHopDongHieuLuc()+"",
                new Color(155,89,182)));

        add(new GUI_CardPanel("Tiền tháng",
                String.format("%,.0f VND", tk.getTongTienThang()),
                new Color(241,196,15)));
    }
}

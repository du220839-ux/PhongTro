package GUI;

import javax.swing.*;

public class GUI_ThuTien_Frame extends JFrame {

    public GUI_ThuTien_Frame() {
        setTitle("Thu tiền phòng - In biên lai");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setContentPane(new GUI_ThuTien());
    }

    // Constructor nhận trước mã hóa đơn và người thu để prefill
    public GUI_ThuTien_Frame(int maHoaDon, String nguoiThu) {
        setTitle("Thu tiền phòng - In biên lai");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setContentPane(new GUI_ThuTien(maHoaDon, nguoiThu));
    }
}

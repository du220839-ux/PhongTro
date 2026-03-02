package GUI;

import java.awt.*;
import javax.swing.*;

public class GUI_CardPanel extends JPanel {

    public GUI_CardPanel(String title, String value, Color color) {

        setLayout(new BorderLayout());
        setBackground(color);
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        setPreferredSize(new Dimension(220,120));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblValue.setForeground(Color.WHITE);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblTitle.setForeground(Color.WHITE);

        add(lblValue, BorderLayout.CENTER);
        add(lblTitle, BorderLayout.SOUTH);
    }
}

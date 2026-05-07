package util;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Helper class để tạo UI components đẹp với material design
 */
public class UIComponents {
    
    /**
     * Tạo rounded panel với shadow effect
     */
    public static JPanel createCard(Component... components) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UITheme.SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(8, UITheme.BORDER),
            BorderFactory.createEmptyBorder(UITheme.SPACING_MD, UITheme.SPACING_MD, 
                                           UITheme.SPACING_MD, UITheme.SPACING_MD)
        ));
        
        for (Component comp : components) {
            card.add(comp);
            card.add(Box.createVerticalStrut(UITheme.SPACING_SM));
        }
        
        return card;
    }
    
    /**
     * Tạo styled text field
     */
    public static JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(UITheme.bodyFont());
        field.setForeground(UITheme.TEXT_PRIMARY);
        field.setBackground(UITheme.SURFACE);
        field.setCaretColor(UITheme.PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setPreferredSize(new Dimension(300, 40));
        
        // Placeholder effect
        if (!placeholder.isEmpty()) {
            field.setText(placeholder);
            field.setForeground(UITheme.TEXT_DISABLED);
            
            field.addFocusListener(new java.awt.event.FocusListener() {
                @Override
                public void focusGained(java.awt.event.FocusEvent e) {
                    if (field.getText().equals(placeholder)) {
                        field.setText("");
                        field.setForeground(UITheme.TEXT_PRIMARY);
                    }
                }
                
                @Override
                public void focusLost(java.awt.event.FocusEvent e) {
                    if (field.getText().isEmpty()) {
                        field.setText(placeholder);
                        field.setForeground(UITheme.TEXT_DISABLED);
                    }
                }
            });
        }
        
        return field;
    }
    
    /**
     * Tạo styled password field
     */
    public static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(UITheme.bodyFont());
        field.setForeground(UITheme.TEXT_PRIMARY);
        field.setBackground(UITheme.SURFACE);
        field.setCaretColor(UITheme.PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setPreferredSize(new Dimension(300, 40));
        return field;
    }
    
    /**
     * Tạo styled label
     */
    public static JLabel createLabel(String text, int fontSize) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(UITheme.FONT_FAMILY, Font.PLAIN, fontSize));
        label.setForeground(UITheme.TEXT_PRIMARY);
        return label;
    }
    
    /**
     * Tạo divider line
     */
    public static JPanel createDivider() {
        JPanel divider = new JPanel();
        divider.setBackground(UITheme.DIVIDER);
        divider.setPreferredSize(new Dimension(0, 1));
        divider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return divider;
    }
    
    /**
     * Style JTable với material design
     */
    public static void styleTable(JTable table) {
        table.setFont(UITheme.bodyFont());
        table.setRowHeight(40);
        table.setBackground(UITheme.SURFACE);
        table.setForeground(UITheme.TEXT_PRIMARY);
        table.setGridColor(UITheme.DIVIDER);
        table.setSelectionBackground(UITheme.PRIMARY_LIGHT);
        table.setSelectionForeground(Color.WHITE);
        
        table.getTableHeader().setFont(UITheme.subtitleFont());
        table.getTableHeader().setBackground(UITheme.PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
    }
    
    /**
     * Custom border với rounded corners
     */
    public static class RoundedBorder extends javax.swing.border.AbstractBorder {
        private final int radius;
        private final Color color;
        
        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.0f));
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius, radius, radius, radius);
        }
        
        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }
    
    /**
     * Custom button painter cho rounded buttons
     */
    public static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        protected void paintButtonPressed(Graphics g, AbstractButton b) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(UITheme.darkerColor(b.getBackground()));
            g2.fillRoundRect(0, 0, b.getWidth(), b.getHeight(), 8, 8);
        }
    }
}

package util;

import javax.swing.*;
import java.awt.*;

/**
 * Material Design Theme cho ứng dụng
 * Chuẩn Material Design 3 - Google 2023
 */
public class UITheme {
    
    // ===== PRIMARY COLORS (Xanh dương sáng) =====
    public static final Color PRIMARY = new Color(66, 133, 244);        // Xanh dương chính
    public static final Color PRIMARY_LIGHT = new Color(100, 150, 255); // Xanh nhạt
    public static final Color PRIMARY_DARK = new Color(25, 103, 210);   // Xanh tối
    
    // ===== SECONDARY COLORS (Tím) =====
    public static final Color SECONDARY = new Color(156, 39, 176);
    public static final Color SECONDARY_LIGHT = new Color(200, 100, 220);
    
    // ===== SEMANTIC COLORS =====
    public static final Color SUCCESS = new Color(76, 175, 80);         // Xanh lá thành công
    public static final Color WARNING = new Color(255, 152, 0);         // Cam cảnh báo
    public static final Color DANGER = new Color(244, 67, 54);          // Đỏ lỗi
    public static final Color INFO = new Color(33, 150, 243);           // Xanh info
    
    // ===== NEUTRAL COLORS =====
    public static final Color BACKGROUND = new Color(245, 245, 245);    // Nền xám nhạt
    public static final Color SURFACE = new Color(255, 255, 255);       // Trắng (card, panel)
    public static final Color SURFACE_VARIANT = new Color(240, 240, 240);
    
    public static final Color TEXT_PRIMARY = new Color(33, 33, 33);     // Đen xám đậm
    public static final Color TEXT_SECONDARY = new Color(117, 117, 117);// Xám thứ cấp
    public static final Color TEXT_DISABLED = new Color(189, 189, 189); // Xám nhạt
    
    public static final Color BORDER = new Color(224, 224, 224);        // Viền nhạt
    public static final Color DIVIDER = new Color(226, 226, 226);       // Đường chia
    
    // ===== SIDEBAR COLORS =====
    public static final Color SIDEBAR_BG = new Color(33, 33, 33);       // Đen xám
    public static final Color SIDEBAR_HOVER = new Color(51, 51, 51);    // Hover
    public static final Color SIDEBAR_ACTIVE = new Color(66, 133, 244); // Active = Primary
    
    // ===== TOPBAR COLORS =====
    public static final Color TOPBAR_BG = PRIMARY;
    public static final Color TOPBAR_TEXT = Color.WHITE;
    
    // ===== FONT =====
    public static final String FONT_FAMILY = "Segoe UI";
    
    // Font sizes
    public static final int FONT_HEADING = 28;
    public static final int FONT_TITLE = 22;
    public static final int FONT_SUBTITLE = 16;
    public static final int FONT_BODY = 14;
    public static final int FONT_CAPTION = 12;
    
    // ===== SPACING =====
    public static final int SPACING_XS = 4;
    public static final int SPACING_SM = 8;
    public static final int SPACING_MD = 16;
    public static final int SPACING_LG = 24;
    public static final int SPACING_XL = 32;
    
    // ===== CORNER RADIUS =====
    public static final int CORNER_SMALL = 4;
    public static final int CORNER_MEDIUM = 8;
    public static final int CORNER_LARGE = 12;
    
    /**
     * Áp dụng theme cho toàn ứng dụng
     */
    public static void applyTheme() {
        UIManager.put("Button.arc", 6);
        UIManager.put("Control.foreground", TEXT_PRIMARY);
        UIManager.put("Control.background", SURFACE);
        UIManager.put("Button.background", PRIMARY);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font(FONT_FAMILY, Font.PLAIN, FONT_BODY));
    }
    
    /**
     * Tạo Font heading
     */
    public static Font headingFont() {
        return new Font(FONT_FAMILY, Font.BOLD, FONT_HEADING);
    }
    
    /**
     * Tạo Font title
     */
    public static Font titleFont() {
        return new Font(FONT_FAMILY, Font.BOLD, FONT_TITLE);
    }
    
    /**
     * Tạo Font subtitle
     */
    public static Font subtitleFont() {
        return new Font(FONT_FAMILY, Font.BOLD, FONT_SUBTITLE);
    }
    
    /**
     * Tạo Font body
     */
    public static Font bodyFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, FONT_BODY);
    }
    
    /**
     * Tạo Font caption
     */
    public static Font captionFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, FONT_CAPTION);
    }
    
    /**
     * Tạo rounded button style
     */
    public static void styleButton(JButton btn, Color bgColor) {
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(bodyFont());
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(
            SPACING_SM, SPACING_MD, SPACING_SM, SPACING_MD
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    /**
     * Tạo primary button
     */
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, PRIMARY);
        addButtonHoverEffect(btn, PRIMARY);
        return btn;
    }
    
    /**
     * Tạo secondary button
     */
    public static JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, SECONDARY);
        addButtonHoverEffect(btn, SECONDARY);
        return btn;
    }
    
    /**
     * Tạo danger button
     */
    public static JButton createDangerButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, DANGER);
        addButtonHoverEffect(btn, DANGER);
        return btn;
    }
    
    /**
     * Thêm hover effect cho button
     */
    public static void addButtonHoverEffect(JButton btn, Color baseColor) {
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(brighterColor(baseColor));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(baseColor);
            }
        });
    }
    
    /**
     * Làm sáng màu thêm 10%
     */
    public static Color brighterColor(Color c) {
        return new Color(
            Math.min(255, c.getRed() + 20),
            Math.min(255, c.getGreen() + 20),
            Math.min(255, c.getBlue() + 20)
        );
    }
    
    /**
     * Làm tối màu thêm 10%
     */
    public static Color darkerColor(Color c) {
        return new Color(
            Math.max(0, c.getRed() - 20),
            Math.max(0, c.getGreen() - 20),
            Math.max(0, c.getBlue() - 20)
        );
    }
}

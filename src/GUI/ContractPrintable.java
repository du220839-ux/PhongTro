package GUI;

import java.awt.*;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import javax.swing.*;

public class ContractPrintable implements Printable {
    private JPanel panel;

    public ContractPrintable(GUI_HopDongForm frame) {
        // Get the contract panel from the frame for printing
        this.panel = (JPanel) frame.getContentPane();
    }

    @Override
    public int print(Graphics graphics, java.awt.print.PageFormat pageFormat, int pageIndex)
            throws PrinterException {
        
        if (pageIndex > 0) {
            return NO_SUCH_PAGE;
        }

        Graphics2D g2d = (Graphics2D) graphics;
        g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
        
        // Disable double buffering
        RepaintManager currentManager = RepaintManager.currentManager(panel);
        currentManager.setDoubleBufferingEnabled(false);
        
        // Print the panel
        panel.printAll(graphics);
        
        // Enable double buffering again
        currentManager.setDoubleBufferingEnabled(true);
        
        return PAGE_EXISTS;
    }
}

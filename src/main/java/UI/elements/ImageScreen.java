/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package UI.elements;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;
import utilities.imageFilters.BlurFilter;
import utilities.imageFilters.ContrastFilter;
import utilities.imageFilters.ImageFilter;
import utilities.imageFilters.SaturationFilter;

/**
 * *****************************
 */
public class ImageScreen extends JPanel {

    private BufferedImage image;
    private BufferedImage filteredimage;
    private Map<ImageFilter, Integer> activeFilters;

    public ImageScreen() {
        super();
    }

    public void setActiveFilters(Map<ImageFilter, Integer> activeFilters) {
        this.activeFilters = activeFilters;
        applyFilters();
        this.repaint();
    }

    public void setImage(BufferedImage image) {
        this.image = image;
        applyFilters();
        this.repaint();

    }

    public void toggleFilter(ImageFilter filter) {

        // toggle filter
        applyFilters();
        repaint();

    }

    private void applyFilters() {
        filteredimage = image;
        if (activeFilters == null || activeFilters.isEmpty()) {
            return;
        }
        for (Map.Entry<ImageFilter, Integer> entry : activeFilters.entrySet()) {
            ImageFilter key = entry.getKey();
            Integer value = entry.getValue();
            filteredimage = key.applyFilter(filteredimage, value);
        }
        //filteredimage = ImageFilteringUtil.brightness(image, 50);
    }

    private void drawStringAtCenter(Graphics2D g2d, String string) {
        float fontsize = this.getHeight() / 20;
        g2d.setStroke(new BasicStroke(2));
        g2d.setFont(new Font("Noto Serif", Font.BOLD, (int) fontsize));
        g2d.setPaint(new Color(200, 200, 200));
        g2d.drawString(
                string,
                this.getWidth() / 2 - (fontsize * string.length() / 5),
                this.getHeight() / 2 + fontsize
        );

    }

    private void drawImage(Graphics2D g2d) {
        g2d.setColor(Color.black);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        if (image == null) {
            return;
        }
        // Clear the panel background with black color
        g2d.setColor(Color.black);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        // Calculate image aspect ratio (Width / Height)
        double imageRatio = (double) image.getWidth(this) / image.getHeight(this);
        double panelRatio = (double) getWidth() / getHeight();

        int drawWidth;
        int drawHeight;
        int x = 0;
        int y = 0;

        // Scale image to fit inside the panel while maintaining aspect ratio
        if (panelRatio > imageRatio) {
            // Panel is wider than the image -> fit to height
            drawHeight = getHeight();
            drawWidth = (int) (drawHeight * imageRatio);
            x = (getWidth() - drawWidth) / 2; // Center horizontally
        } else {
            // Panel is taller than the image -> fit to width
            drawWidth = getWidth();
            drawHeight = (int) (drawWidth / imageRatio);
            y = (getHeight() - drawHeight) / 2; // Center vertically
        }

        // Draw the scaled and centered image
        g2d.drawImage(filteredimage, x, y, drawWidth, drawHeight, this);
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        if (image == null) {
            drawStringAtCenter(g2d, "you shouldnt be seeing this... :(");
        } else {
            drawImage(g2d);
        }
    }

}

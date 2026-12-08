/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UI.elements;

import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.color.ColorSpace;
import java.awt.image.ColorConvertOp;

/**
 *
 * @author Amani Kherraz
 */
public class ImageFilteringUtil {

    public static BufferedImage blur(BufferedImage image, int intensity) {
        if (intensity < 0 || intensity > 100) {
            throw new IllegalArgumentException("Intensity must be between 0 and 100");
        }
        // complex size down then size up smoothly
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        ConvolveOp op = new ConvolveOp(new Kernel(intensity, intensity, getKernel(intensity)), ConvolveOp.EDGE_NO_OP, null);
        op.filter(image, temp);
        Graphics2D g2d = temp.createGraphics();
        g2d.drawImage(temp, 0, 0, image.getWidth(), image.getHeight(), null);
        g2d.dispose();
        return temp;
    }

    public static BufferedImage brightness(BufferedImage image, int intensity) {
        // chech arguments
        if (intensity < -50 || intensity > 50) {
            throw new IllegalArgumentException("Intensity must be between 0 and 100");
        }
        // BufferedImage temp = image clone it
        int r = 0, g = 0, b = 0, rgb = 0, p = 0;
        int amount = (int) (intensity * 255 / 100);
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                rgb = image.getRGB(x, y);
                r = ((rgb >> 16) & 0xff) + amount;
                g = ((rgb >> 8) & 0xff) + amount;
                b = (rgb & 0xff) + amount;
                //clamp to to 255
                // Clamp RGB values to 255
                if (r > 255) {
                    r = 255;
                }
                if (g > 255) {
                    g = 255;
                }
                if (b > 255) {
                    b = 255;
                }
                p = (255 << 24) | (r << 16) | (g << 8) | b;
                temp.setRGB(x, y, p);
            }
        }
        return temp;
    }

    public static BufferedImage saturation(BufferedImage image, int intensity) {
        // chech arguments
        if (intensity < -50 || intensity > 50) {
            throw new IllegalArgumentException("Intensity must be between 0 and 100");
        }
        // BufferedImage temp = image clone it
        int r = 0, g = 0, b = 0, rgb = 0, p = 0;
        int amount = (int) (intensity * 255 / 100);
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                rgb = image.getRGB(x, y);
                r = ((rgb >> 16) & 0xff) + amount;
                g = ((rgb >> 8) & 0xff) + amount;
                b = (rgb & 0xff) + amount;
                if (r > 255) {
                    r = 255;
                }
                if (g > 255) {
                    g = 255;
                }
                if (b > 255) {
                    b = 255;
                }
                p = (255 << 24) | (r << 16) | (g << 8) | b;
                temp.setRGB(x, y, p);
            }
        }
        return temp;
    }

    private static float[] getKernel(int intensity) {
        return new float[intensity * intensity];
    }

}

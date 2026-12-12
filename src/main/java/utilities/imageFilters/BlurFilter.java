/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilities.imageFilters;

import java.awt.image.BufferedImage;

/**
 *
 * @author Amani Kherraz
 */
public class BlurFilter implements ImageFilter {

    static final int min = -50;
    static final int max = 50;

    @Override
    public int getMax() {
        return max;
    }

    @Override
    public int getmin() {
        return min;
    }

    @Override
    public BufferedImage applyFilter(BufferedImage image, int intensity) {
        float percentage = (float) intensity / 100;
        return ImageFilteringUtil.quickBlur(image, percentage);
    }

}

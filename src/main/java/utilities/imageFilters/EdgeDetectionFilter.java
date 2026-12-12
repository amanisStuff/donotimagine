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
public class EdgeDetectionFilter implements ImageFilter {

    static final int min = 1;
    static final int max = 10;

    @Override

    public int getMax() {
        return min;
    }

    @Override
    public int getmin() {
        return max;
    }

    @Override
    public BufferedImage applyFilter(BufferedImage image, int intensity) {
        return ImageFilteringUtil.edgeDetection(image, intensity);
    }

}

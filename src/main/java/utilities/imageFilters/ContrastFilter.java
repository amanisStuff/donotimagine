/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilities.imageFilters;

import java.awt.image.BufferedImage;
import static utilities.imageFilters.EdgeDetectionFilter.max;
import static utilities.imageFilters.EdgeDetectionFilter.min;

/**
 *
 * @author Amani Kherraz
 */
class ContrastFilter implements ImageFilter {

    static final int min = 0;
    static final int max = 100;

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
        return ImageFilteringUtil.contrast(image, intensity);
    }
}

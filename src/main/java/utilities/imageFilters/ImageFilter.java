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
public interface ImageFilter {

    static final int min = -50;
    static final int max = 50;

    public static int[] getbounds() {
        int[] bounds = {min, max};
        return bounds;
    }

    public int getMax();

    public int getmin();

    public BufferedImage applyFilter(BufferedImage image, int intensity);

}

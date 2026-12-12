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

    public int getMax();

    public int getmin();

    public BufferedImage applyFilter(BufferedImage image, int intensity);

}

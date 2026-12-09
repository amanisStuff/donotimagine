/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UI.elements;

import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.IntStream;

/**
 *
 * @author Amani Kherraz
 */
public class ImageFilteringUtil {

    public static BufferedImage blur(BufferedImage image, int intensity) {
        float[][] kernel = {
            {.75f, .15f, .75f, .75f, .75f},
            {.75f, .15f, .75f, .75f, .75f},
            {.75f, .15f, .5f, .75f, .75f},
            {.75f, .15f, .75f, .75f, .75f},
            {.75f, .15f, .75f, .75f, .75f},};
        return applyKernalFilter(image, kernel);
    }

    private float[][] createBlurKernel(int depth) {
        float[][] kernel = {{1}};
        for (int i = 0; i < depth; i++) {
            for (int j = 0; j < kernel.length; j++) {
                for (int k = 0; k < kernel.length; k++) {

                }
            }
            for (int j = 0; j < kernel.length; j++) {
                for (int k = 0; k < kernel.length; k++) {
                    if (kernel[j][k] == 0) {
                        kernel[j][k] = 0.5f / ((depth + 2) ^ 2 - (depth - 2) ^ 2);
                    }
                }
            }
        }
        throw new UnsupportedOperationException();
    }

    // kernal getkernalsum(kernal)
    private static float getKernelSum(float[][] kernel) {
        float sum = 0;
        for (int i = 0; i < kernel.length; i++) {
            for (int j = 0; j < kernel[0].length; j++) {
                sum += kernel[i][j];
            }
        }
        return sum;
    }

    private static float[][] scaleKernal(float[][] kernel, float scaler) {
        float[][] new_kernel = Arrays.copyOf(kernel, kernel.length);
        for (int i = 0; i < new_kernel.length; i++) {
            for (int j = 0; j < new_kernel[0].length; j++) {
                new_kernel[i][j] *= scaler;
            }
        }
        return new_kernel;
    }

    public static BufferedImage brightness(BufferedImage image, int intensity) {
        // chech arguments
        if (intensity < -50 || intensity > 50) {
            throw new IllegalArgumentException("Intensity must be between 0 and 100");
        }
        // BufferedImage temp = image clone it
        //int r = 0, g = 0, b = 0, rgb = 0, p = 0;
        int amount = (int) (intensity * 255 / 100);
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        IntStream.range(0, image.getWidth()).parallel().forEach((x) -> {
            IntStream.range(0, image.getHeight()).parallel().forEach((y) -> {
                int rgb = image.getRGB(x, y);
                int r = ((rgb >> 16) & 0xff) + amount;
                int g = ((rgb >> 8) & 0xff) + amount;
                int b = (rgb & 0xff) + amount;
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
                int p = (255 << 24) | (r << 16) | (g << 8) | b;
                temp.setRGB(x, y, p);
            });
        });
        return temp;
    }

    public static BufferedImage saturation(BufferedImage image, int intensity) {
        // chech arguments
        if (intensity < -100 || intensity > 100) {
            throw new IllegalArgumentException("Intensity must be between 0 and 100");
        }
        // BufferedImage temp = image clone it

        float amount = (intensity / 100f);
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        temp = applyColorFilter(
                image, (pixel) -> {
                    int[] argb = splitARGB(pixel);
                    int a = argb[0], r = argb[1], g = argb[2], b = argb[3], gray = (int) (0.299f * r + 0.587f * g + 0.114f * b);
                    int r_diffrence = r - gray;
                    int g_diffrence = g - gray;
                    int b_diffrence = b - gray;
                    r = r + (int) (r_diffrence * amount);
                    g = g + (int) (g_diffrence * amount);
                    b = b + (int) (b_diffrence * amount);

                    int[] new_argb = {a, r, g, b};
                    return clampARGB(new_argb);
                });

        return temp;
    }

    private static int clampARGB(int[] argb) {
        // Clamp ARGB values to their valid ranges
        for (int i = 1; i < argb.length; i++) {
            if (argb[i] > 255) {
                argb[i] = 255;
            } else if (argb[i] < 0) {
                argb[i] = 0;
            }
        }
        return (argb[0] << 24) | (argb[1] << 16) | (argb[2] << 8) | argb[3];
    }

    private static int[] splitARGB(int argb) {
        int a = ((argb >> 24) & 0xff);
        int r = ((argb >> 16) & 0xff);
        int g = ((argb >> 8) & 0xff);
        int b = (argb & 0xff);
        return new int[]{a, r, g, b};
    }

    private static BufferedImage applyColorFilter(BufferedImage image, Function<Integer, Integer> operation) {
        // color filters (as far as we're concerned, is a filter that takes a single pixel and to another
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        IntStream.range(0, image.getWidth()).parallel().forEach((x) -> {
            IntStream.range(0, image.getHeight()).parallel().forEach((y) -> {
                int output_pixel = operation.apply(image.getRGB(x, y));
                temp.setRGB(x, y, output_pixel);
            });
        });
        return temp;
    }

    private static BufferedImage applyKernalFilter(BufferedImage image, float[][] kernel) {
        if (kernel.length <= 2 || kernel[0].length <= 2) {
            throw new IllegalArgumentException("Kernel must be at least 3x3");

        }
        if (kernel.length != kernel[0].length) {
            throw new IllegalArgumentException("Kernel must be square");
        }
        if (kernel.length % 2 == 0) {
            throw new IllegalArgumentException("Kernel size must be odd");
        }

        //temp image padding and other things idk..
        int kernal_radiaus = kernel.length / 2;
        BufferedImage padded_image = new BufferedImage(image.getWidth() + kernal_radiaus, image.getHeight() + kernal_radiaus, BufferedImage.TYPE_INT_ARGB);
        System.out.println("UI.elements.ImageFilteringUtil.applyKernalFilter()");
        System.out.println("kernal length: " + kernel.length);
        System.out.println("kernal radius: " + kernal_radiaus);

        Graphics2D g2d = padded_image.createGraphics();
        g2d.drawImage(image, kernal_radiaus, kernal_radiaus, null);
        g2d.dispose();
        BufferedImage temp = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        IntStream.range(0, image.getWidth()).parallel().forEach((x) -> {
            IntStream.range(0, image.getHeight()).parallel().forEach((y) -> {
                // Calculate the sum of surrounding pixels
                float[] sum = {0, 0, 0, 0};
                for (int i = -kernal_radiaus; i <= kernal_radiaus; i++) {
                    for (int j = -kernal_radiaus; j <= kernal_radiaus; j++) {
                        int px = x + i, py = y + j;
                        if (px >= 0 && px < image.getWidth() && py >= 0 && py < image.getHeight()) {
                            int surouding_pixel = padded_image.getRGB(px, py);
                            int[] split_pixel = splitARGB(surouding_pixel);
                            //calculate the sum
                            for (int k = 0; k < sum.length; k++) {
                                sum[k] = split_pixel[k] + kernel[kernal_radiaus + i][kernal_radiaus + j];
                            }
                        }
                    }
                }
                int[] output_argb = {
                    (int) sum[0],
                    (int) sum[1],
                    (int) sum[2],
                    (int) sum[3],};
                int output_pixel = clampARGB(output_argb);
                temp.setRGB(x, y, output_pixel);
            });
        });
        return temp;
    }

    private static float[] getKernel(int intensity) {
        return new float[intensity * intensity];
    }

}

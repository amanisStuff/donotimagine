/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UI.elements;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.awt.image.Kernel;

/**
 *
 * @author Amani Kherraz
 */
public class ImageFilteringUtil {

    public static BufferedImage quickBlur(BufferedImage image, float proportion) {
        if (proportion > 1 || proportion < 0.001) {
            throw new IllegalArgumentException("the proportion needs to be between .001 and 1 got " + proportion);
        }
        int depth = (int) (image.getWidth() * proportion);
        return quickBlur(image, depth);
    }

    public static BufferedImage contrast(BufferedImage image, int intensity) {

        return applyColorFilter(image, (pixel) -> {
            int[] argb = splitARGB(pixel);
            for (int color_index = 1; color_index < argb.length; color_index++) {
                if (argb[color_index] > 255 / 2) {
                    argb[color_index] += intensity;
                }
                if (argb[color_index] < 255 / 2) {
                    argb[color_index] -= intensity;
                }
            }
            int combined_rgba = clampARGB(argb);
            return combined_rgba;
        });
    }

    public static BufferedImage edgeDetection(BufferedImage image, int depth) {
        float[][] kernel = createEdgeDetectionKernel(depth);
        BufferedImage edged = applyKernelFilter(image, kernel);
        return edged;
    }

    private static float[][] createEdgeDetectionKernel(int depth) {
        int width = depth * 2 + 1;
        System.out.println(width);
        float radius = (float) Math.sqrt(depth * depth + depth * depth);
        int center = depth;
        float[][] kernel = new float[width][width];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                int x_sign = (j > center) ? -1 : 1;
                int y_sign = (i > center) ? -1 : 1;
                float distance = (float) Math.sqrt((i - center) * (i - center) + (j - center) * (j - center));
                kernel[i][j] = (radius - distance) * x_sign * y_sign;
            }
        }
        //notrmalize
        float kernel_scaler = 1 / getKernelSum(kernel);
        kernel = kernel = scaleKernal(kernel, kernel_scaler);
        for (int i = 0; i < width; i++) {
            System.out.print(i + ":     ");
            for (int j = 0; j < width; j++) {
                System.out.print(kernel[i][j] + " ");

            }
            System.out.println();
        }
        return kernel;
    }

    public static BufferedImage quickBlur(BufferedImage image, int depth) {
        if (image == null) {
            throw new IllegalArgumentException("null image ");
        }
        int original_width = image.getWidth();
        int original_height = image.getHeight();
        int small_width = original_width - depth;
        int small_height = original_height - depth;
        if (small_height < 10 || small_width < 10) {
            // make small width 10 and the height proportunnate to it
            small_width = 10;
            small_height = (int) (small_width * original_height / original_width);
        }

        BufferedImage small = new BufferedImage(small_width, small_height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D gSmall = small.createGraphics();
        try {
            gSmall.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            gSmall.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
            gSmall.drawImage(image, 0, 0, small_width, small_height, null);
        } finally {
            gSmall.dispose();
        }

        small = blur(small, 3);
        small = small.getSubimage(3, 3, small_width - 9, small_height - 9);
        BufferedImage blurred = new BufferedImage(original_width, original_height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D gLarge = blurred.createGraphics();
        try {
            gLarge.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            gLarge.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
            gLarge.drawImage(small, 0, 0, original_width, original_height, null);
        } finally {
            gLarge.dispose();
        }

        return blurred;
    }

    public static BufferedImage blur(BufferedImage image, int depth) {
        float[][] kernel = createBlurKernel(depth);
        System.out.println(kernel);
        return applyKernelFilter(image, kernel);
    }

    private static float[][] createBlurKernel(int depth) {
        int width = depth * 2 + 1;
        System.out.println(width);
        float radius = (float) Math.sqrt(depth * depth + depth * depth);
        int center = depth;
        float[][] kernel = new float[width][width];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                float distance = (float) Math.sqrt((i - center) * (i - center) + (j - center) * (j - center));
                kernel[i][j] = radius - distance;
            }
        }
        //notrmalize
        float kernel_scaler = 1 / getKernelSum(kernel);
        kernel = kernel = scaleKernal(kernel, kernel_scaler);
        for (int i = 0; i < width; i++) {
            System.out.print(i + ":     ");
            for (int j = 0; j < width; j++) {
                System.out.print(kernel[i][j] + " ");

            }
            System.out.println();
        }
        return kernel;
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
            for (int y = 0; y < image.getHeight(); y++) {
                int output_pixel = operation.apply(image.getRGB(x, y));
                temp.setRGB(x, y, output_pixel);
            }
        });
        return temp;
    }

    private static BufferedImage applyKernelFilter(BufferedImage image, float[][] kernel2D) {
        int size = kernel2D.length;
        float[] flatKernel = new float[size * size];
        for (int y = 0; y < size; y++) {
            System.arraycopy(kernel2D[y], 0, flatKernel, y * size, size);
        }
        Kernel kernel = new Kernel(size, size, flatKernel);
        ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_ZERO_FILL, null);
        return op.filter(image, null);
    }

    private static float[] getKernel(int intensity) {
        return new float[intensity * intensity];
    }

}

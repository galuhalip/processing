package imageprocessing;

import java.awt.image.BufferedImage;
import java.awt.Color;

public class ImageProcessor {

    // Konversi ke grayscale
    public static BufferedImage toGrayscale(BufferedImage original) {
        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage grayscale = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color c = new Color(original.getRGB(x, y));

                int r = c.getRed();
                int g = c.getGreen();
                int b = c.getBlue();

                // Rumus grayscale sederhana (average)
                int gray = (r + g + b) / 3;

                Color newColor = new Color(gray, gray, gray);
                grayscale.setRGB(x, y, newColor.getRGB());
            }
        }

        return grayscale;
    }

    // Ubah brightness (value bisa negatif = lebih gelap, positif = lebih terang)
    public static BufferedImage adjustBrightness(BufferedImage original, int value) {
        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color c = new Color(original.getRGB(x, y));

                int r = clamp(c.getRed() + value);
                int g = clamp(c.getGreen() + value);
                int b = clamp(c.getBlue() + value);

                Color newColor = new Color(r, g, b);
                result.setRGB(x, y, newColor.getRGB());
            }
        }

        return result;
    }

    // Supaya nilai tetap di 0–255
    private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 255) return 255;
        return value;
    }
}

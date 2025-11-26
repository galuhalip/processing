package imageprocessing;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        try {
            File inputFile = new File("input.jpg");
            BufferedImage originalImage = ImageIO.read(inputFile);

            // 1. Grayscale
            BufferedImage grayImage = ImageProcessor.toGrayscale(originalImage);
            ImageIO.write(grayImage, "jpg", new File("output_gray.jpg"));
            System.out.println("Gambar grayscale disimpan sebagai output_gray.jpg");

            // 2. Brightness +50
            BufferedImage brightImage = ImageProcessor.adjustBrightness(originalImage, 50);
            ImageIO.write(brightImage, "jpg", new File("output_bright.jpg"));
            System.out.println("Gambar terang disimpan sebagai output_bright.jpg");

            // 3. Brightness -50
            BufferedImage darkImage = ImageProcessor.adjustBrightness(originalImage, -50);
            ImageIO.write(darkImage, "jpg", new File("output_dark.jpg"));
            System.out.println("Gambar gelap disimpan sebagai output_dark.jpg");

        } catch (IOException e) {
            System.out.println("Terjadi error saat memproses gambar: " + e.getMessage());
        }
    }
}

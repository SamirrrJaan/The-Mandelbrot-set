import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class Image {
    int width;
    int height;
    private BufferedImage img;
    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    public void setPixel(int x, int y, int col) {
        img.setRGB(x, y ,col);
    }

    public void createImage(String[] params) throws IOException {
        File f = new File("Mandelbrot" + Arrays.toString(params) + ".png");
        ImageIO.write(img, "PNG", f);
    }
}

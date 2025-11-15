import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Image {
    int width;
    int height;
    private BufferedImage img;
    private File f;
    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    public void setPixel(int x, int y, int col) {
        if((x <= width/3) && (x >= -width*2/3) && (y >= -height/2) && (y <= height/2)) {
            img.setRGB(x + width*2/3,-y + height/2,col);
        }
    }

    public void createImage() throws IOException {
        f = new File("Mandelbrot.png");
        ImageIO.write(img, "PNG", f);
    }
}

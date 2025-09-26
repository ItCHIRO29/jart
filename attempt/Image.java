import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Image implements Displayable {
    private final BufferedImage img;
    private final Graphics graphics;

    public Image(int width, int height) {
        img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        graphics = img.getGraphics();
        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, width, height);  // Fill the entire image
    }

    @Override
    public void display(int x, int y, Color color) {
        graphics.setColor(color);
        graphics.fillRect(x, y, 1, 1);  // Draw a single pixel
    }

    @Override
    public void save(String filename) {
        try {
            ImageIO.write(img, "PNG", new File(filename));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getWidth() {
        return img.getWidth();
    }

    public int getHeight() {
        return img.getHeight();
    }
}

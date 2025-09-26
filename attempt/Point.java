import java.util.Random;

public class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static Point random(int width, int height) {
        Random rand = new Random();
        return new Point(rand.nextInt(width), rand.nextInt(height));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

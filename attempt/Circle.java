import java.awt.Color;

public class Circle implements Drawable {
    private final Point center;
    private final int radius;

    public Circle(Point center, int radius) {
        this.center = center;
        this.radius = radius;
    }

    public static Circle random(int width, int height) {
        Point center = Point.random(width, height);
        int radius = (int) (Math.random() * height / 2);
        return new Circle(center, radius);
    }

    @Override
    public void draw(Displayable displayable) {
        Color color = new Color((int) (Math.random() * 0x1000000));
        for (int i = 0; i < 360; i++) {
            double angle1 = Math.toRadians(i);
            double angle2 = Math.toRadians(i + 1);
            int x1 = (int) (center.getX() + radius * Math.cos(angle1));
            int y1 = (int) (center.getY() + radius * Math.sin(angle1));
            int x2 = (int) (center.getX() + radius * Math.cos(angle2));
            int y2 = (int) (center.getY() + radius * Math.sin(angle2));
            new Line(new Point(x1, y1), new Point(x2, y2), color).draw(displayable);
        }
    }

    @Override
    public Color getColor() {
        return Color.BLACK;
    }
}

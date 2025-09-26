import java.awt.Color;

public class Triangle implements Drawable {
    private final Point a;
    private final Point b;
    private final Point c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public void draw(Displayable displayable) {
        Color color = new Color((int) (Math.random() * 0x1000000));
        new Line(a, b, color).draw(displayable);
        new Line(b, c, color).draw(displayable);
        new Line(c, a, color).draw(displayable);
    }

    @Override
    public Color getColor() {
        return Color.RED;
    }
}

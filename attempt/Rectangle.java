import java.awt.Color;

public class Rectangle implements Drawable {
    private final Point topLeft;
    private final Point bottomRight;
    private final Color color;

    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
        this.color = new Color((int) (Math.random() * 0x1000000));
    }

    @Override
    public void draw(Displayable displayable) {
        new Line(topLeft, new Point(bottomRight.getX(), topLeft.getY()), color).draw(displayable);
        new Line(new Point(bottomRight.getX(), topLeft.getY()), bottomRight, color).draw(displayable);
        new Line(bottomRight, new Point(topLeft.getX(), bottomRight.getY()), color).draw(displayable);
        new Line(new Point(topLeft.getX(), bottomRight.getY()), topLeft, color).draw(displayable);
    }

    @Override
    public Color getColor() {
        return color;
    }
}

import java.awt.Color;

public class Line implements Drawable {
    private final Point start;
    private final Point end;
    private final Color color;

    public Line(Point start, Point end, Color color) {
        this.start = start;
        this.end = end;
        this.color = color;
    }

    @Override
    public void draw(Displayable displayable) {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        double xIncrement = dx / (double) steps;
        double yIncrement = dy / (double) steps;
        double x = start.getX();
        double y = start.getY();

        for (int i = 0; i <= steps; i++) {
            displayable.display((int) Math.round(x), (int) Math.round(y), color);
            x += xIncrement;
            y += yIncrement;
        }
    }

    @Override
    public Color getColor() {
        return color;
    }
}

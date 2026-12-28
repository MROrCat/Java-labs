import java.util.Arrays;

public class Polyline {
    private final Point[] points;

    public Polyline(Point... points) {
        if (points == null) {
            throw new IllegalArgumentException("Массив точек не может быть null");
        }
        this.points = Arrays.copyOf(points, points.length);
    }

    public Point[] getPoints() {
        return Arrays.copyOf(points, points.length);
    }

    @Override
    public String toString() {
        return "Линия " + Arrays.toString(points);
    }
}

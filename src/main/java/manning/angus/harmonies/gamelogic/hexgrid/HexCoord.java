package manning.angus.harmonies.gamelogic.hexgrid;

import javafx.geometry.Point2D;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class HexCoord implements Comparable {
    public static final HexCoord[] NEIGHBOURS = {new HexCoord(0,-1), new HexCoord(1, -1), new HexCoord(1, 0), new HexCoord(0, 1), new HexCoord(-1, 1), new HexCoord(-1, 0)};
    private int s;
    private int y;

    public HexCoord(int s, int y) {
        this.s = s;
        this.y = y;
    }

    public void setS(int s) {
        this.s = s;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getS() {
        return s;
    }

    public int getY() {
        return y;
    }

    public HexCoord addTo(HexCoord other) {
        return new HexCoord(s + other.getS(), y + other.getY());
    }

    @Override
    public String toString() {
        return "(" + s + ", " + y + ")";
    }

    @Override
    public boolean equals(Object o) {
        HexCoord other = (HexCoord) o;
        return (other.getS() == s && other.getY() == y);
    }

    @Override
    public int compareTo(Object o) {
        HexCoord other = (HexCoord) o;
        int sComp = s - other.getS();
        if (sComp == 0) {
            return y - other.getY();
        } else {
            return sComp;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(s, y);
    }

    public Point2D toCartesian() {
        return new Point2D((Math.sqrt(3) / 2) * s, y + 0.5 * s);
    }

    public static HexCoord fromCartesian(Point2D coord) {
        return fromCartesian(coord.getX(), coord.getY());
    }

    public static HexCoord fromCartesian(double x, double y) {
        double si = x / (Math.sqrt(3) / 2);
        double yi = y - 0.5 * si;

        List<HexCoord> potentials = List.of(
                new HexCoord((int) Math.floor(si), (int) Math.floor(yi)),
                new HexCoord((int) Math.floor(si), (int) Math.ceil(yi)),
                new HexCoord((int) Math.ceil(si), (int) Math.floor(yi)),
                new HexCoord((int) Math.ceil(si), (int) Math.ceil(yi))
        );

        return potentials.stream().sorted(Comparator.comparingDouble(coord -> coord.toCartesian().distance(x, y))).findFirst().get();
    }

//    Rotates coordinate x degrees clockwise about the origin and round to the nearest grid space
    public HexCoord rotate(double degrees) {
        double radians = Math.toRadians(degrees);
        Point2D cartesian = toCartesian();
        double new_x = cartesian.getX() * Math.cos(radians) - cartesian.getY() * Math.sin(radians);
        double new_y = cartesian.getX() * Math.sin(radians) + cartesian.getY() * Math.cos(radians);
        return fromCartesian(new_x, new_y);
    }

//    Test main method
    public static void main(String[] args) {
        HexCoord coord = new HexCoord(0, 1);
        for (int i = 0; i <= 360; i += 60) {
            System.out.println("Rotating " + coord + " " + i + " degrees gives " + coord.rotate(i));
        }
        System.out.println("Rotating (2,-1) 60 degrees gives " + new HexCoord(2,-1).rotate(60) + " (expected (1,1))");
    }
}
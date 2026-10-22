package manning.angus.harmonies.gamelogic.hexgrid;

import com.fasterxml.jackson.annotation.JsonKey;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.geometry.Point2D;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.Tile;

import java.util.*;

public class HexCoord implements Comparable {
    public static final HexCoord[] NEIGHBOURS = {new HexCoord(0,-1), new HexCoord(1, -1), new HexCoord(1, 0), new HexCoord(0, 1), new HexCoord(-1, 1), new HexCoord(-1, 0)};
    private int s;
    private int y;

    public HexCoord(@JsonProperty("s") int s, @JsonProperty("y") int y) {
        this.s = s;
        this.y = y;
    }

    public HexCoord(String string) {
        string = string.substring(1, string.length() - 1);
        String[] splitCoord = string.split(",");
        this.s = Integer.parseInt(splitCoord[0].strip());
        this.y = Integer.parseInt(splitCoord[1].strip());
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
    @JsonKey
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

        return potentials.stream().min(Comparator.comparingDouble(coord -> coord.toCartesian().distance(x, y))).get();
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


        coord = new HexCoord(-3,7);
        ObjectMapper mapper = new ObjectMapper();

        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(coord);
            System.out.println(json);
            HexCoord readCoord = mapper.readerFor(HexCoord.class).readValue(json);
            System.out.println(readCoord);
        } catch (Exception e) {
            e.printStackTrace();
        }

        TypeReference<Map<HexCoord, SpaceContents>> typeRef = new TypeReference<Map<HexCoord, SpaceContents>>() {};
        Map<HexCoord, SpaceContents> test = Map.of(new HexCoord(1,0), new SpaceContents(1, Tile.FIELD));
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
            System.out.println(json);
            Map<HexCoord, SpaceContents> readCoord = mapper.readerFor(typeRef).readValue(json);
            System.out.println(readCoord);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package manning.angus.harmonies.gameLogic;

public class HexCoord {
    public static final HexCoord[] NEIGHBOURS = {new HexCoord(0,-1), new HexCoord(1, -1), new HexCoord(1, 1), new HexCoord(0, 1), new HexCoord(-1, 1), new HexCoord(-1, -1)};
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
}

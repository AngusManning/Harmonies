package manning.angus.harmonies.gameLogic;

import java.util.ArrayList;

public interface HexGrid<T> {
    T getCell(HexCoord coord);
    void setCell(T value, HexCoord coord);
    boolean isInGrid(HexCoord coord);
    default ArrayList<HexCoord> getNeighbours(HexCoord coord) {
        int s = coord.getS();
        int y = coord.getY();

        ArrayList<HexCoord> neighbours = new ArrayList<>();
        for (int[] vector : HexCoord.NEIGHBOURS) {
            HexCoord neighbour = new HexCoord(s + vector[0], y + vector[1]);
            if (isInGrid(neighbour)) {
                neighbours.add(neighbour);
            }
        }

        return neighbours;
    }}

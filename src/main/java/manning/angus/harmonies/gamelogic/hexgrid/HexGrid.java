package manning.angus.harmonies.gamelogic.hexgrid;

import java.util.ArrayList;

public interface HexGrid<T> extends Iterable<T>{
    T getCell(HexCoord coord);
    void setCell(HexCoord coord, T value);
    boolean isInGrid(HexCoord coord);
    default ArrayList<HexCoord> getNeighbours(HexCoord coord) {
        int s = coord.getS();
        int y = coord.getY();

        ArrayList<HexCoord> neighbours = new ArrayList<>();
        for (HexCoord vector : HexCoord.NEIGHBOURS) {
            HexCoord neighbour = coord.addTo(vector);
            if (isInGrid(neighbour)) {
                neighbours.add(neighbour);
            }
        }

        return neighbours;
    }

    @Override
    HexGridIterator<T> iterator();
}

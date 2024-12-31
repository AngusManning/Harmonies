package manning.angus.harmonies.gameLogic;

import javafx.util.Pair;

import java.util.Iterator;

public class RectHexGridIterator<T> implements Iterator<T> {
    private RectHexGrid<T> grid;
    private HexCoord current;
    public RectHexGridIterator(RectHexGrid<T> grid) {
        this.grid = grid;
    }
    @Override
    public boolean hasNext() {
        return grid.isInGrid(nextCoord());
    }

    @Override
    public T next() {
        T item = grid.getCell(current);
        current = nextCoord();
        return item;
    }

    public Pair<HexCoord, T> nextKV() {
        Pair<HexCoord, T> pair = new Pair<>(current, grid.getCell(current));
        current = nextCoord();
        return pair;
    }

    public HexCoord nextCoord() {
        int[] gridCoord = grid.hexCoordToGridCoord(current);
        gridCoord[0]++;
        if (gridCoord[0] >= grid.getWidth()) {
            gridCoord[0] = 0;
            gridCoord[1]++;
        }
        return grid.gridCoordToHexCoord(gridCoord);
    }
}

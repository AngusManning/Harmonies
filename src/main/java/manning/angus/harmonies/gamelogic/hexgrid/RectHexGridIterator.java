package manning.angus.harmonies.gamelogic.hexgrid;

import javafx.util.Pair;

public class RectHexGridIterator<T> implements HexGridIterator<T> {
    private RectHexGrid<T> grid;
    private HexCoord current;
    public RectHexGridIterator(RectHexGrid<T> grid) {
        this.grid = grid;
        current = new HexCoord(0, 0);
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
        HexCoord next = grid.gridCoordToHexCoord(gridCoord);

        if (!grid.isInGrid(next)) {
            gridCoord[0]++;
            if (gridCoord[0] >= grid.getWidth()) {
                gridCoord[0] = 0;
                gridCoord[1]++;
            }
            next = grid.gridCoordToHexCoord(gridCoord);
        }
        return next;
    }
}

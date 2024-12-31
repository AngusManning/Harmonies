package manning.angus.harmonies.gameLogic;

import java.util.ArrayList;
import java.util.Iterator;

public class RectHexGrid<T> implements HexGrid<T>, Iterable<T> {
    private final int width;
    private final int height;
    private final T[][] grid;
    private final boolean isInternal;

    public RectHexGrid(int width, int height, boolean isInternal) {
        this.width = width;
        this.height = height;
        grid = (T[][]) new Object[width][height];
        this.isInternal = isInternal;
    }

    @Override
    public T getCell(HexCoord coord) {
        if (isInGrid(coord)) {
            int[] gridCoord = hexCoordToGridCoord(coord);
            return grid[gridCoord[0]][gridCoord[1]];
        } else {
            throw new IndexOutOfBoundsException("Index " + coord + " out of range");
        }
    }

    @Override
    public void setCell(T value, HexCoord coord) {
        if (isInGrid(coord)) {
            int[] gridCoord = hexCoordToGridCoord(coord);
            grid[gridCoord[0]][gridCoord[1]] = value;
        } else {
            throw new IndexOutOfBoundsException("Index " + coord + " out of range");
        }
    }

    @Override
    public boolean isInGrid(HexCoord coord) {
        int[] gridCoord = hexCoordToGridCoord(coord);
        boolean inRectangle = (0 <= gridCoord[0] && gridCoord[0] < width) && (0 <= gridCoord[1] && gridCoord[1] < height);
        if (isInternal) {
            inRectangle &= !(gridCoord[0] % 2 == 1 && gridCoord[2] == height - 1);
        }
        return inRectangle;
    }

    public int[] hexCoordToGridCoord(HexCoord coord) {
        int s = coord.getS();
        int y = coord.getY();

        return new int[] {s, y + (s/2)};
    }

    public HexCoord gridCoordToHexCoord(int[] coord) {
        return new HexCoord(coord[0], coord[1] - (coord[0]/2));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isInternal() {
        return isInternal;
    }

    public RectHexGridIterator<T> iterator() {
        return new RectHexGridIterator<>(this);
    }
}

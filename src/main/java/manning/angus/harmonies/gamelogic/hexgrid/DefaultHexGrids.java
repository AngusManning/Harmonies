package manning.angus.harmonies.gamelogic.hexgrid;

import java.util.function.Supplier;

public class DefaultHexGrids {
    public static <T> HexGrid<T> rectangularHexGrid(int width, int height, Supplier<T> initialiser) {
        DynamicHexGrid<T> grid = new DynamicHexGrid<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (x % 2 != 1 || y != height - 1) {
                    grid.addCell(new HexCoord(x, y - (x/2)), initialiser.get());
                }
            }
        }
        return grid;
    }
}

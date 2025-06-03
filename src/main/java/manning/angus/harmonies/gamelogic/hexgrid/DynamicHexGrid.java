package manning.angus.harmonies.gamelogic.hexgrid;

import javafx.util.Pair;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class DynamicHexGrid<T> implements HexGrid<T>{
    private final TreeMap<HexCoord, T> cells;

    public DynamicHexGrid() {
        cells = new TreeMap<>();
    }

    public void addCell(HexCoord position, T value) {
        cells.put(position, value);
    }

    public void setCell(HexCoord position, T value) {
        cells.replace(position, value);
    }

    public T getCell(HexCoord position) {
        return cells.get(position);
    }

    @Override
    public boolean isInGrid(HexCoord coord) {
        return cells.containsKey(coord);
    }

    @Override
    public HexGridIterator<T> iterator() {
        return new HexGridIterator<T>() {
            private Iterator<Map.Entry<HexCoord, T>> mapIterator = cells.entrySet().iterator();
            @Override
            public Pair<HexCoord, T> nextKV() {
                var entry = mapIterator.next();
                return new Pair<>(entry.getKey(), entry.getValue());
            }

            @Override
            public HexCoord nextCoord() {
                return mapIterator.next().getKey();
            }

            @Override
            public boolean hasNext() {
                return mapIterator.hasNext();
            }

            @Override
            public T next() {
                return mapIterator.next().getValue();
            }
        };
    }
}

package manning.angus.harmonies.gamelogic.hexgrid;

import javafx.util.Pair;

import java.util.Iterator;

public interface HexGridIterator<T> extends Iterator<T> {
    Pair<HexCoord, T> nextKV();

    HexCoord nextCoord();
}

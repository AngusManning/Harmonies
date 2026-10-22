package manning.angus.harmonies.gamelogic.card;

import javafx.scene.image.Image;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.hexgrid.HexGridIterator;

import java.net.URI;

public abstract class Card {
    private final String name;
    private final URI artUrl;
    private final TilePattern pattern;
    public Card(String name, URI artUrl, TilePattern pattern) {
        this.name = name;
        this.artUrl = artUrl;
        this.pattern = pattern;
    }

    abstract public boolean isCompleted();

    public boolean canPlace(HexCoord target, HexGrid<Space> board) {
        HexGridIterator<Space> iterator = board.iterator();

        while (iterator.hasNext()) {
            HexCoord coord = iterator.nextCoord();
            Space space = board.getCell(coord);
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public URI getArtUrl() {
        return artUrl;
    }

    public abstract Integer score(HexGrid<Space> board);
}

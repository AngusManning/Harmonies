package manning.angus.harmonies.gamelogic.card;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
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
        // Check if the coordinate is in the grid as otherwise checks will lead to errors
        if (!board.isInGrid(target)) {
            return false;
        }
        // We can place a cube if the pattern matches and if there is not already a cube on that space
        return pattern.matches(target, board) && !board.getCell(target).hasAnimal();
    }

    public void place(HexCoord target, HexGrid<Space> board) {
        if (canPlace(target,board)) {
            board.getCell(target).placeAnimal(name);
        } else {
            throw new RuntimeException("Tried to place an animal on invalid space at " + target);
        }
    }

    public String getName() {
        return name;
    }

    public URI getArtUrl() {
        return artUrl;
    }

    public TilePattern getPattern() {
        return pattern;
    }

    public abstract Integer score(HexGrid<Space> board);
}

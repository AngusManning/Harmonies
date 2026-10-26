package manning.angus.harmonies.gamelogic.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

import java.net.URI;

public abstract class Card {
    private final String name;
    private final URI artUrl;
    private final TilePattern pattern;
    protected final IntegerProperty remainingCubes;

    public Card(String name, URI artUrl, TilePattern pattern) {
        this.name = name;
        this.artUrl = artUrl;
        this.pattern = pattern;
        remainingCubes = new SimpleIntegerProperty();
    }

    public boolean isCompleted() {
        return remainingCubes.get() == 0;
    }

    public boolean canPlace(HexCoord target, HexGrid<Space> board) {
        // Check if the coordinate is in the grid as otherwise checks will lead to errors
        if (!board.isInGrid(target)) {
            return false;
        }
        // No cubes left to place
        if (remainingCubes.get() == 0) {
            return false;
        }
        // Cube already on space
        if (board.getCell(target).hasCube() ) {
            return false;
        }
        // We can place a cube if the pattern matches
        return pattern.matches(target, board);
    }

    public void place(HexCoord target, HexGrid<Space> board) {
        if (canPlace(target,board)) {
            board.getCell(target).placeCube(name);
            remainingCubes.set(remainingCubes.getValue() - 1);
        } else {
            throw new RuntimeException("Tried to place a cube on invalid space at " + target);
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

    public ReadOnlyIntegerProperty getRemainingCubesProperty() {
        return remainingCubes;
    }

    @JsonIgnore
    public int getRemainingCubes() {
        return remainingCubes.get();
    }
}

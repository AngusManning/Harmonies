package manning.angus.harmonies.gamelogic.card;

import javafx.scene.image.Image;
import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

public abstract class Card {
    private final String name;
    private final Image art;
    private final TilePattern pattern;

    public Card(String name, String artUrl, TilePattern pattern) {
        this.name = name;
        this.art = new Image(getClass().getResourceAsStream(artUrl));
        this.pattern = pattern;
    }

    abstract public boolean isCompleted();

    public boolean canPlace(HexCoord target, HexGrid<Space> board) {
        return false;
    }

    public String getName() {
        return name;
    }

    public Image getArt() {
        return art;
    }

    public abstract Integer score(HexGrid<Space> board);
}

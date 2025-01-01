package manning.angus.harmonies.gameLogic;

import javafx.scene.image.Image;

import java.util.stream.Stream;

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
}

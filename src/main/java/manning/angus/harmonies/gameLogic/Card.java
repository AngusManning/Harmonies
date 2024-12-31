package manning.angus.harmonies.gameLogic;

import javafx.scene.image.Image;
public abstract class Card {
    private final String name;
    private final Image art;
    private final TilePattern pattern;

    public Card(String name, String artUrl, TilePattern pattern) {
        this.name = name;
        this.art = new Image(artUrl);
        this.pattern = pattern;
    }
}

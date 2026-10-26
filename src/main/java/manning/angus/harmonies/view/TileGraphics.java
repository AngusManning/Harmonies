package manning.angus.harmonies.view;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.gamelogic.Tile;

import java.net.URI;

public class TileGraphics {
    public static Color getColor(Tile tile) {
        return switch (tile) {
            case WATER -> Color.DEEPSKYBLUE;
            case TRUNK -> Color.SADDLEBROWN;
            case LEAVES -> Color.FORESTGREEN;
            case FIELD -> Color.YELLOW;
            case MOUNTAIN -> Color.DARKGREY;
            case BUILDING -> Color.CRIMSON;
        };
    }

    public static Image getImage(Tile tile) {
        String path = switch (tile) {
            case WATER -> "Tiles/Water.png";
            case TRUNK -> "Tiles/Trunk.png";
            case LEAVES -> "Tiles/Leaves.png";
            case FIELD -> "Tiles/Field.png";
            case MOUNTAIN -> "Tiles/Mountain.png";
            case BUILDING -> "Tiles/Building.png";
        };
        return ResourceLoader.loadImage(URI.create(path));
    }
}

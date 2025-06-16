package manning.angus.harmonies.view;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import manning.angus.harmonies.HelloApplication;
import manning.angus.harmonies.gamelogic.Tile;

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
        String url = switch (tile) {
            case WATER -> "Images/Tiles/Water.png";
            case TRUNK -> "Images/Tiles/Trunk.png";
            case LEAVES -> "Images/Tiles/Leaves.png";
            case FIELD -> "Images/Tiles/Field.png";
            case MOUNTAIN -> "Images/Tiles/Mountain.png";
            case BUILDING -> "Images/Tiles/Building.png";
        };
        return new Image(HelloApplication.class.getResourceAsStream(url));
    }
}

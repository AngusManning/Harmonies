package manning.angus.harmonies.view;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import manning.angus.harmonies.gamelogic.Tile;

public class TilePaints {
    public static Paint getPaint(Tile tile) {
        return switch (tile) {
            case WATER -> Color.DEEPSKYBLUE;
            case TRUNK -> Color.SADDLEBROWN;
            case LEAVES -> Color.FORESTGREEN;
            case FIELD -> Color.YELLOW;
            case MOUNTAIN -> Color.DARKGREY;
            case BUILDING -> Color.CRIMSON;
        };
    }
}

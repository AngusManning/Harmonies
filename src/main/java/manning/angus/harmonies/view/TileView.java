package manning.angus.harmonies.view;

import javafx.application.Platform;
import javafx.beans.NamedArg;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import manning.angus.harmonies.gamelogic.Tile;

public class TileView extends Canvas {
    private Tile tile;
    private int size;
    private boolean selected;
    public TileView(@NamedArg("tile") Tile tile, @NamedArg("size") int size) {
        super(size, size);
        this.tile = tile;
        this.size = size;
        redraw();
        System.out.println(getWidth() + ":" + getHeight());
    }

    public void redraw() {
        Platform.runLater(() -> {
            GraphicsContext gc = getGraphicsContext2D();
            gc.clearRect(0, 0, size, size);
            gc.setFill(TilePaints.getPaint(tile));
            gc.fillOval(0, 0, size, size);

            if (selected) {
                gc.setStroke(Color.BLUE);
                gc.setLineWidth((double) size / 10);
                gc.strokeOval(0, 0, size, size);
            }
        });
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        redraw();
    }
}

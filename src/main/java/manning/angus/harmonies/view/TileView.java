package manning.angus.harmonies.view;

import javafx.application.Platform;
import javafx.beans.NamedArg;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import manning.angus.harmonies.gamelogic.Tile;

import java.util.List;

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

            if (selected) {
                gc.setFill(new RadialGradient(0, 0, size * 0.5, size * 0.5, size * 0.5, false, CycleMethod.NO_CYCLE, List.of(new Stop(0.9, TileGraphics.getColor(tile)), new Stop(1, Color.TRANSPARENT))));
                gc.fillOval(0, 0, size, size);
            }

//            gc.drawImage(TileGraphics.getImage(tile), size * 0.05, size * 0.05, size * 0.9, size * 0.9);
            gc.setFill(TileGraphics.getColor(tile));
            gc.fillOval(size * 0.05, size * 0.05, size * 0.9, size * 0.9);
        });
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        redraw();
    }
}

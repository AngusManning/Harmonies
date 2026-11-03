package manning.angus.harmonies.view;

import javafx.application.Platform;
import javafx.beans.NamedArg;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import manning.angus.harmonies.gamelogic.Tile;

import java.util.List;

public class TileView extends Canvas implements Toggle {
    private Tile tile;
    private int size;
    private BooleanProperty selectedProperty;
    private ObjectProperty<ToggleGroup> toggleGroupProperty;
    public TileView(@NamedArg("tile") Tile tile, @NamedArg("size") int size) {
        super(size, size);
        this.tile = tile;
        this.size = size;
        this.selectedProperty = new SimpleBooleanProperty(false);
        selectedProperty.addListener((observable, oldVal, newVal) -> redraw());
        redraw();
        this.toggleGroupProperty = new SimpleObjectProperty<>();
        this.setOnMouseClicked((e) -> {
            setSelected(!selectedProperty.get());
        });
        System.out.println(getWidth() + ":" + getHeight());
    }

    public void redraw() {
        Platform.runLater(() -> {
            GraphicsContext gc = getGraphicsContext2D();
            gc.clearRect(0, 0, size, size);

            if (selectedProperty.get()) {
                gc.setFill(new RadialGradient(0, 0, size * 0.5, size * 0.5, size * 0.5, false, CycleMethod.NO_CYCLE, List.of(new Stop(0.9, TileGraphics.getColor(tile)), new Stop(1, Color.TRANSPARENT))));
                gc.fillOval(0, 0, size, size);
            }

//            gc.drawImage(TileGraphics.getImage(tile), size * 0.05, size * 0.05, size * 0.9, size * 0.9);
            gc.setFill(TileGraphics.getColor(tile));
            gc.fillOval(size * 0.05, size * 0.05, size * 0.9, size * 0.9);
        });
    }

    @Override
    public ToggleGroup getToggleGroup() {
        return toggleGroupProperty.get();
    }

    @Override
    public void setToggleGroup(ToggleGroup toggleGroup) {
        selectedProperty.bind(toggleGroup.selectedToggleProperty().isEqualTo(this));
        toggleGroupProperty.set(toggleGroup);
    }

    @Override
    public ObjectProperty<ToggleGroup> toggleGroupProperty() {
        return toggleGroupProperty;
    }

    @Override
    public boolean isSelected() {
        return selectedProperty.get();
    }

    @Override
    public void setSelected(boolean selected) {
        if (toggleGroupProperty.get() != null) {
            if (selected) {
                toggleGroupProperty.get().selectToggle(this);
            } else if (isSelected()) {
                toggleGroupProperty.get().selectToggle(null);
            }
        } else {
            selectedProperty.set(selected);
        }
    }

    public void deselect() {
        if (selectedProperty.get()) {
            if (toggleGroupProperty.get() != null) {
                toggleGroupProperty.get().selectToggle(null);
            } else {
                selectedProperty.set(false);
            }
        }
    }

    @Override
    public BooleanProperty selectedProperty() {
        return selectedProperty;
    }

    public Tile getTile() {
        return tile;
    }


}

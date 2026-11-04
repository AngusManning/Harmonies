package manning.angus.harmonies.view;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.gamelogic.card.Card;

public class CardView extends Canvas implements Toggle {
    private final Image art;
    private final Card card;
    private BooleanProperty selectedProperty;
    private ObjectProperty<ToggleGroup> toggleGroupProperty;
    public CardView(Card card, double width, double height) {
        super(width, height);
        this.card = card;
        art = ResourceLoader.loadImage(card.getArtUrl());
        card.getRemainingCubesProperty().addListener((x, y, z) -> {redraw();});
        selectedProperty = new SimpleBooleanProperty(false);
        selectedProperty.addListener((observable, oldVal, newVal) -> redraw());
        setOnMouseClicked((e) -> setSelected(!selectedProperty.get()));
        toggleGroupProperty = new SimpleObjectProperty<>();
        redraw();
    }

    private void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        if (art != null) {
            gc.drawImage(art, 0, 0, getWidth(), getHeight());
        } else {
            gc.setFill(Color.BEIGE);
            gc.fillRect(0,0, getWidth(), getHeight());
            gc.setFont(new Font(50));
            gc.setFill(Color.BLACK);
            gc.fillText(card.getName(), 0, getHeight(), getWidth());
        }
        gc.setFill(Color.RED);
        if (isSelected()) {
            gc.setLineWidth(getWidth() * 0.1);
            gc.setStroke(Color.RED);
            gc.strokeRect(0,0, getWidth(), getHeight());
        }
//        gc.setFont(new Font(100));
//        gc.fillText(Integer.toString(card.getRemainingCubes()), 0, 100);

        gc.setFill(Color.BROWN);
        double square_size = getWidth() * 0.1;
        double square_x = getWidth() * 0.85;
        double square_y = getHeight() * 0.03;
        double square_gap = getHeight() * 0.10;
        for (int i = 0; i < card.getRemainingCubes(); i++) {
            gc.fillRect(square_x, square_y + (i * (square_size + square_gap)), square_size, square_size);
        }
    }

    public Card getCard() {
        return card;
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

    @Override
    public BooleanProperty selectedProperty() {
        return selectedProperty;
    }
}

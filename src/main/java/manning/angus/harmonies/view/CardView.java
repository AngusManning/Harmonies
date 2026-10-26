package manning.angus.harmonies.view;

import javafx.beans.Observable;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.css.Size;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.gamelogic.card.Card;

public class CardView extends Canvas {
    private final Image art;
    private final Card card;
    private BooleanProperty isSelected;
    public CardView(Card card, double width, double height) {
        super(width, height);
        this.card = card;
        art = ResourceLoader.loadImage(card.getArtUrl());
        card.getRemainingCubesProperty().addListener((x, y, z) -> {redraw();});
        redraw();
        isSelected = new SimpleBooleanProperty(false);
        setOnMouseClicked((e) -> isSelected.set(!isSelected.get()));
    }

    private void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.drawImage(art,0,0, getWidth(), getHeight());
        gc.setFill(Color.RED);
        gc.setFont(new Font(100));
        gc.fillText(Integer.toString(card.getRemainingCubes()), 0, 100);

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

    public boolean isSelected() {
        return isSelected.get();
    }
}

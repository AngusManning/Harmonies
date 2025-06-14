package manning.angus.harmonies.view;

import javafx.application.Platform;
import javafx.beans.NamedArg;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import manning.angus.harmonies.gamelogic.Tile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class HandView extends HBox {
    private List<Tile> hand;
    private List<TileView> handView;
    private boolean hasSelectedIndex;
    private int selectedIndex;
    private int tileSize;

    public HandView(@NamedArg("tileSize") int tileSize) {
        hasSelectedIndex = false;

        hand = new ArrayList<>();
        handView = new ArrayList<>();

        addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println(e.getTarget());
            int index = handView.indexOf(e.getTarget());
            if (hasSelectedIndex) {
                if (index == selectedIndex) {
                    hasSelectedIndex = false;
                    handView.get(index).setSelected(false);
                } else {
                    handView.get(selectedIndex).setSelected(false);
                    selectedIndex = index;
                    handView.get(index).setSelected(true);
                }
            } else {
                hasSelectedIndex = true;
                selectedIndex = index;
                handView.get(index).setSelected(true);
            }
        });
    }

    public void setHand(List<Tile> hand) {
        hasSelectedIndex = false;

        this.hand.clear();
        this.hand.addAll(hand);

        this.handView.clear();
        for (int i = 0; i < hand.size(); i++) {
            TileView tileView = new TileView(hand.get(i), tileSize);
            getChildren().add(tileView);
            Platform.runLater(tileView::redraw);
        }
    }

    public Tile getSelectedTile() {
        if (hasSelectedIndex) {
            return hand.get(selectedIndex);
        } else {
            return null;
        }
    }

    public Tile removeSelectedTile() {
        if (hasSelectedIndex) {
            handView.remove(selectedIndex);
            getChildren().remove(selectedIndex);
            hasSelectedIndex = false;
            return hand.remove(selectedIndex);
        } else {
            return null;
        }
    }
}

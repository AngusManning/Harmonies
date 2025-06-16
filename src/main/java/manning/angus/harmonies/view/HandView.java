package manning.angus.harmonies.view;

import javafx.application.Platform;
import javafx.beans.NamedArg;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import manning.angus.harmonies.gamelogic.Tile;

import java.util.*;

public class HandView extends HBox {
    private ListProperty<Tile> hand;
    private List<TileView> handView;
    private boolean hasSelectedIndex;
    private int selectedIndex;
    private int tileSize;

    public HandView(@NamedArg("tileSize") int tileSize) {
        this.tileSize = tileSize;
        hasSelectedIndex = false;

        hand = new SimpleListProperty<>(FXCollections.observableArrayList());
        hand.addListener((ListChangeListener.Change<? extends Tile> change) -> {
            System.out.println("something happened");
            while (change.next()) {
                if (change.wasAdded()) {
                    change.getAddedSubList().forEach(this::addTileView);
                } else if (change.wasRemoved()) {
                    for (int i = 0; i < change.getRemovedSize(); i++) {
                        removeTileView(change.getFrom());
                    }
                }
            }
        }
        );
        handView = new ArrayList<>();

        addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println(e.getTarget());
            System.out.println(Arrays.toString(handView.toArray()));
            int index = handView.indexOf(e.getTarget());
            if (index == -1) {
                System.out.println("Target not in children");
                return;
            }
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
    }

    public void addTileView(Tile tile) {
        TileView tileView = new TileView(tile, tileSize);
        handView.add(tileView);
        getChildren().add(tileView);
    }

    public void removeTileView(int index) {
        handView.remove(selectedIndex);
        getChildren().remove(selectedIndex);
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
            hasSelectedIndex = false;
            return hand.remove(selectedIndex);
        } else {
            return null;
        }
    }

    public boolean hasTileSelected() {
        return hasSelectedIndex;
    }

    public int getNumRemainingTiles() {
        return hand.size();
    }

    public void setBoundHand(ListProperty<Tile> handToBind) {
        handToBind.bindBidirectional(hand);
    }

    public List<Tile> getHand() {
        return hand;
    }
}

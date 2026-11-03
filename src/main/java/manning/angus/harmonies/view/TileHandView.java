package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import manning.angus.harmonies.gamelogic.Tile;

public class TileHandView extends CollectionView<Tile, TileView> {
    private ToggleGroup toggleGroup;
    private final int tileSize;
    public TileHandView(@NamedArg("tileSize") int tileSize) {
        toggleGroup = new ToggleGroup();
        this.tileSize = tileSize;
    }

    @Override
    protected TileView newView(Tile tile) {
        TileView tileView = new TileView(tile, tileSize);
        if (toggleGroup != null) {
            tileView.setToggleGroup(toggleGroup);
        }
        return tileView;
    }

    public void setToggleGroup(ToggleGroup toggleGroup) {
        this.toggleGroup = toggleGroup;
        for (Node child : getChildren()) {
            ((Toggle) child).setToggleGroup(toggleGroup);
        }
    }

    public boolean hasTileSelected() {
        for (Node child : getChildren()) {
            TileView tileView = (TileView) child;
            if (tileView.isSelected()) {
                return true;
            }
        }
        return false;
    }


    public Tile getSelectedTile() {
        for (Node child : getChildren()) {
            TileView tileView = (TileView) child;
            if (tileView.isSelected()) {
                return tileView.getTile();
            }
        }
        return null;
    }

    public Tile removeSelectedTile() {
        int selectedIndex = -1;
        for (int i = 0; i < getChildren().size(); i++) {
            TileView tileView = (TileView) getChildren().get(i);
            if (tileView.isSelected()) {
                selectedIndex = i;
                tileView.getToggleGroup().selectToggle(null);
            }
        }
        return collection.remove(selectedIndex);
    }
}

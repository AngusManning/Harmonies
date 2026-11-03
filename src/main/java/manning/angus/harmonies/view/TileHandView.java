package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import manning.angus.harmonies.gamelogic.Tile;

public class TileHandView extends CollectionView<Tile, TileView> {
    private ToggleGroup toggleGroup;
    private final int size;
    public TileHandView(@NamedArg("size") int size) {
        this.size = size;
    }

    @Override
    protected TileView newView(Tile tile) {
        TileView tileView = new TileView(tile, size);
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
}

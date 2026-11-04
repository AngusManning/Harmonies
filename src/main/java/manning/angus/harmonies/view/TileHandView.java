package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import manning.angus.harmonies.gamelogic.Tile;

public class TileHandView extends SelectableCollectionView<Tile, TileView> {
    private final int tileSize;

    public TileHandView(@NamedArg("tileSize") int tileSize, @NamedArg("toggleGroup") ToggleGroup toggleGroup) {
        super(toggleGroup);
        this.tileSize = tileSize;
    }
    public TileHandView(@NamedArg("tileSize") int tileSize) {
        this(tileSize, new ToggleGroup());
    }

    @Override
    protected TileView newView(Tile tile) {
        TileView tileView = new TileView(tile, tileSize);
        if (toggleGroup != null) {
            tileView.setToggleGroup(toggleGroup);
        }
        return tileView;
    }
}

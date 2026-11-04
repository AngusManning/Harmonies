package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import manning.angus.harmonies.gamelogic.Tile;

public abstract class SelectableCollectionView<T, V extends Node & Toggle> extends CollectionView<T, V> {
    protected ToggleGroup toggleGroup;
    public SelectableCollectionView() {
        this(new ToggleGroup());
    }
    
    public SelectableCollectionView(ToggleGroup toggleGroup) {
        this.toggleGroup = toggleGroup;
    }


    public void setToggleGroup(ToggleGroup toggleGroup) {
        this.toggleGroup = toggleGroup;
        for (Node child : getChildren()) {
            ((Toggle) child).setToggleGroup(toggleGroup);
        }
    }

    public boolean hasSelectedElement() {
        for (Node child : getChildren()) {
            V elementView = (V) child;
            if (elementView.isSelected()) {
                return true;
            }
        }
        return false;
    }


    public T getSelectedElement() {
        int selectedIndex = -1;
        for (int i = 0; i < getChildren().size(); i++) {
            V elemntView = (V) getChildren().get(i);
            if (elemntView.isSelected()) {
                return collection.get(i);
            }
        }
        return null;
    }

    public T removeSelectedElement() {
        for (int i = 0; i < getChildren().size(); i++) {
            V elemntView = (V) getChildren().get(i);
            if (elemntView.isSelected()) {
                elemntView.getToggleGroup().selectToggle(null);
                return collection.remove(i);
            }
        }
        return null;
    }
}

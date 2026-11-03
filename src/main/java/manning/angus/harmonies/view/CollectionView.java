package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.function.Function;

public abstract class CollectionView<T, V extends Node> extends VBox {

    private ObservableList<T> collection;

    public CollectionView() {
    }

    public CollectionView(ObservableList<T> collection, Function<T, V> viewCreator) {
        setCollection(collection);
    }

    public void setCollection(ObservableList<T> collection) {
        if (this.collection != null) {
            this.collection.removeListener(this::onChanged);
            getChildren().clear();
        }

        this.collection = collection;
        for (T element : collection) {
            getChildren().add(newView(element));
        }
        this.collection.addListener(this::onChanged);
    }

    private void onChanged(ListChangeListener.Change<? extends T> change) {
        ObservableList<? extends T> list = change.getList();
        while (change.next()) {
            if (change.wasPermutated()) {
                // Construct a list of the new order of the affected viewsr
                Node[] newOrder = new Node[change.getTo() - change.getFrom()];
                for (int i = change.getFrom(); i < change.getTo(); i++) {
                    int newIndex = change.getPermutation(i);
                    newOrder[newIndex - change.getFrom()] = getChildren().get(i);
                }
                // Permute the views by removing all affected, then adding them back in in the new order
                getChildren().remove(change.getFrom(), change.getTo());
                getChildren().addAll(change.getFrom(), List.of(newOrder));
            } else if (change.wasUpdated()) {
                // Update them I guess?
            } else {

            }
        }
    }

    protected abstract V newView(T element);
}

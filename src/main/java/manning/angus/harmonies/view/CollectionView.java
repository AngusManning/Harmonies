package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.function.Function;

public abstract class CollectionView<T, V extends Node> extends HBox {

    protected ObservableList<T> collection;

    public CollectionView() {
    }

    public CollectionView(ObservableList<T> collection) {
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
                // Construct a list of the new order of the affected views
                Node[] newOrder = new Node[change.getTo() - change.getFrom()];
                for (int i = change.getFrom(); i < change.getTo(); i++) {
                    int newIndex = change.getPermutation(i);
                    newOrder[newIndex - change.getFrom()] = getChildren().get(i);
                }
                // Permute the views by removing all affected, then adding them back in in the new order
                getChildren().remove(change.getFrom(), change.getTo());
                getChildren().addAll(change.getFrom(), List.of(newOrder));
            } else if (change.wasUpdated()) {
                // Update view I guess? - I don't think this is necessary
            } else {
                // Else we have a replacement/addition/removal
                // First remove the removed elements (if any)
                if (change.wasRemoved()) {
                    getChildren().remove(change.getFrom(), change.getFrom() + change.getRemovedSize());
                }
                // Then add the added elements (if any)
                if (change.wasAdded()) {
                    for (int i = change.getFrom(); i < change.getTo(); i ++) {
                        getChildren().add(newView(list.get(i)));
                    }
                }
            }
        }
    }

    protected abstract V newView(T element);
}

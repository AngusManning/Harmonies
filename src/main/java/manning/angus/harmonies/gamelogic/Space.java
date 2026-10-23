package manning.angus.harmonies.gamelogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class Space {
    private final List<Tile> contents;
    private Optional<String> animal;

    public Space() {
        contents = new ArrayList<>();
        animal = Optional.empty();
    }

    public void placeTile(Tile tile) {
        if (canPlaceTile(tile)) {
            contents.add(tile);
        } else {
            throw new RuntimeException("Tried to place " + tile + " on " + contents);
        }
    }

    public boolean canPlaceTile(Tile tile) {
        return switch (tile) {
            case TRUNK -> (isEmpty() || (getHeight() == 1 && getTop() == Tile.TRUNK));
            case LEAVES -> (isEmpty() || (getHeight() < 3 && getTop() == Tile.TRUNK));
            case MOUNTAIN -> (isEmpty() || (getHeight() < 3 && getTop() == Tile.MOUNTAIN));
            case FIELD -> isEmpty();
            case BUILDING ->
                    (isEmpty() || (getHeight() == 1 && (getTop() == Tile.MOUNTAIN || getTop() == Tile.TRUNK || getTop() == Tile.BUILDING)));
            case WATER -> isEmpty();
        };
    }

    public void placeAnimal(String animal) {
        if (hasAnimal()) {
            throw new RuntimeException("Tried to place a " + animal + " on a tile with a " + this.animal);
        } else {
            this.animal = Optional.of(animal);
        }
    }

    public int getHeight() {
        return contents.size();
    }

    public SpaceContents getContents() {
        if (isEmpty()) {
            return new SpaceContents();
        } else {
            return new SpaceContents(getHeight(), getTop());
        }
    }

    public Optional<String> getAnimal() {
        return animal;
    }

    public Tile getTop() {
        if (contents.isEmpty()) {
            return null;
        } else {
            return contents.get(contents.size() - 1);
        }
    }

    public boolean isEmpty() {
        return contents.isEmpty();
    }

    public boolean hasAnimal() {
        return animal.isPresent();
    }

    public void clear() {
        this.contents.clear();
        this.animal = Optional.empty();
    }
}

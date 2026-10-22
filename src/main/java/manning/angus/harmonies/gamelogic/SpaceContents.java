package manning.angus.harmonies.gamelogic;

import java.util.Objects;

public class SpaceContents {
    private int height;
    private Tile type;

    public SpaceContents() {
        height = 0;
        type = null;
    }

    public SpaceContents(int height, Tile type) {
        this.height = height;
        this.type = type;
    }

    public int getHeight() {
        return height;
    }

    public Tile getType() {
        return type;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setType(Tile type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (! (o instanceof SpaceContents)) {
            return false;
        }
        SpaceContents other = (SpaceContents) o;
        return (type == other.getType() && height == other.getHeight());
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, type);
    }
}

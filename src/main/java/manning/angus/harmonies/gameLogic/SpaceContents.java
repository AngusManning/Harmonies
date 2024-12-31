package manning.angus.harmonies.gameLogic;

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
}

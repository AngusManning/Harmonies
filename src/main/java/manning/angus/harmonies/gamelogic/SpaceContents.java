package manning.angus.harmonies.gamelogic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonAppend;

import java.util.Objects;

public class SpaceContents {
    private int height;
    private Tile type;

    public SpaceContents() {
        height = 0;
        type = null;
    }

    public SpaceContents(@JsonProperty("height") int height, @JsonProperty("type") Tile type) {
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

    @Override
    public String toString() {
        return type.toString() + " - " + height;
    }

    public static void main(String[] args) {
        SpaceContents test = new SpaceContents(2, Tile.BUILDING);

        ObjectMapper mapper = new ObjectMapper();

        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
            System.out.println(json);
            SpaceContents readTest = mapper.readerFor(SpaceContents.class).readValue(json);
            System.out.println(readTest);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

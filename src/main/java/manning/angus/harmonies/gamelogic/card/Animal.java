package manning.angus.harmonies.gamelogic.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

import java.net.URI;
import java.util.Arrays;
import java.util.Map;

public class Animal extends Card {
    private final int total;
    private int played;
    private final int[] scores;

    public Animal(@JsonProperty("name") String name, @JsonProperty("artUrl") URI artUrl, @JsonProperty("scores") int[] scores, @JsonProperty("pattern") TilePattern pattern) {
        super(name, artUrl, pattern);
        total = scores.length;
        played = 0;
        this.scores = scores;
    }

    public Animal(String name, int[] scores, TilePattern pattern) {
        super(name, URI.create("resources/manning/angus/harmonies/Images/Cards/" + name + ".png"), pattern);
        total = scores.length;
        played = 0;
        this.scores = scores;
    }

    @Override
    @JsonIgnore
    public boolean isCompleted() {
        return total == played;
    }

    @Override
    public Integer score(HexGrid<Space> board) {
        if (played == 0) {
            return 0;
        }
        return scores[played - 1];
    }

    @Override
    public boolean canPlace(HexCoord target, HexGrid<Space> board) {
        return super.canPlace(target, board) && (played < total);
    }

    @Override
    public void place(HexCoord target, HexGrid<Space> board) {
        super.place(target, board);
        played += 1;
    }

    public int[] getScores() {
        return scores;
    }

    // Test main method
    public static void main(String[] args) {
        Animal animal = new Animal("Bateleur", new int[] {5, 11}, new TilePattern(
                new SpaceContents(3, Tile.MOUNTAIN),
                Map.of(new HexCoord(1,0), new SpaceContents(1, Tile.FIELD))
        ));

        ObjectMapper mapper = new ObjectMapper();
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(animal);
            System.out.println(json);
            Animal testRead = mapper.readerFor(Animal.class).readValue(json);
            System.out.println("Name: " + testRead.getName());
            System.out.println("Pattern:\n\tCentre: " + testRead.getPattern().getCentre() + "\n\tOther spaces: " + testRead.getPattern().getOtherSpaces());
            System.out.println("Art URL: " + testRead.getArtUrl());
            System.out.println("Scores: " + Arrays.toString(testRead.getScores()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

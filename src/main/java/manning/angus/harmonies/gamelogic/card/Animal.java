package manning.angus.harmonies.gamelogic.card;

import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

import java.net.URI;

public class Animal extends Card {
    private final int total;
    private int played;
    private final int[] scores;

    public Animal(String name, int count, int[] scores, TilePattern pattern) {
        super(name, URI.create("resources/manning/angus/harmonies/Images/Cards" + name + ".png"), pattern);
        total = count;
        played = 0;
        this.scores = scores;
    }

    @Override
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
}

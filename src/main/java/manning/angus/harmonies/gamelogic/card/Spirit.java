package manning.angus.harmonies.gamelogic.card;

import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.scoring.ScoringRule;

import java.net.URI;

public class Spirit extends Card {
    private boolean played;
    private final ScoringRule scoringRule;

    public Spirit(String name, ScoringRule scoringRule, TilePattern pattern) {
        super(name, URI.create("resources/manning/angus/harmonies/Images/Cards" + name + ".png"), pattern);
        this.scoringRule = scoringRule;
        played = false;
    }

    @Override
    public boolean isCompleted() {
        return played;
    }

    @Override
    public Integer score(HexGrid<Space> board) {
        return scoringRule.score(board);
    }
}

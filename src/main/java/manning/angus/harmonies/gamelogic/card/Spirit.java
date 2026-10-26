package manning.angus.harmonies.gamelogic.card;

import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.scoring.ScoringRule;

import java.net.URI;

public class Spirit extends Card {
    private final ScoringRule scoringRule;

    public Spirit(String name, ScoringRule scoringRule, TilePattern pattern) {
        super(name, URI.create("Cards" + name + ".png"), pattern);
        this.scoringRule = scoringRule;
        remainingCubes.set(1);
    }

    @Override
    public Integer score(HexGrid<Space> board) {
        if (isCompleted()) {
            return scoringRule.score(board);
        } else {
            return 0;
        }
    }
}

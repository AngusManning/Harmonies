package manning.angus.harmonies.gamelogic.scoring;

import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.hexgrid.*;

import java.util.Map;
import java.util.function.BiPredicate;

public class TileScoringRule extends ScoringRule {
    private final BiPredicate<HexCoord, HexGrid<Space>> scorePredicate;
    private final Map<SpaceContents, Integer> scorePerSpace;

    public TileScoringRule(BiPredicate<HexCoord, HexGrid<Space>> scorePredicate, Map<SpaceContents, Integer> scorePerSpace) {
        this.scorePredicate = scorePredicate;
        this.scorePerSpace = scorePerSpace;
    }

    @Override
    public int score(HexGrid<Space> board) {
        int totalScore = 0;
        HexGridIterator<Space> iterator = board.iterator();
        while (iterator.hasNext()) {
            Pair<HexCoord, Space> pair = iterator.nextKV();
            HexCoord coord = pair.getKey();
            SpaceContents space = pair.getValue().getContents();

            if (scorePerSpace.containsKey(space) && scorePredicate.test(coord, board)) {
                totalScore += scorePerSpace.get(space);
            }
        }
        return totalScore;
    }
}

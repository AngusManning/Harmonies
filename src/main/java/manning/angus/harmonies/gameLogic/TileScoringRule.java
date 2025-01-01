package manning.angus.harmonies.gameLogic;

import javafx.util.Pair;

import java.util.Map;
import java.util.function.BiPredicate;

public class TileScoringRule extends ScoringRule {
    private final BiPredicate<HexCoord, RectHexGrid<Space>> scorePredicate;
    private final Map<SpaceContents, Integer> scorePerSpace;

    public TileScoringRule(BiPredicate<HexCoord, RectHexGrid<Space>> scorePredicate, Map<SpaceContents, Integer> scorePerSpace) {
        this.scorePredicate = scorePredicate;
        this.scorePerSpace = scorePerSpace;
    }

    @Override
    public int score(RectHexGrid<Space> board) {
        int totalScore = 0;
        RectHexGridIterator<Space> iterator = board.iterator();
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

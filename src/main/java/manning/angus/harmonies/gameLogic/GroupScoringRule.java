package manning.angus.harmonies.gameLogic;

import javafx.util.Pair;

import java.util.*;
import java.util.function.BiPredicate;

public class GroupScoringRule extends ScoringRule {
    private final Map<Integer, Integer> scorePerGroup;
    private final Set<SpaceContents> scoringTiles;

    public GroupScoringRule(Map<Integer, Integer> scorePerGroup, Set<SpaceContents> scoringTiles) {
        this.scorePerGroup = scorePerGroup;
        this.scoringTiles = scoringTiles;
    }

    @Override
    public int score(RectHexGrid<Space> board) {
        int totalScore = 0;
        RectHexGrid<Boolean> scored = new RectHexGrid<>(board.getWidth(), board.getHeight(), board.isInternal());
        RectHexGridIterator<Space> iterator = board.iterator();
        while (iterator.hasNext()) {
            Pair<HexCoord, Space> pair = iterator.nextKV();
            HexCoord coord = pair.getKey();
            SpaceContents space = pair.getValue().getContents();

            if (!scored.getCell(coord) && scoringTiles.contains(space)) {
                totalScore += scoreGroup(coord, board, scored);
            }
        }
        return totalScore;
    }

    private int scoreGroup(HexCoord coord, RectHexGrid<Space> board, RectHexGrid<Boolean> scored) {
        Queue<HexCoord> toVisit = new LinkedList<>();
        Set<HexCoord> seen = new TreeSet<>();
        toVisit.add(coord);
        toVisit.add(coord);

        while (!toVisit.isEmpty()) {
            HexCoord current = toVisit.remove();
            scored.setCell(true, current);
            for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
                Space neighbour = board.getCell(neighbourCoord);
                if (scoringTiles.contains(neighbour.getContents()) && !seen.contains(current)) {
                    toVisit.add(neighbourCoord);
                    seen.add(neighbourCoord);
                }
            }
        }

        return getScoreForSize(seen.size());
    }

    private int getScoreForSize(int size) {
        int score = 0;
        for (int threshold : scorePerGroup.keySet()) {
            if (size > threshold) {
                score = scorePerGroup.get(size);
            }
        }
        return score;
    }
}

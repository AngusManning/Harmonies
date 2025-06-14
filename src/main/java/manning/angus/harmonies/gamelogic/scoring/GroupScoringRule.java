package manning.angus.harmonies.gamelogic.scoring;

import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.hexgrid.*;

import java.util.*;

public class GroupScoringRule extends ScoringRule {
    private final Map<Integer, Integer> scorePerGroup;
    private final Set<SpaceContents> scoringTiles;

    public GroupScoringRule(Map<Integer, Integer> scorePerGroup, Set<SpaceContents> scoringTiles) {
        this.scorePerGroup = scorePerGroup;
        this.scoringTiles = scoringTiles;
    }

    @Override
    public int score(HexGrid<Space> board) {
        int totalScore = 0;
        HexGridIterator<Space> iterator = board.iterator();
        Set<HexCoord> scored = new HashSet<>();
        while (iterator.hasNext()) {
            Pair<HexCoord, Space> pair = iterator.nextKV();
            HexCoord coord = pair.getKey();
            SpaceContents space = pair.getValue().getContents();

            if (!scored.contains(coord) && scoringTiles.contains(space)) {
                totalScore += scoreGroup(coord, board, scored);
            }
        }
        return totalScore;
    }

    private int scoreGroup(HexCoord coord, HexGrid<Space> board, Set<HexCoord> scored) {
        Queue<HexCoord> toVisit = new LinkedList<>();
        Set<HexCoord> seen = new TreeSet<>();
        toVisit.add(coord);
        seen.add(coord);

        while (!toVisit.isEmpty()) {
            HexCoord current = toVisit.remove();
            scored.add(current);
            for (HexCoord neighbourCoord : board.getNeighbours(current)) {
                Space neighbour = board.getCell(neighbourCoord);
                if (scoringTiles.contains(neighbour.getContents()) && !seen.contains(neighbourCoord)) {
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
            if (size >= threshold) {
                score = scorePerGroup.get(threshold);
            }
        }
        return score;
    }
}

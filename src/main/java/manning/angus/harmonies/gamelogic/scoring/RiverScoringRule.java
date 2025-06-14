package manning.angus.harmonies.gamelogic.scoring;

import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.hexgrid.HexGridIterator;

import java.util.*;

public class RiverScoringRule extends ScoringRule {
    private List<Integer> thresholds = List.of(2,3,6);
    private List<Integer> scorePerTilePerThreshold = List.of(2,3,4);
    @Override
    public int score(HexGrid<Space> board) {
        int longestRiver = 0;
        HexGridIterator<Space> iterator = board.iterator();
        while (iterator.hasNext()) {
            Pair<HexCoord, Space> space = iterator.nextKV();
            longestRiver = Math.max(longestRiver, findRiverLength(board, space.getKey()));
        }
        return getScoreFromLength(longestRiver);
    }

    private int findRiverLength(HexGrid<Space> board, HexCoord source) {
        int length = 0;
        Queue<HexCoord> toVisit = new LinkedList<>();
        toVisit.add(source);
        Queue<Integer> distances = new LinkedList<>();
        distances.add(1);
        Set<HexCoord> seen = new HashSet<>();
        seen.add(source);

        while (!toVisit.isEmpty()) {
            HexCoord visiting = toVisit.remove();
            if (board.getCell(visiting).getTop() == Tile.WATER) {
                length = distances.remove();
                System.out.println("At " + visiting + " at length " + length);
                for (HexCoord neighbour : board.getNeighbours(visiting)) {
                    if (!seen.contains(neighbour)) {
                        seen.add(neighbour);
                        toVisit.add(neighbour);
                        distances.add(length + 1);
                    }
                }
            } else {
                distances.remove();
            }
        }

        return length;
    }

    private int getScoreFromLength(int length) {
        int score = 0;
        int currentThresholdNo = 0;
        int currentScorePerTile = 0;
        for (int i = 1; i <= length; i++) {
            if (currentThresholdNo < thresholds.size()) {
                if (thresholds.get(currentThresholdNo) <= i) {
                    currentScorePerTile = scorePerTilePerThreshold.get(currentThresholdNo);
                    currentThresholdNo++;
                }
            }
            score += currentScorePerTile;
        }
        return score;
    }
}

package manning.angus.harmonies.gameLogic;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;

public class DefautScoringRules {
    private static final BiPredicate<HexCoord, RectHexGrid<Space>> NONE = (a,b) -> true;
    public static final ScoringRule TREE = new TileScoringRule(NONE, Map.of(
            new SpaceContents(1, Tile.LEAVES), 1,
            new SpaceContents(2, Tile.LEAVES), 3,
            new SpaceContents(3, Tile.LEAVES), 7
    ));

    public static final ScoringRule FIELD = new GroupScoringRule(Map.of(2,2), Set.of(new SpaceContents(1, Tile.FIELD)));

    public static final ScoringRule MOUNTAIN = new TileScoringRule((coord, board) -> {
        for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
            Space neighbour = board.getCell(neighbourCoord);
            if (neighbour.getTop() == Tile.MOUNTAIN) {
                return true;
            }
        }
        return false;
    }, Map.of(
            new SpaceContents(1, Tile.MOUNTAIN), 1,
            new SpaceContents(2, Tile.MOUNTAIN), 3,
            new SpaceContents(3, Tile.MOUNTAIN), 7
    ));

    public static final ScoringRule BUILDING = new TileScoringRule((coord, board) -> {
        Set<Tile> adjacentTypes = new HashSet<>();
        for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
            adjacentTypes.add(board.getCell(neighbourCoord).getTop());
        }
        return adjacentTypes.size() >= 3;
    }, Map.of(new SpaceContents(2, Tile.BUILDING), 5));
}

package manning.angus.harmonies.gameLogic;

import javafx.util.Pair;

import java.util.*;

public class Board {
    private final int width;
    private final int height;
    private final RectHexGrid<Space> board;
    private final Set<ScoringRule> scoringRules;

    public Board (int width, int height, boolean isInternal, ScoringRule waterScoring) {
        this.width = width;
        this.height = height;
        board = new RectHexGrid<Space>(width, height, isInternal);
        scoringRules = Set.of(DefautScoringRules.TREE, DefautScoringRules.FIELD, DefautScoringRules.MOUNTAIN, DefautScoringRules.BUILDING, waterScoring);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int score() {
        int score = 0;
        for (ScoringRule rule : scoringRules) {
            score += rule.score(board);
        }
        return score;
    }

    private int scoreBuilding(Space space, HexCoord coord) {
        if (space.getHeight() != 2) {
            return 0;
        }

        Set<Tile> adjacentTypes = new TreeSet<>();
        for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
            Space neighbour = board.getCell(neighbourCoord);
            if (!neighbour.isEmpty()) {
                adjacentTypes.add(neighbour.getTop());
            }
        }

        return adjacentTypes.size() >= 3 ? 5 : 0;
    }



    public void playTile(Tile tile, HexCoord position) {
        Space target = board.getCell(position);
        target.placeTile(tile);
    }

    public void placeAnimal(Animal animal, HexCoord position) {
        if (animal.canPlace(position, board)) {
            Space target = board.getCell(position);
            target.placeAnimal(animal.getName());
        } else {
            throw new RuntimeException("Tried to place a " + animal.getName() + " on an invalid tile at " + position);
        }
    }
}

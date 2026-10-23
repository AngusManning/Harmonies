package manning.angus.harmonies.gamelogic;

import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.hexgrid.DefaultHexGrids;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;
import manning.angus.harmonies.gamelogic.scoring.ScoringRule;

import java.util.*;

public class Board {
    private final int width;
    private final int height;
    private final HexGrid<Space> board;
    private final Set<ScoringRule> scoringRules;

    public Board (int width, int height, ScoringRule waterScoring) {
        this.width = width;
        this.height = height;
        board = DefaultHexGrids.rectangularHexGrid(width, height, Space::new);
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

    public boolean canPlayTile(Tile tile, HexCoord position) {
        return board.getCell(position).canPlaceTile(tile);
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

    public HexGrid<Space> getGrid() {
        return board;
    }

    public Space getSpace(HexCoord coord) {
        return board.getCell(coord);
    }

    public void clear() {
        for (Space space : board) {
            space.clear();
        }
    }
}

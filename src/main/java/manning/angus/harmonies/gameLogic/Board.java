package manning.angus.harmonies.gameLogic;

import javafx.util.Pair;

import java.util.*;

public class Board {
    private final int width;
    private final int height;
    private final RectHexGrid<Space> board;
    private final WaterScoring waterScoring;

    public Board (int width, int height, boolean isInternal, WaterScoring waterScoring) {
        this.width = width;
        this.height = height;
        board = new RectHexGrid<Space>(width, height, isInternal);
        this.waterScoring = waterScoring;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int score() {
        int score = 0;
        HexGrid<Boolean> scored = new RectHexGrid<>(width, height, board.isInternal());
        RectHexGridIterator<Space> iterator = board.iterator();
        while (iterator.hasNext()) {
            Pair<HexCoord, Space> pair = iterator.nextKV();
            HexCoord coord = pair.getKey();
            Space space = pair.getValue();

            if (!(space.isEmpty() || scored.getCell(coord))) {
                scored.setCell(true, coord);

                switch (space.getTop()) {
                    case LEAVES:
                        score += scoreTree(space);
                        break;
                    case BUILDING:
                        score += scoreBuilding(space, coord);
                        break;
                    case MOUNTAIN:
                        score += scoreMountain(space, coord);
                        break;
                    case FIELD:
                        score += scoreField(coord, scored);
                        break;
                    case WATER:
                        break;
                }
            }

        }
        return score;
    }

    private int scoreTree(Space space) {
        return switch (space.getHeight()) {
            case 1 -> 1;
            case 2 -> 3;
            case 3 -> 7;
            default -> 0;
        };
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

    private int scoreMountain(Space space, HexCoord coord) {
        for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
            Space neighbour = board.getCell(neighbourCoord);
            if (!neighbour.isEmpty()) {
                if (neighbour.getTop() == Tile.MOUNTAIN) {
                    return switch (space.getHeight()) {
                        case 1 -> 1;
                        case 2 -> 3;
                        case 3 -> 7;
                        default -> 0;
                    };
                }
            }
        }

        return 0;
    }

    private int scoreField(HexCoord coord, HexGrid<Boolean> scored) {
        Queue<HexCoord> toVisit = new LinkedList<>();
        Set<HexCoord> seen = new TreeSet<>();
        toVisit.add(coord);
        toVisit.add(coord);

        while (!toVisit.isEmpty()) {
            HexCoord current = toVisit.remove();
            scored.setCell(true, current);
            for (HexCoord neighbourCoord : board.getNeighbours(coord)) {
                Space neighbour = board.getCell(neighbourCoord);
                if (!neighbour.isEmpty()) {
                    if (neighbour.getTop() == Tile.FIELD && !seen.contains(current)) {
                        toVisit.add(neighbourCoord);
                        seen.add(neighbourCoord);
                    }
                }
            }
        }

        return seen.size() >= 2 ? 5 : 0;
    }

    public void playTile(Tile tile, HexCoord position) {
        Space target = board.getCell(position);
        target.placeTile(tile);
    }
}

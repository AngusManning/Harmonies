package manning.angus.harmonies.gamelogic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

import java.util.Map;

public class TilePattern {
    private SpaceContents centre;
    private Map<HexCoord, SpaceContents> otherSpaces;

    public TilePattern(@JsonProperty("centre") SpaceContents centre, @JsonProperty("otherSpaces") Map<HexCoord, SpaceContents> otherSpaces) {
        this.centre = centre;
        this.otherSpaces = otherSpaces;
    }

    public SpaceContents getCentre() {
        return centre;
    }

    public Map<HexCoord, SpaceContents> getOtherSpaces() {
        return otherSpaces;
    }

    public boolean matches(HexCoord target, HexGrid<Space> board) {
//      Match the centre tile of the pattern
        if (board.isInGrid(target)) {
            if (!board.getCell(target).getContents().equals(centre)) {
                return false;
            }
        }

//      Try to match the other tiles of the pattern for all 6 rotations
        for (int i = 0; i < 360; i += 60) {
            boolean match = true;
            for (HexCoord offset : otherSpaces.keySet()) {
                SpaceContents desired = otherSpaces.get(offset);
                HexCoord coord = target.addTo(offset.rotate(i));
                if (!board.isInGrid(coord)) {
                    match = false;
                    break;
                }
                if (!board.getCell(coord).getContents().equals(desired)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }

//      Return false if there were no matches for any of the rotations
        return false;
    }

    public static void main(String[] args) {
        TilePattern testPattern = new TilePattern(
                new SpaceContents(1, Tile.FIELD),
                Map.of(
                        new HexCoord(1,0), new SpaceContents(1, Tile.FIELD),
                        new HexCoord(-1, 0), new SpaceContents(2, Tile.LEAVES)
                )
        );

        ObjectMapper mapper = new ObjectMapper();

        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(testPattern);
            System.out.println(json);
            TilePattern readPattern = mapper.readerFor(TilePattern.class).readValue(json);
            System.out.println("Centre: " + readPattern.centre);
            System.out.println("Other spaces: " + readPattern.otherSpaces);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

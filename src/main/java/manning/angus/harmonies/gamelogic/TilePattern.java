package manning.angus.harmonies.gamelogic;

import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;

import java.util.Map;

public class TilePattern {
    private SpaceContents centre;
    private Map<HexCoord, SpaceContents> otherSpaces;

    public SpaceContents getCentre() {
        return centre;
    }

    public Map<HexCoord, SpaceContents> getOtherSpaces() {
        return otherSpaces;
    }
}

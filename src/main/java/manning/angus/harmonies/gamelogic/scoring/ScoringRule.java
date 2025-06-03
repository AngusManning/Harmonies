package manning.angus.harmonies.gamelogic.scoring;

import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

public abstract class ScoringRule {
    public abstract int score(HexGrid<Space> board);
}

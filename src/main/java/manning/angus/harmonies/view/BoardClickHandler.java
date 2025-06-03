package manning.angus.harmonies.view;

import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;

public interface BoardClickHandler {
    public void handleClick(HexCoord clickedCoord);
}

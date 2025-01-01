package manning.angus.harmonies.gameLogic;

public abstract class ScoringRule {
    public abstract int score(RectHexGrid<Space> board);
}

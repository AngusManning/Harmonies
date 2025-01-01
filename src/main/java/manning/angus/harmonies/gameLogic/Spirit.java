package manning.angus.harmonies.gameLogic;

public class Spirit extends Card {
    private boolean played;
    private final ScoringRule scoringRule;

    public Spirit(String name, ScoringRule scoringRule, TilePattern pattern) {
        super(name, "resources/manning/angus/harmonies/Images/Cards" + name + ".png", pattern);
        this.scoringRule = scoringRule;
        played = false;
    }

    @Override
    public boolean isCompleted() {
        return played;
    }

    public ScoringRule getScoringRule() {
        return scoringRule;
    }
}

package manning.angus.harmonies.gameLogic;

public class Animal extends Card {
    private final int total;
    private int played;
    private final int[] scores;

    public Animal(String name, int count, int[] scores, TilePattern pattern) {
        super(name, "resources/manning/angus/harmonies/Images/Cards" + name + ".png", pattern);
        total = count;
        played = 0;
        this.scores = scores;
    }

    @Override
    public boolean isCompleted() {
        return total == played;
    }

    public int score() {
        return scores[played - 1];
    }
}

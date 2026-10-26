package manning.angus.harmonies.gamelogic;

import javafx.collections.FXCollections;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class SoloGame extends Game {
    public SoloGame(Player player, List<Animal> animalDeck) {
        super(List.of(player), animalDeck);
    }

    @Override
    public boolean removeHand(List<Tile> hand) {
        if (tilePool.contains(hand)) {
            tilePool.clear();
            for (int i = 0; i < 3; i++) {
                pullFromBag();
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    protected void populateTilePool() {
        tilePool = FXCollections.observableArrayList();
        for (int i = 0; i < 3; i++) {
            pullFromBag();
        }
    }
}

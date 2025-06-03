package manning.angus.harmonies.gamelogic;

import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;

import java.util.List;

public class Game {
    private List<Animal> animalDeck;
    private List<Seat> seats;
    private int turn;

    private List<Animal> getShop() {
        return animalDeck.stream().limit(5).toList();
    }
}

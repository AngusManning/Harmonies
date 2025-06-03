package manning.angus.harmonies.gamelogic;

import manning.angus.harmonies.gamelogic.card.Card;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;

import java.util.List;

public class Seat {
    private Board board;
    private List<Card> activeCards;
    private List<Card> completedCards;
    private Player player;

    public Seat(Player player, Board board) {
        this.player = player;
        this.board = board;
    }
}

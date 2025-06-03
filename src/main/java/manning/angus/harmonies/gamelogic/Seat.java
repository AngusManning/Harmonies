package manning.angus.harmonies.gamelogic;

import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.card.Card;

import java.util.ArrayList;
import java.util.List;

public class Seat {
    private final Game game;
    private Board board;
    private List<Card> activeCards;
    private List<Card> completedCards;
    private Player player;
    private List<Tile> tiles;
    private Boolean isTurn;
    private Boolean hasTakenCard;
    private Boolean hasDrafted;

    public Seat(Player player, Board board, Game game) {
        this.player = player;
        this.board = board;
        this.game = game;
        activeCards = new ArrayList<>();
        completedCards = new ArrayList<>();
        tiles = new ArrayList<>();
        isTurn = false;
        hasTakenCard = false;
        hasDrafted = false;
    }

    public void takeCard(Animal card) {
        if (isTurn && !hasTakenCard && activeCards.size() <= 4) {
            if (game.removeCard(card)) {
                activeCards.add(card);
                hasTakenCard = true;
            }
        }
    }

    public void takeHandOfTiles(List<Tile> hand) {
        if (isTurn && !hasDrafted) {
            if (game.removeHand(hand)) {
                hand = hand;
                hasDrafted = true;
            }
        }
    }

    public void endTurn() {
        if (isTurn && hasDrafted) {
            isTurn = false;
            game.nextTurn();
        }
    }

    public void startTurn() {
        isTurn = true;
        hasDrafted = false;
        hasTakenCard = false;
    }
}

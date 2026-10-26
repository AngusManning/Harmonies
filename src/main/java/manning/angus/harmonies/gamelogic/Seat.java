package manning.angus.harmonies.gamelogic;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.card.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Seat {
    private final Game game;
    private Board board;
    private ObservableList<Card> activeCards;
    private ObservableList<Card> completedCards;
    private Player player;
    private ListProperty<Tile> tiles;
    private Boolean isTurn;
    private Boolean hasTakenCard;
    private Boolean hasDrafted;

    public Seat(Player player, Board board, Game game) {
        this.player = player;
        this.board = board;
        this.game = game;
        activeCards = FXCollections.observableArrayList();
        completedCards = FXCollections.observableArrayList();
        tiles = new SimpleListProperty<>(FXCollections.observableArrayList());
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
                tiles.addAll(hand);
                hasDrafted = true;
            }
        }
    }

    public void endTurn() {
        if (isTurn && hasDrafted && tiles.isEmpty()) {
            isTurn = false;
            game.nextTurn();
        }
    }

    public void startTurn() {
        isTurn = true;
        hasDrafted = false;
        hasTakenCard = false;
    }

    public Player getPlayer() {
        return player;
    }

    public ListProperty<Tile> getHandOfTiles() {
        return tiles;
    }

    public Board getBoard() {
        return board;
    }
}

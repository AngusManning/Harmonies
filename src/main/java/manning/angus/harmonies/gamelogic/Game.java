package manning.angus.harmonies.gamelogic;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;

import java.util.*;
import java.util.stream.Stream;

public class Game {
    protected List<Animal> animalDeck;
    protected ObservableList<Animal> shop;
    protected List<Seat> seats;
    protected List<Tile> bag;
    protected ObservableList<List<Tile>> tilePool;
    protected int turn;

    public Game(List<Player> players, List<Animal> animalDeck) {
        seats = new ArrayList<>(players.size());
        for (Player player : players) {
            Board board = new Board(5, 5, DefautScoringRules.RIVER);
            seats.add(new Seat(player, board, this));
        }

        populateBag();
        populateTilePool();

        this.animalDeck = animalDeck;
        Collections.shuffle(animalDeck);
        populateShop();

        turn = 0;
        seats.get(0).startTurn();
    }

    public List<List<Tile>> getTilePool() {
        return tilePool;
    }

    protected boolean pullFromBag() {
        if (bag.size() < 3) {
            return false;
        }
        List<Tile> hand = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            hand.add(bag.remove(0));
        }
        tilePool.add(hand);
        return true;
    }

    public boolean removeHand(List<Tile> hand) {
        if (tilePool.contains(hand)) {
            tilePool.remove(hand);
            pullFromBag();
            return true;
        } else {
            return false;
        }
    }

    public List<Animal> getShop() {
        return shop;
    }

    protected boolean drawFromDeck() {
        if (animalDeck.isEmpty()) {
            return false;
        }
        shop.add(animalDeck.remove(0));
        return true;
    }

    public boolean removeCard(Animal card) {
        if (shop.contains(card)) {
            shop.remove(card);
            drawFromDeck();
            return true;
        } else {
            return false;
        }
    }

    public void nextTurn() {
        turn = turn + 1 % seats.size();
        seats.get(turn).startTurn();
    }

    public Optional<Seat> getSeat(Player player) {
        return seats.stream().filter(s -> s.getPlayer() == player).findFirst();
    }

    protected void populateBag() {
        bag = new ArrayList<>();
        bag.addAll(Stream.generate(() -> Tile.LEAVES).limit(19).toList());
        bag.addAll(Stream.generate(() -> Tile.TRUNK).limit(21).toList());
        bag.addAll(Stream.generate(() -> Tile.MOUNTAIN).limit(23).toList());
        bag.addAll(Stream.generate(() -> Tile.FIELD).limit(19).toList());
        bag.addAll(Stream.generate(() -> Tile.BUILDING).limit(15).toList());
        bag.addAll(Stream.generate(() -> Tile.WATER).limit(23).toList());
        Collections.shuffle(bag);
    }

    protected void populateTilePool() {
        tilePool = FXCollections.observableArrayList();
        for (int i = 0; i < 5; i++) {
            pullFromBag();
        }
    }

    protected void populateShop() {
        shop = FXCollections.observableArrayList();
        for (int i = 0; i < 5; i++) {
            drawFromDeck();
        }
    }
}

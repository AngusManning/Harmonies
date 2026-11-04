package manning.angus.harmonies.controller;

import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import manning.angus.harmonies.gamelogic.*;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.card.Card;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.view.*;

import java.util.Comparator;
import java.util.List;

public class TestController {
    @FXML
    BoardView boardView;

    @FXML
    Label score;

    Player player;
    Game game;
    Seat seat;

    @FXML
    ToggleGroup mainToggleGroup;
    ObservableList<Tile> sandboxTileHand;
    @FXML
    TileHandView handView;
    ObservableList<Card> sandboxCardHand;
    @FXML
    public CardHandView cardHandView;
    @FXML
    private void initialize() {
        player = new Player("test");
        List<Animal> animalDeck = ResourceLoader.getDefaultAnimalDeck();
        game = new SoloGame(player, animalDeck);
        seat = game.getSeat(player).get();

//        tileTypes.getItems().addAll(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        score.setFont(new Font("Comic Sans MS", 30));

        sandboxTileHand = FXCollections.observableArrayList(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER);
        handView.setCollection(sandboxTileHand);

//        handView.setCollection(seat.getHandOfTiles());
        seat.takeHandOfTiles(game.getTilePool().get(0));
//        System.out.println(Arrays.toString(hand.getHand().toArray()));
        boardView.setBoard(seat.getBoard().getGrid());
        boardView.setBoardClickHandler(this::sandboxClick);
//        boardView.setBoardClickHandler(this::handClick);

        boardView.redraw();
//        Animal testGator = animalDeck.stream().filter((a) -> a.getName().equals("Alligator")).findFirst().get();
//        Animal testKingfisher = animalDeck.stream().filter((a) -> a.getName().equals("Kingfisher")).findFirst().get();
//        Animal testBat = animalDeck.stream().filter((a) -> a.getName().equals("Bat")).findFirst().get();
//        Animal testSquirrel = animalDeck.stream().filter((a) -> a.getName().equals("Squirrel")).findFirst().get();
        System.out.println(animalDeck.size());
        sandboxCardHand = FXCollections.observableArrayList(ResourceLoader.getDefaultAnimalDeck());
        animalDeck.sort(Comparator.comparing(Card::getName));
        cardHandView.setCollection(sandboxCardHand);
    }

    private void sandboxClick(HexCoord coord) {
        Board board = seat.getBoard();

        if (cardHandView.hasSelectedElement()) {
            Card selectedCard = cardHandView.getSelectedElement();
            if (selectedCard.canPlace(coord, board.getGrid())) {
                selectedCard.place(coord, board.getGrid());
                boardView.redraw();
            }
        } else if (handView.hasSelectedElement()) {
            if (board.canPlayTile(handView.getSelectedElement(), coord)) {
                board.playTile(handView.getSelectedElement(), coord);
                boardView.redraw();
                score.setText(Integer.toString(board.score()));
            }
        }
    }

    private void handClick(HexCoord coord) {
        System.out.println(mainToggleGroup.getSelectedToggle());
        Board board = seat.getBoard();

        if (cardHandView.hasSelectedElement()) {
            Card selectedCard = cardHandView.getSelectedElement();
            if (selectedCard.canPlace(coord, board.getGrid())) {
                selectedCard.place(coord, board.getGrid());
                boardView.redraw();
            }
        } else if (handView.hasSelectedElement()) {
            if (board.canPlayTile(handView.getSelectedElement(), coord)) {
                board.playTile(handView.removeSelectedElement(), coord);
                boardView.redraw();
                score.setText(Integer.toString(board.score()));

                if (seat.getHandOfTiles().isEmpty()) {
                    seat.endTurn();
                    seat.takeHandOfTiles(game.getTilePool().get(0));
                }
            }
        }
    }
}

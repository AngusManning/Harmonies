package manning.angus.harmonies.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import manning.angus.harmonies.gamelogic.*;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.view.BoardView;
import manning.angus.harmonies.view.HandView;

import java.util.List;

public class TestController {
    @FXML
    BoardView boardView;

    @FXML
    Label score;

//    @FXML
//    ChoiceBox<Tile> tileTypes;

//    @FXML
//    HandView testHand;

    @FXML
    HandView hand;

    Player player;
    Game game;
    Seat seat;

    @FXML
    private void initialize() {
        player = new Player("test");
        List<Animal> animalDeck = ResourceLoader.getDefaultAnimalDeck();
        game = new SoloGame(player, animalDeck);
        seat = game.getSeat(player).get();

//        tileTypes.getItems().addAll(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        score.setFont(new Font("Comic Sans MS", 30));

//        testHand.setHand(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        hand.setBoundHand(seat.getHandOfTiles());
        seat.takeHandOfTiles(game.getTilePool().get(0));
//        System.out.println(Arrays.toString(hand.getHand().toArray()));
        boardView.setBoard(seat.getBoard().getGrid());
        boardView.setBoardClickHandler(this::handClick);

        boardView.redraw();
    }

//    private void sandboxClick(HexCoord coord) {
//        if (testHand.hasTileSelected()) {
//            Board board = seat.getBoard();
//            if (board.canPlayTile(testHand.getSelectedTile(), coord)) {
//                board.playTile(testHand.getSelectedTile(), coord);
//                boardView.redraw();
//                score.setText(Integer.toString(board.score()));
//            }
//        }
//    }

    private void handClick(HexCoord coord) {
        if (hand.hasTileSelected()) {
            Board board = seat.getBoard();
            if (board.canPlayTile(hand.getSelectedTile(), coord)) {
                board.playTile(hand.removeSelectedTile(), coord);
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

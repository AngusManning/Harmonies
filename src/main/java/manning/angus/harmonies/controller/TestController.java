package manning.angus.harmonies.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Game;
import manning.angus.harmonies.gamelogic.Player;
import manning.angus.harmonies.gamelogic.Seat;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;
import manning.angus.harmonies.view.BoardView;
import manning.angus.harmonies.view.HandView;

import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class TestController {
    @FXML
    BoardView boardView;

    @FXML
    Label score;

//    @FXML
//    ChoiceBox<Tile> tileTypes;

    @FXML
    HandView testHand;

//    @FXML
//    HandView hand;

    Player player;
    Game game;
    Seat seat;

    @FXML
    private void initialize() {
        player = new Player("test");
        game = new Game(List.of(player));
        seat = game.getSeat(player).get();

//        tileTypes.getItems().addAll(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        score.setFont(new Font("Comic Sans MS", 30));

        testHand.setHand(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

//        hand.setBoundHand(seat.getHandOfTiles());
        seat.takeHandOfTiles(game.getTilePool().get(0));
        System.out.println(Arrays.toString(seat.getHandOfTiles().toArray()));
//        System.out.println(Arrays.toString(hand.getHand().toArray()));
        boardView.setBoard(seat.getBoard().getGrid());
        boardView.setBoardClickHandler(this::sandboxClick);

        boardView.redraw();
    }

    private void sandboxClick(HexCoord coord) {
        if (testHand.hasTileSelected()) {
            Board board = seat.getBoard();
            if (board.canPlayTile(testHand.getSelectedTile(), coord)) {
                board.playTile(testHand.getSelectedTile(), coord);
                boardView.redraw();
                score.setText(Integer.toString(board.score()));
            }
        }
    }

//    private void handClick(HexCoord coord) {
//        if (hand.hasTileSelected()) {
//            Board board = seat.getBoard();
//            if (board.canPlayTile(hand.getSelectedTile(), coord)) {
//                board.playTile(hand.removeSelectedTile(), coord);
//                boardView.redraw();
//                score.setText(Integer.toString(board.score()));
//
//                if (seat.getHandOfTiles().isEmpty()) {
//                    seat.endTurn();
//                    seat.takeHandOfTiles(game.getTilePool().get(0));
//                }
//            }
//        }
//    }
}

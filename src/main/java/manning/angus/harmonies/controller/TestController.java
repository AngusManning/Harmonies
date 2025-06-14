package manning.angus.harmonies.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;
import manning.angus.harmonies.view.BoardView;
import manning.angus.harmonies.view.HandView;

import java.util.List;
import java.util.Queue;

public class TestController {
    @FXML
    BoardView boardView;

    @FXML
    Label score;

    @FXML
    ChoiceBox<Tile> tileTypes;

    @FXML
    HandView hand;

    @FXML
    private void initialize() {
        tileTypes.getItems().addAll(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        hand.setHand(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        Board board = new Board(5,5, DefautScoringRules.ISLANDS);
        boardView.setBoard(board.getGrid());
        boardView.setBoardClickHandler(coord -> {
            if (board.canPlayTile(tileTypes.getValue(), coord)) {
                board.playTile(tileTypes.getValue(), coord);
                boardView.redraw();
                score.setText(Integer.toString(board.score()));
            }
        });

        boardView.redraw();
    }
}

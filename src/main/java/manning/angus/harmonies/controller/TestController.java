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

import java.util.List;
import java.util.Queue;

public class TestController {
    @FXML
    BoardView boardView;

    @FXML
    Label testLabel;

    @FXML
    ChoiceBox<Tile> tileTypes;

    @FXML
    private void initialize() {
        tileTypes.getItems().addAll(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        Board board = new Board(5,5, DefautScoringRules.RIVER);
        boardView.setBoard(board.getGrid());
        boardView.setBoardClickHandler(coord -> {
            board.playTile(tileTypes.getValue(), coord);
            boardView.redraw();
        });

//        board.playTile(Tile.FIELD, new HexCoord(0, 0));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 2));
//        board.playTile(Tile.WATER, new HexCoord(0, 3));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 4));
//        board.playTile(Tile.BUILDING, new HexCoord(0, 4));
//        board.playTile(Tile.FIELD, new HexCoord(1, 0));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
//        board.playTile(Tile.WATER, new HexCoord(1, 2));
//        board.playTile(Tile.TRUNK, new HexCoord(1, 3));
//        board.playTile(Tile.LEAVES, new HexCoord(1, 3));
//        board.playTile(Tile.BUILDING, new HexCoord(2, 0));
//        board.playTile(Tile.BUILDING, new HexCoord(2, 0));
//        board.playTile(Tile.WATER, new HexCoord(2, 1));
//        board.playTile(Tile.BUILDING, new HexCoord(2, 2));
//        board.playTile(Tile.TRUNK, new HexCoord(2, 3));
//        board.playTile(Tile.TRUNK, new HexCoord(2, 3));
//        board.playTile(Tile.LEAVES, new HexCoord(2, 3));
//        board.playTile(Tile.WATER, new HexCoord(3, -1));
//        board.playTile(Tile.WATER, new HexCoord(3, 0));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
//        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
//        board.playTile(Tile.FIELD, new HexCoord(3, 2));
//        board.playTile(Tile.WATER, new HexCoord(4, -2));
//        board.playTile(Tile.LEAVES, new HexCoord(4, -1));
//        board.playTile(Tile.FIELD, new HexCoord(4, 1));
//        board.playTile(Tile.TRUNK, new HexCoord(4, 2));
//        board.playTile(Tile.TRUNK, new HexCoord(4, 2));
//        board.playTile(Tile.LEAVES, new HexCoord(4, 2));
        boardView.redraw();
    }
}

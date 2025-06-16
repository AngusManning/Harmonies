package manning.angus.harmonies;

import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Game;
import manning.angus.harmonies.gamelogic.Player;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.view.TileGraphics;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        Player player = new Player("Angus");
        Game game = new Game(List.of(player));
        game.getSeat(player);

        TileGraphics.getImage(Tile.FIELD);

        Board board = new Board(5 , 5, DefautScoringRules.RIVER);
        board.playTile(Tile.FIELD, new HexCoord(0, 0));
        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 2));
        board.playTile(Tile.WATER, new HexCoord(0, 3));
        board.playTile(Tile.MOUNTAIN, new HexCoord(0, 4));
        board.playTile(Tile.BUILDING, new HexCoord(0, 4));
        board.playTile(Tile.FIELD, new HexCoord(1, 0));
        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(1, 1));
        board.playTile(Tile.WATER, new HexCoord(1, 2));
        board.playTile(Tile.TRUNK, new HexCoord(1, 3));
        board.playTile(Tile.LEAVES, new HexCoord(1, 3));
        board.playTile(Tile.FIELD, new HexCoord(2, 0));
//        board.playTile(Tile.BUILDING, new HexCoord(2, 0));
//        board.playTile(Tile.BUILDING, new HexCoord(2, 0));
        board.playTile(Tile.WATER, new HexCoord(2, 1));
        board.playTile(Tile.BUILDING, new HexCoord(2, 2));
        board.playTile(Tile.TRUNK, new HexCoord(2, 3));
        board.playTile(Tile.TRUNK, new HexCoord(2, 3));
        board.playTile(Tile.LEAVES, new HexCoord(2, 3));
        board.playTile(Tile.WATER, new HexCoord(3, -1));
        board.playTile(Tile.WATER, new HexCoord(3, 0));
        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(3, 1));
        board.playTile(Tile.FIELD, new HexCoord(3, 2));
        board.playTile(Tile.WATER, new HexCoord(4, -2));
        board.playTile(Tile.LEAVES, new HexCoord(4, -1));
        board.playTile(Tile.FIELD, new HexCoord(4, 1));
        board.playTile(Tile.TRUNK, new HexCoord(4, 2));
        board.playTile(Tile.TRUNK, new HexCoord(4, 2));
        board.playTile(Tile.LEAVES, new HexCoord(4, 2));

        System.out.println(board.score());
    }
}

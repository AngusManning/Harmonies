package manning.angus.harmonies.application;

import manning.angus.harmonies.gamelogic.*;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.scoring.DefautScoringRules;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.ResourceLoader;
import manning.angus.harmonies.view.TileGraphics;

import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        Player player = new Player("Angus");
        List<Animal> animalDeck = ResourceLoader.getDefaultAnimalDeck();
        Game game = new Game(List.of(player), List.of());
        game.getSeat(player);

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
        board.playTile(Tile.MOUNTAIN, new HexCoord(2, -1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(2, -1));
        board.playTile(Tile.MOUNTAIN, new HexCoord(2, -1));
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

        Animal animal = new Animal("Bateleur", new int[] {5, 11}, new TilePattern(
                new SpaceContents(3, Tile.MOUNTAIN),
                Map.of(new HexCoord(1,0), new SpaceContents(1, Tile.FIELD))
        ));

        System.out.println("Place animal on (1,1): " + animal.canPlace(new HexCoord(1,1), board.getGrid()) + " (Yes)");
        animal.place(new HexCoord(1,1), board.getGrid());
        try {
            animal.place(new HexCoord(1, 1), board.getGrid());
        } catch (Exception e) {
            System.out.println("Got expected error when placing down invalid animal");
        }
        System.out.println("Place animal on (1,1) after playing one down: " + animal.canPlace(new HexCoord(1,1), board.getGrid()) + " (No)");
        System.out.println("Place animal on (2, -1): " + animal.canPlace(new HexCoord(2,-1), board.getGrid()) + " (Yes)");
        animal.place(new HexCoord(2,-1), board.getGrid());
        try {
            animal.place(new HexCoord(2, -1), board.getGrid());
        } catch (Exception e) {
            System.out.println("Got expected error when placing down invalid animal");
        }
        System.out.println("Place animal on (3,1): " + animal.canPlace(new HexCoord(3,1), board.getGrid()) + " (No)");
        try {
            animal.place(new HexCoord(3, 1), board.getGrid());
        } catch (Exception e) {
            System.out.println("Got expected error when placing down invalid animal");
        }
        System.out.println("Place animal on (2,2): " + animal.canPlace(new HexCoord(2,2), board.getGrid()) + " (No)");
        System.out.println("Place animal on (0,1): " + animal.canPlace(new HexCoord(0,1), board.getGrid()) + " (No)");
        System.out.println("Place animal on (-1,1): " + animal.canPlace(new HexCoord(-1,1), board.getGrid()) + " (No)");

    }
}

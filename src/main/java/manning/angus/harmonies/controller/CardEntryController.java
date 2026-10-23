package manning.angus.harmonies.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.Tile;
import manning.angus.harmonies.gamelogic.TilePattern;
import manning.angus.harmonies.gamelogic.card.Animal;
import manning.angus.harmonies.gamelogic.hexgrid.DynamicHexGrid;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGridIterator;
import manning.angus.harmonies.view.BoardView;
import manning.angus.harmonies.view.HandView;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;

public class CardEntryController {
    @FXML
    public BoardView boardView;
    @FXML
    public TextField name;
    @FXML
    public TextField scores;
    @FXML
    public TextField artUrl;
    @FXML
    public HandView tileMenu;
    @FXML
    public Button add;
    @FXML
    public Button clear;
    @FXML
    public TextField saveLocation;
    @FXML
    public Button save;

    private DynamicHexGrid<Space> patternInput;
    private List<Animal> animals;

    public CardEntryController() {
        animals = new ArrayList<>();
    }

    @FXML
    private void initialize() {
        // Construct grid for pattern entry
        patternInput = new DynamicHexGrid<Space>();
        // To make the hexagonal grid, we use rotational symmetry to define it in brief
        patternInput.addCell(new HexCoord(0,0), new Space());
        HexCoord[] toAdd = new HexCoord[] {new HexCoord(1,0), new HexCoord(2,0), new HexCoord(1,1)};
        for (int i = 0; i < 360; i += 60) {
            for (HexCoord coord : toAdd) {
                patternInput.addCell(coord.rotate(i), new Space());
            }
        }

        boardView.setBoard(patternInput);
        boardView.setBackgroundFill(Color.ANTIQUEWHITE);
        Point2D origin = new Point2D(
                (boardView.getWidth() - boardView.getScale()) / 2,
                (boardView.getHeight() - boardView.getScale()) / 2
        );
        boardView.setOrigin(origin);
        boardView.redraw();

        boardView.setBoardClickHandler(this::patternClick);

        tileMenu.setHand(List.of(Tile.TRUNK, Tile.LEAVES, Tile.MOUNTAIN, Tile.FIELD, Tile.BUILDING, Tile.WATER));

        add.setOnAction((e) -> {this.addAnimal();});
        clear.setOnAction((e) -> {this.clear();});
        save.setOnAction((e) -> {this.save();});
    }

    private Optional<TilePattern> getPattern() {
        SpaceContents centre = patternInput.getCell(new HexCoord(0,0)).getContents();

        if (centre.equals(new SpaceContents())) {
            return Optional.empty();
        }

        HexGridIterator<Space> iterator = patternInput.iterator();
        Map<HexCoord, SpaceContents> otherSpaces = new HashMap<>();

        while (iterator.hasNext()) {
            HexCoord coord = iterator.nextCoord();
            SpaceContents contents = patternInput.getCell(coord).getContents();
            if (!coord.equals(new HexCoord(0,0)) && !contents.equals(new SpaceContents())) {
                otherSpaces.put(coord, contents);
            }
        }
        return Optional.of(new TilePattern(centre, otherSpaces));
    }

    private Optional<int[]> parseScores() {
        String[] splitScores = scores.getText().split(",");
        int[] scores = new int[splitScores.length];
        for (int i = 0; i < scores.length; i++) {
            try {
                scores[i] = Integer.parseUnsignedInt(splitScores[i].strip());
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        }
        return Optional.of(scores);
    }

    private void addAnimal() {
        if (name.getText().isEmpty()) {
            System.out.println("No name");
            return;
        }
        Optional<TilePattern> pattern = getPattern();
        if (pattern.isEmpty()) {
            System.out.println("Invalid pattern");
            return;
        }
        Optional<int[]> parsedScores = parseScores();
        if (parsedScores.isEmpty()) {
            System.out.println("Invalid scores");
            return;
        }
        Animal animal = null;
        if (!artUrl.getText().isEmpty()) {
            try {
                URI readArtUrl = new URI(artUrl.getText());
                animal = new Animal(name.getText(), readArtUrl, parsedScores.get(), pattern.get());
            } catch (URISyntaxException e) {
                System.out.println("Invalid URL syntax");
                return;
            }
        } else {
            animal = new Animal(name.getText(), parsedScores.get(), pattern.get());
        }

        ObjectMapper mapper = new ObjectMapper();
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(animal);
            System.out.println(json);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        animals.add(animal);
        clear();
    }

    private void patternClick(HexCoord clickedCoord) {
        if (tileMenu.hasTileSelected()) {
            Tile toPlace = tileMenu.getSelectedTile();
            Space targetSpace = patternInput.getCell(clickedCoord);
            if (targetSpace.canPlaceTile(toPlace)) {
                targetSpace.placeTile(toPlace);
                boardView.redraw();
            }
        }
    }

    private void clear(){
        for (Space space : patternInput) {
            space.clear();
        }
        boardView.redraw();
        name.clear();
        scores.clear();
        artUrl.clear();
    }

    private void save() {
        try {
            URI saveUrl = new URI(saveLocation.getText());
            System.out.println("Valid save URL");
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        File file = new File(saveLocation.getText());
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writeValue(file, animals);
            System.out.println("Saved animals");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

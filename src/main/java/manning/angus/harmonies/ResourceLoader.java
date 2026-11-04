package manning.angus.harmonies;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import manning.angus.harmonies.application.CardEntryTool;
import manning.angus.harmonies.gamelogic.card.Animal;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Optional;

public class ResourceLoader {
    public static List<Animal> getDefaultAnimalDeck() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            InputStream resource = ResourceLoader.class.getResourceAsStream("json/Animals.json");
            System.out.println(resource);
            List<Animal> deck = mapper.readValue(resource, new TypeReference<List<Animal>>() {});
            return deck;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Image loadImage(URI path) {
        try {
            System.out.println("Loading: Images/" + path);
            InputStream resource = ResourceLoader.class.getResourceAsStream("Images/" + path);
            return new Image(resource);
        } catch (Exception e) {
            System.out.println("Error loading image resource at: " + path);
            return null;
        }
    }

    public static Scene loadSceneFromFXML(URI path) {
        try {
            System.out.println("Loading: FXML/" + path);
            FXMLLoader fxmlLoader = new FXMLLoader(ResourceLoader.class.getResource("FXML/" + path));
            return new Scene(fxmlLoader.load());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

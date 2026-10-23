package manning.angus.harmonies;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.scene.image.Image;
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
            return mapper.readValue(resource, new TypeReference<List<Animal>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Image loadImage(String path) {
        try {
            InputStream resource = ResourceLoader.class.getResourceAsStream(path);
            return new Image(resource);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

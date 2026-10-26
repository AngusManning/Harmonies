package manning.angus.harmonies.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import manning.angus.harmonies.ResourceLoader;

import java.io.IOException;
import java.net.URI;

public class CardEntryTool extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = ResourceLoader.loadSceneFromFXML(URI.create("CardEntry.fxml"));
        stage.setTitle("Harmonies card entry tool");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
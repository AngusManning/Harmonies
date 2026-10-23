package manning.angus.harmonies.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import manning.angus.harmonies.ResourceLoader;

import java.io.IOException;

public class TestApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = ResourceLoader.loadSceneFromFXML("FXML/test.fxml");
        stage.setTitle("Solo game prototype");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
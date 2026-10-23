package manning.angus.harmonies.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CardEntryTool extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CardEntryTool.class.getResource("FXML/CardEntry.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Harmonies card entry tool");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
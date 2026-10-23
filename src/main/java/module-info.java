module manning.angus.harmonies {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;

    exports manning.angus.harmonies.gamelogic;
    opens manning.angus.harmonies.gamelogic to javafx.fxml, com.fasterxml.jackson.databind;
    exports manning.angus.harmonies.gamelogic.hexgrid;
    opens manning.angus.harmonies.gamelogic.hexgrid to javafx.fxml;
    exports manning.angus.harmonies.gamelogic.scoring;
    opens manning.angus.harmonies.gamelogic.scoring to javafx.fxml;
    exports manning.angus.harmonies.gamelogic.card;
    opens manning.angus.harmonies.gamelogic.card to javafx.fxml, com.fasterxml.jackson.databind;
    exports manning.angus.harmonies.controller to javafx.fxml;
    opens manning.angus.harmonies.controller to javafx.fxml;
    exports manning.angus.harmonies.view to javafx.fxml;
    opens manning.angus.harmonies.view to javafx.fxml;
    exports manning.angus.harmonies.application;
    opens manning.angus.harmonies.application to javafx.fxml;
}
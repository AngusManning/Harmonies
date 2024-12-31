module manning.angus.harmonies {
    requires javafx.controls;
    requires javafx.fxml;


    opens manning.angus.harmonies to javafx.fxml;
    exports manning.angus.harmonies;
    exports manning.angus.harmonies.gameLogic;
    opens manning.angus.harmonies.gameLogic to javafx.fxml;
}
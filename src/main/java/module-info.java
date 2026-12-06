module demo.sistemainventario {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens demo.sistemainventario.controller to javafx.fxml;
    opens demo.sistemainventario to javafx.fxml;

    exports demo.sistemainventario;
}
module demo.sistemainventario {
    requires javafx.controls;
    requires javafx.fxml;


    opens demo.sistemainventario to javafx.fxml;
    exports demo.sistemainventario;
}
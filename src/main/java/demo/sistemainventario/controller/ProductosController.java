package demo.sistemainventario.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ProductosController {

    @FXML
    private Button btnAgregarProducto;

    @FXML
    private ComboBox<?> cbClasificacionVideojuego;

    @FXML
    private ComboBox<?> cbCondicion;

    @FXML
    private ComboBox<?> cbPlataformaVideojuego;

    @FXML
    private ComboBox<?> cbTipoPeriférico;

    @FXML
    private ComboBox<?> cbTipoProducto;

    @FXML
    private TextField txtAlmacenamientoConsola;

    @FXML
    private TextField txtAnnoLanzamientoProducto;

    @FXML
    private TextField txtCodigoProducto;

    @FXML
    private ComboBox<?> txtEstadoProducto;

    @FXML
    private TextField txtMarcaProducto;

    @FXML
    private TextField txtNombreProducto;

    @FXML
    private TextField txtPrecioProducto;

    @FXML
    private TextField txtProveedorProducto;

    @FXML
    private TextField txtStockProducto;

    @FXML
    void agregarProducto(ActionEvent event) {

    }

}


package demo.sistemainventario.controller;

import demo.sistemainventario.model.Producto;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainViewController {

    @FXML
    private Button btnActualizarProducto;

    @FXML
    private Button btnEliminarProducto;

    @FXML
    private Button btnGestionarProveedores;

    @FXML
    private Button btnRegistrarProducto;

    @FXML
    private TableColumn<Producto, Integer> colAnnoLanzamiento;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colEstado;

    @FXML
    private TableColumn<Producto, Integer> colObtenerMesesGarantia;

    @FXML
    private TableColumn<Producto, String> colMarca;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, String> colTipoProducto;

    @FXML
    private TableColumn<Producto, Double> calcularPrecioCompra;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML
    private TextField txtBuscarProducto;

    @FXML
    private void initialize(){
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipoProducto.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoProducto()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreProducto()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colAnnoLanzamiento.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnnoLanzamiento()));
        calcularPrecioCompra.setCellValueFactory(c ->new SimpleObjectProperty<>(c.getValue().getCalcularPrecioCompra));
        colObtenerMesesGarantia.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getObtenerMesesGarantia));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        //txtBuscarProducto ??

        //cargarProductos() ??
    }

    @FXML
    void actualizarProducto(ActionEvent event) {

    }

    @FXML
    void eliminarProducto(ActionEvent event) {

    }

    @FXML
    void gestionarProveedores(ActionEvent event) {

    }

    @FXML
    void registrarProducto(ActionEvent event) {

    }

}

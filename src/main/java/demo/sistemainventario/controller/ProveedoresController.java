package demo.sistemainventario.controller;

import demo.sistemainventario.Dao.DaoProveedor;
import demo.sistemainventario.Dao.InterfazDao;
import demo.sistemainventario.model.Proveedor;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class ProveedoresController {

    @FXML
    private Button btnEliminarProveedor;

    @FXML
    private Button btnRegistrarProveedor;

    @FXML
    private TableColumn<Proveedor, String> colCiudad;

    @FXML
    private TableColumn<Proveedor, String> colRazonSocial;

    @FXML
    private TableColumn<Proveedor, String> colRut;

    @FXML
    private TableColumn<Proveedor, String> colTelefono;

    @FXML
    private TableView<Proveedor> tablaProveedores;

    @FXML
    private TextField txtCiudadProveedor;

    @FXML
    private TextField txtRazonSocialProveedor;

    @FXML
    private TextField txtRutProveedor;

    @FXML
    private TextField txtTelefonoProveedor;

    private final InterfazDao<Proveedor> dao = new DaoProveedor();
    private final ObservableList<Proveedor> proveedores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRut()));
        colRazonSocial.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRazonSocial()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTelefono()));
        colCiudad.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCiudad()));

        tablaProveedores.setItems(proveedores);

        // Eliminar solo se habilita si hay una fila seleccionada
        btnEliminarProveedor.disableProperty().bind(
                tablaProveedores.getSelectionModel().selectedItemProperty().isNull());

        cargarTabla();
    }

    @FXML
    void registrarProveedor(ActionEvent event) {
        try {
            // El constructor valida cada dato (IllegalArgumentException si alguno es inválido)
            Proveedor proveedor = new Proveedor(
                    txtRutProveedor.getText().trim(),
                    txtRazonSocialProveedor.getText().trim(),
                    txtTelefonoProveedor.getText().trim(),
                    txtCiudadProveedor.getText().trim());

            dao.insertar(proveedor);   // SQLException si el RUT ya existe o falla la conexión
            cargarTabla();
            limpiarFormulario();

        } catch (IllegalArgumentException | SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    void eliminarProveedor(ActionEvent event) {
        Proveedor seleccionado = tablaProveedores.getSelectionModel().getSelectedItem();

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar proveedor");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getRazonSocial() + "?");
        confirmacion.setContentText("RUT: " + seleccionado.getRut());

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                dao.eliminar(seleccionado.getRut());
                proveedores.remove(seleccionado);
            } catch (SQLException e) {
                mostrarError(e.getMessage());   // ej.: "el proveedor tiene productos asociados"
            }
        }
    }

    private void cargarTabla() {
        try {
            proveedores.setAll(dao.obtenerTodos());
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los proveedores: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtRutProveedor.clear();
        txtRazonSocialProveedor.clear();
        txtTelefonoProveedor.clear();
        txtCiudadProveedor.clear();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
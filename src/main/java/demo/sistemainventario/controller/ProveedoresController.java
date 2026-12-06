package demo.sistemainventario.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ProveedoresController {

    @FXML
    private Button btnEliminarProveedor;

    @FXML
    private Button btnRegistrarProveedor;

    @FXML
    private TableColumn<?, ?> colCiudad;

    @FXML
    private TableColumn<?, ?> colRazonSocial;

    @FXML
    private TableColumn<?, ?> colRut;

    @FXML
    private TableColumn<?, ?> colTelefono;

    @FXML
    private TableView<?> tablaProveedores;

    @FXML
    private TextField txtCiudadProveedor;

    @FXML
    private TextField txtRazonSocialProveedor;

    @FXML
    private TextField txtRutProveedor;

    @FXML
    private TextField txtTelefonoProveedor;

    @FXML
    void eliminarProveedor(ActionEvent event) {

    }

    @FXML
    void registrarProveedor(ActionEvent event) {

    }

}

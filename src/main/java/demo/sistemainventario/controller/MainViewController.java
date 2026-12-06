package demo.sistemainventario.controller;

import demo.sistemainventario.Dao.DaoProducto;
import demo.sistemainventario.model.Garantizable;
import demo.sistemainventario.model.Producto;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.function.Consumer;

public class MainViewController {

    // ---------- Componentes del FXML (los nombres deben ser iguales a los fx:id) ----------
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

    // En el FXML esta columna se llama colGarantia
    @FXML
    private TableColumn<Producto, String> colGarantia;

    @FXML
    private TableColumn<Producto, String> colMarca;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, String> colTipoProducto;

    // En el FXML esta columna se llama colValorCalculado
    @FXML
    private TableColumn<Producto, Double> colValorCalculado;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML
    private TextField txtBuscarProducto;

    // ---------- Datos ----------
    private final DaoProducto daoProducto = new DaoProducto();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private FilteredList<Producto> listaFiltrada;

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipoProducto.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoProducto()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreProducto()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colAnnoLanzamiento.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnnoLanzamiento()));

        // calcularPrecioCompra() es un método normal, no un getter: lleva paréntesis y sin "get"
        colValorCalculado.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularPrecioCompra()));

        // obtenerMesesGarantia() pertenece a Garantizable: solo los productos que la implementan tienen garantía
        colGarantia.setCellValueFactory(c -> {
            Producto p = c.getValue();
            if (p instanceof Garantizable g) {
                return new SimpleStringProperty(g.obtenerMesesGarantia() + " meses");
            }
            return new SimpleStringProperty("N/A");
        });

        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        // Buscador: filtra por código, tipo, nombre, marca y estado
        listaFiltrada = new FilteredList<>(listaProductos, p -> true);
        txtBuscarProducto.textProperty().addListener((obs, viejo, nuevo) -> {
            String filtro = (nuevo == null) ? "" : nuevo.trim().toLowerCase();
            listaFiltrada.setPredicate(p -> filtro.isEmpty()
                    || contiene(p.getCodigo(), filtro)
                    || contiene(p.getTipoProducto(), filtro)
                    || contiene(p.getNombreProducto(), filtro)
                    || contiene(p.getMarca(), filtro)
                    || contiene(p.getEstado(), filtro));
        });
        tablaProductos.setItems(listaFiltrada);

        cargarProductos();
    }

    // ---------- Acciones de los botones ----------
    @FXML
    void registrarProducto(ActionEvent event) {
        abrirVentana("/demo/sistemainventario/productos-view.fxml", "Registrar producto");
        cargarProductos(); // refresca la tabla al cerrar la ventana
    }

    @FXML
    void actualizarProducto(ActionEvent event) {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un producto de la tabla primero.");
            return;
        }
        abrirVentana("/demo/sistemainventario/actualizar-view.fxml", "Actualizar producto",
                (ActualizarController ctrl) -> ctrl.setProducto(seleccionado));
        tablaProductos.refresh();
        cargarProductos();
    }

    @FXML
    void eliminarProducto(ActionEvent event) {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un producto de la tabla primero.");
            return;
        }

        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar \"" + seleccionado.getNombreProducto() + "\"?");
        confirmar.setHeaderText(null);

        if (confirmar.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                daoProducto.eliminar(seleccionado.getCodigo());
                cargarProductos();
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar el producto:\n" + e.getMessage());
            }
        }
    }

    @FXML
    void gestionarProveedores(ActionEvent event) {
        abrirVentana("/demo/sistemainventario/proveedores-view.fxml", "Gestionar proveedores");
    }

    // ---------- Métodos auxiliares ----------
    private void cargarProductos() {
        try {
            listaProductos.setAll(daoProducto.obtenerTodos());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudieron cargar los productos:\n" + e.getMessage());
        }
    }

    /** Abre un FXML en una ventana modal y espera a que se cierre. */
    private void abrirVentana(String rutaFxml, String titulo) {
        abrirVentana(rutaFxml, titulo, null);
    }

    /** Igual que la anterior, pero permite configurar el controlador de la vista antes de mostrarla. */
    private <T> void abrirVentana(String rutaFxml, String titulo, Consumer<T> configurar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFxml));
            Parent root = loader.load();

            if (configurar != null) {
                T controlador = loader.getController();
                configurar.accept(controlador);
            }

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo abrir la vista:\n" + e.getMessage());
        }
    }

    private boolean contiene(String texto, String filtro) {
        return texto != null && texto.toLowerCase().contains(filtro);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
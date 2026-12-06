package demo.sistemainventario.controller;

import demo.sistemainventario.Dao.DaoProducto;
import demo.sistemainventario.Dao.DaoProveedor;
import demo.sistemainventario.model.Accesorio;
import demo.sistemainventario.model.Consola;
import demo.sistemainventario.model.Producto;
import demo.sistemainventario.model.Proveedor;
import demo.sistemainventario.model.Videojuego;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class ProductosController {

    private static final String TIPO_VIDEOJUEGO = "Videojuego";
    private static final String TIPO_CONSOLA = "Consola";
    private static final String TIPO_ACCESORIO = "Accesorio";

    @FXML
    private Button btnAgregarProducto;

    // ----- Campos que dependen del tipo de producto -----
    @FXML
    private ComboBox<String> cbClasificacionVideojuego;

    @FXML
    private ComboBox<String> cbCondicion;

    @FXML
    private ComboBox<String> cbPlataformaVideojuego;

    @FXML
    private ComboBox<String> cbTipoPeriférico;

    @FXML
    private TextField txtAlmacenamientoConsola;

    // ----- Campos comunes a todos los productos -----
    @FXML
    private ComboBox<String> cbTipoProducto;

    @FXML
    private TextField txtAnnoLanzamientoProducto;

    @FXML
    private TextField txtCodigoProducto;

    @FXML
    private ComboBox<String> txtEstadoProducto;

    @FXML
    private TextField txtMarcaProducto;

    @FXML
    private TextField txtNombreProducto;

    @FXML
    private TextField txtPrecioProducto;

    @FXML
    private TextField txtProveedorProducto;   // aquí se escribe el RUT del proveedor

    @FXML
    private TextField txtStockProducto;

    private final DaoProducto daoProducto = new DaoProducto();
    private final DaoProveedor daoProveedor = new DaoProveedor();

    @FXML
    private void initialize() {
        cbTipoProducto.setItems(FXCollections.observableArrayList(TIPO_VIDEOJUEGO, TIPO_CONSOLA, TIPO_ACCESORIO));
        txtEstadoProducto.setItems(FXCollections.observableArrayList(Producto.ESTADOS));
        txtEstadoProducto.setValue("En bodega");

        // IMPORTANTE: estas listas deben coincidir con los valores que aceptan tus clases y la base de datos
        cbPlataformaVideojuego.setItems(FXCollections.observableArrayList(
                "PlayStation 5", "Xbox Series X|S", "Nintendo Switch", "PC"));
        cbClasificacionVideojuego.setItems(FXCollections.observableArrayList(
                "E", "E10+", "T", "M", "AO"));
        cbCondicion.setItems(FXCollections.observableArrayList(
                "Nuevo", "Usado"));
        cbTipoPeriférico.setItems(FXCollections.observableArrayList(
                "Control", "Teclado", "Mouse", "Audífonos"));

        // Al elegir el tipo, solo se habilitan los campos que corresponden
        cbTipoProducto.valueProperty().addListener((obs, anterior, nuevo) -> actualizarCamposSegunTipo(nuevo));
        actualizarCamposSegunTipo(null);
    }

    @FXML
    void agregarProducto(ActionEvent event) {
        try {
            String tipo = cbTipoProducto.getValue();
            if (tipo == null) {
                throw new IllegalArgumentException("Debes elegir el tipo de producto.");
            }

            String codigo = txtCodigoProducto.getText().trim();
            String nombre = txtNombreProducto.getText().trim();
            String marca = txtMarcaProducto.getText().trim();
            int anno = Integer.parseInt(txtAnnoLanzamientoProducto.getText().trim());
            int stock = Integer.parseInt(txtStockProducto.getText().trim());
            double precio = Double.parseDouble(txtPrecioProducto.getText().trim().replace(',', '.'));
            String estado = requerido(txtEstadoProducto, "el estado");

            String rut = txtProveedorProducto.getText().trim();
            Proveedor proveedor = buscarProveedor(rut);
            if (proveedor == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "No existe un proveedor con el RUT \"" + rut + "\".");
                return;
            }

            // Cada constructor valida sus datos y lanza IllegalArgumentException si algo no es válido
            Producto producto;
            if (tipo.equals(TIPO_VIDEOJUEGO)) {
                String plataforma = requerido(cbPlataformaVideojuego, "la plataforma");
                String clasificacion = requerido(cbClasificacionVideojuego, "la clasificación");
                producto = new Videojuego(codigo, nombre, marca, anno, stock, precio, estado, proveedor,
                        plataforma, clasificacion);

            } else if (tipo.equals(TIPO_CONSOLA)) {
                int almacenamiento = Integer.parseInt(txtAlmacenamientoConsola.getText().trim());
                String condicion = requerido(cbCondicion, "la condición");
                producto = new Consola(codigo, nombre, marca, anno, stock, precio, estado, proveedor,
                        almacenamiento, condicion);

            } else {
                String tipoPeriferico = requerido(cbTipoPeriférico, "el tipo de periférico");
                String condicion = requerido(cbCondicion, "la condición");
                producto = new Accesorio(codigo, nombre, marca, anno, stock, precio, estado, proveedor,
                        tipoPeriferico, condicion);
            }

            daoProducto.insertar(producto);

            mostrarAlerta(Alert.AlertType.INFORMATION, "Producto registrado correctamente.");
            cerrarVentana();

        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING,
                    "El año, el stock, el precio y el almacenamiento deben ser números válidos (sin separador de miles).");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo registrar el producto:\n" + e.getMessage());
        }
    }

    // ---------- Métodos auxiliares ----------

    /** Habilita solo los campos propios del tipo elegido y limpia los demás. */
    private void actualizarCamposSegunTipo(String tipo) {
        boolean videojuego = TIPO_VIDEOJUEGO.equals(tipo);
        boolean consola = TIPO_CONSOLA.equals(tipo);
        boolean accesorio = TIPO_ACCESORIO.equals(tipo);

        cbPlataformaVideojuego.setDisable(!videojuego);
        cbClasificacionVideojuego.setDisable(!videojuego);
        txtAlmacenamientoConsola.setDisable(!consola);
        cbTipoPeriférico.setDisable(!accesorio);
        cbCondicion.setDisable(!(consola || accesorio));

        if (!videojuego) {
            cbPlataformaVideojuego.setValue(null);
            cbClasificacionVideojuego.setValue(null);
        }
        if (!consola) {
            txtAlmacenamientoConsola.clear();
        }
        if (!accesorio) {
            cbTipoPeriférico.setValue(null);
        }
        if (!(consola || accesorio)) {
            cbCondicion.setValue(null);
        }
    }

    /** Devuelve el valor elegido en el ComboBox o lanza un error si no se eligió nada. */
    private String requerido(ComboBox<String> combo, String campo) {
        String valor = combo.getValue();
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Debes elegir " + campo + ".");
        }
        return valor;
    }

    /** Busca un proveedor por RUT; devuelve null si no existe. */
    private Proveedor buscarProveedor(String rut) throws SQLException {
        for (Proveedor p : daoProveedor.obtenerTodos()) {
            if (p.getRut().equalsIgnoreCase(rut)) {
                return p;
            }
        }
        return null;
    }

    private void cerrarVentana() {
        btnAgregarProducto.getScene().getWindow().hide();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
package demo.sistemainventario.controller;

import demo.sistemainventario.Dao.DaoProducto;
import demo.sistemainventario.Dao.DaoProveedor;
import demo.sistemainventario.model.Producto;
import demo.sistemainventario.model.Proveedor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.math.BigDecimal;
import java.sql.SQLException;

public class ActualizarController {

    @FXML
    private Button btnActualizarProducto;

    @FXML
    private TextField txtEstadoProducto;

    @FXML
    private TextField txtPrecioProducto;

    @FXML
    private TextField txtProveedorProducto;   // aquí se escribe el RUT del proveedor

    @FXML
    private TextField txtStockProducto;

    private final DaoProducto daoProducto = new DaoProducto();
    private final DaoProveedor daoProveedor = new DaoProveedor();

    // Producto que se está editando (lo envía MainViewController al abrir esta vista)
    private Producto producto;

    /** Recibe el producto seleccionado y rellena los campos con sus datos actuales. */
    public void setProducto(Producto producto) {
        this.producto = producto;
        txtEstadoProducto.setText(producto.getEstado());
        txtPrecioProducto.setText(BigDecimal.valueOf(producto.getPrecio()).stripTrailingZeros().toPlainString());
        txtStockProducto.setText(String.valueOf(producto.getStock()));
        txtProveedorProducto.setText(producto.getProveedor().getRut());
    }

    @FXML
    void actualizarProducto(ActionEvent event) {
        if (producto == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "No hay ningún producto seleccionado para actualizar.");
            return;
        }

        // Se guardan los valores actuales por si algo falla y hay que dejarlo como estaba
        String estadoAnterior = producto.getEstado();
        double precioAnterior = producto.getPrecio();
        int stockAnterior = producto.getStock();
        Proveedor proveedorAnterior = producto.getProveedor();

        try {
            String estado = txtEstadoProducto.getText().trim();
            double precio = Double.parseDouble(txtPrecioProducto.getText().trim().replace(',', '.'));
            int stock = Integer.parseInt(txtStockProducto.getText().trim());
            String rut = txtProveedorProducto.getText().trim();

            Proveedor proveedor = buscarProveedor(rut);
            if (proveedor == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "No existe un proveedor con el RUT \"" + rut + "\".");
                return;
            }

            // Los setters de Producto validan cada dato y lanzan IllegalArgumentException si no es válido
            producto.setEstado(estado);
            producto.setPrecio(precio);
            producto.setStock(stock);
            producto.setProveedor(proveedor);

            daoProducto.actualizar(producto);

            mostrarAlerta(Alert.AlertType.INFORMATION, "Producto actualizado correctamente.");
            cerrarVentana();

        } catch (NumberFormatException e) {
            restaurar(estadoAnterior, precioAnterior, stockAnterior, proveedorAnterior);
            mostrarAlerta(Alert.AlertType.WARNING, "El precio y el stock deben ser números válidos (sin separador de miles).");
        } catch (IllegalArgumentException e) {
            restaurar(estadoAnterior, precioAnterior, stockAnterior, proveedorAnterior);
            mostrarAlerta(Alert.AlertType.WARNING, e.getMessage());
        } catch (SQLException e) {
            restaurar(estadoAnterior, precioAnterior, stockAnterior, proveedorAnterior);
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo actualizar el producto:\n" + e.getMessage());
        }
    }

    // ---------- Métodos auxiliares ----------

    /** Busca un proveedor por RUT; devuelve null si no existe. */
    private Proveedor buscarProveedor(String rut) throws SQLException {
        if (rut.equals(producto.getProveedor().getRut())) {
            return producto.getProveedor();
        }
        for (Proveedor p : daoProveedor.obtenerTodos()) {
            if (p.getRut().equalsIgnoreCase(rut)) {
                return p;
            }
        }
        return null;
    }

    /** Devuelve el producto a sus valores originales si la actualización falló. */
    private void restaurar(String estado, double precio, int stock, Proveedor proveedor) {
        producto.setEstado(estado);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setProveedor(proveedor);
    }

    private void cerrarVentana() {
        btnActualizarProducto.getScene().getWindow().hide();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
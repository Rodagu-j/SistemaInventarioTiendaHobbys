package demo.sistemainventario.Dao;

import demo.sistemainventario.Conexion.ConexionBD;
import demo.sistemainventario.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoProducto implements InterfazDao<Producto>{

    //Constantes para tipos
    final static int PRODUCTO_VIDEOJUEGO = 1;
    final static int PRODUCTO_CONSOLA = 2;
    final static int PRODUCTO_ACCESORIO = 3;

    @Override
    public List<Producto> obtenerTodos() throws SQLException {

        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT p.*, pr.razon_social, pr.telefono, pr.ciudad "
                + "FROM producto p "
                + "JOIN proveedor pr ON pr.rut = p.rut_proveedor "
                + "ORDER BY p.codigo ASC";

        try(Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){

                String codigo = rs.getString("codigo");
                int id_tipo = rs.getInt("id_tipo");
                String nombre_producto = rs.getString("nombre_producto");
                String marca = rs.getString("marca");
                int anno_lanzamiento = rs.getInt("anno_lanzamiento");
                int stock = rs.getInt("stock");
                double precio = rs.getDouble("precio");
                String estado = rs.getString("estado");

                Proveedor proveedor = new Proveedor(
                        rs.getString("rut_proveedor"),
                        rs.getString("razon_social"),
                        rs.getString("telefono"),
                        rs.getString("ciudad"));

                Producto producto;

                if(id_tipo == PRODUCTO_VIDEOJUEGO){
                    String plataforma = rs.getString("plataforma");
                    String clasificacion = rs.getString("clasificacion");
                    producto = new Videojuego(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,estado,proveedor,plataforma,clasificacion);

                }
                else if (id_tipo == PRODUCTO_CONSOLA){
                    int almacenamiento = rs.getInt("almacenamiento");
                    String condicion = rs.getString("condicion");
                    producto = new Consola(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,estado,proveedor,almacenamiento,condicion);
                }
                else if(id_tipo == PRODUCTO_ACCESORIO){
                    String condicion = rs.getString("condicion");
                    String tipo_periferico = rs.getString("tipo_periferico");
                    producto = new Accesorio(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,estado,proveedor,tipo_periferico,condicion);
                }else {
                    throw new SQLException("\"Tipo de producto desconocido: \" + id_tipo");
                }

                producto.setEstado(estado);
                productos.add(producto);

            }
        }

        return productos;
    }

    @Override
    public void insertar(Producto producto) throws SQLException {
        // Parámetros 1 a 13: datos del producto. Parámetro 14: el código.
        String sql = "INSERT INTO producto (nombre_producto, marca, anno_lanzamiento, stock, precio, "
                + "estado, rut_proveedor, id_tipo, plataforma, clasificacion, almacenamiento, "
                + "condicion, tipo_periferico, codigo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            cargarDatos(ps, producto);

            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No se pudo registrar el producto");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new SQLException("Ya existe un producto con el código " + producto.getCodigo()
                    + " o el proveedor indicado no existe", e);
        }
    }

    @Override
    public void actualizar(Producto producto) throws SQLException {
        // Los mismos 13 parámetros que el INSERT; el código (14) solo va en el WHERE
        String sql = "UPDATE producto SET nombre_producto = ?, marca = ?, anno_lanzamiento = ?, "
                + "stock = ?, precio = ?, estado = ?, rut_proveedor = ?, id_tipo = ?, "
                + "plataforma = ?, clasificacion = ?, almacenamiento = ?, condicion = ?, "
                + "tipo_periferico = ? WHERE codigo = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            cargarDatos(ps, producto);

            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No existe un producto con el código " + producto.getCodigo());
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new SQLException("El proveedor indicado no existe", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM producto WHERE codigo = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No existe un producto con el código " + codigo);
            }
        }
    }

    private void cargarDatos(PreparedStatement ps, Producto producto) throws SQLException {

        int idTipo;
        String plataforma = null;
        String clasificacion = null;
        Integer almacenamiento = null;
        String condicion = null;
        String tipoPeriferico = null;

        if (producto instanceof Videojuego v) {
            idTipo = PRODUCTO_VIDEOJUEGO;
            plataforma = v.getPlataforma();
            clasificacion = v.getClasificacion();
        } else if (producto instanceof Consola c) {
            idTipo = PRODUCTO_CONSOLA;
            almacenamiento = c.getAlmacenamiento();
            condicion = c.getCondicion();
        } else if (producto instanceof Accesorio a) {
            idTipo = PRODUCTO_ACCESORIO;
            tipoPeriferico = a.getTipoPeriferico();
            condicion = a.getCondicion();
        } else {
            throw new SQLException("Tipo de producto no soportado");
        }

        ps.setString(1, producto.getNombreProducto());
        ps.setString(2, producto.getMarca());
        ps.setInt(3, producto.getAnnoLanzamiento());
        ps.setInt(4, producto.getStock());
        ps.setDouble(5, producto.getPrecio());
        ps.setString(6, producto.getEstado());
        ps.setString(7, producto.getProveedor().getRut());
        ps.setInt(8, idTipo);
        ps.setString(9, plataforma);
        ps.setString(10, clasificacion);
        if (almacenamiento == null) {
            ps.setNull(11, Types.INTEGER);
        } else {
            ps.setInt(11, almacenamiento);
        }
        ps.setString(12, condicion);
        ps.setString(13, tipoPeriferico);
        ps.setString(14, producto.getCodigo());
    }


}

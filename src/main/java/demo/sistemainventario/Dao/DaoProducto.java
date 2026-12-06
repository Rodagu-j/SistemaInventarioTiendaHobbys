package demo.sistemainventario.Dao;

import demo.sistemainventario.Conexion.ConexionBD;
import demo.sistemainventario.model.Accesorio;
import demo.sistemainventario.model.Consola;
import demo.sistemainventario.model.Producto;
import demo.sistemainventario.model.Videojuego;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
        String sql = "SELECT * FROM producto ORDER BY id ASC";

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
                String rut_proveedor = rs.getString("rut_proveedor");
                Producto producto;

                if(id_tipo == PRODUCTO_VIDEOJUEGO){
                    String plataforma = rs.getString("plataforma");
                    String clasificacion = rs.getString("clasificacion");
                    producto = new Videojuego(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,rut_proveedor,plataforma,clasificacion);

                }
                else if (id_tipo == PRODUCTO_CONSOLA){
                    int almacenamiento = rs.getInt("almacenamiento");
                    String condicion = rs.getString("condicion");
                    producto = new Consola(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,rut_proveedor,condicion,almacenamiento);
                }
                else if(id_tipo == PRODUCTO_ACCESORIO){
                    String condicion = rs.getString("condicion");
                    String tipo_periferico = rs.getString("tipo_periferico");
                    producto = new Accesorio(codigo,nombre_producto,marca,anno_lanzamiento,stock,precio,rut_proveedor,tipo_periferico,condicion);
                }else {
                    throw new SQLException("No se pudo encontrar el producto.");
                }

                productos.add(producto);

            }
        }

        return productos;
    }

    @Override
    public void insertar(Producto entidad) throws SQLException {

    }

    @Override
    public void actualizar(Producto entidad) throws SQLException {

    }

    @Override
    public void eliminar(int id) throws SQLException {

    }
}

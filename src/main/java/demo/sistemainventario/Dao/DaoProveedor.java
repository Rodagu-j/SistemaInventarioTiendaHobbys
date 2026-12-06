package demo.sistemainventario.Dao;

import demo.sistemainventario.Conexion.ConexionBD;
import demo.sistemainventario.model.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoProveedor implements InterfazDao<Proveedor> {

    @Override
    public List<Proveedor> obtenerTodos() throws SQLException {
        List<Proveedor> proveedores = new ArrayList<>();
        String sql = "SELECT * FROM proveedor ORDER BY rut ASC";

        try(Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()) {

                String rut = rs.getString("rut");
                String razon_social = rs.getString("razon_social");
                String telefono = rs.getString("telefono");
                String ciudad = rs.getString("ciudad");

                Proveedor proveedor = new Proveedor(rut, razon_social, telefono, ciudad);
                proveedores.add(proveedor);
            }
        }
        return proveedores;
    }

    @Override
    public void insertar(Proveedor proveedor) throws SQLException {

        String sql = "INSERT INTO proveedor(rut, razon_social, telefono, ciudad) " +
                "VALUES (?,?,?,?)";

        try(Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1,proveedor.getRut());
            ps.setString(2,proveedor.getRazonSocial());
            ps.setString(3,proveedor.getTelefono());
            ps.setString(4,proveedor.getCiudad());

            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No se pudo registrar el proveedor");
            }
        }
    }

    @Override
    public void actualizar(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE proveedor SET razon_social = ?, telefono = ?, ciudad = ? WHERE rut = ?";

        try(Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1,proveedor.getRazonSocial());
            ps.setString(2,proveedor.getTelefono());
            ps.setString(3,proveedor.getCiudad());

            ps.setString(4,proveedor.getRut());

            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No existe un proveedor con el RUT" + proveedor.getRut());
            }
        }

    }

    @Override
    public void eliminar(String rut) throws SQLException {
        String sql = "DELETE FROM proveedor WHERE rut = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, rut);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("No existe un proveedor con el RUT " + rut);
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new SQLException("No se puede eliminar: el proveedor tiene productos asociados", e);
        }
    }
}

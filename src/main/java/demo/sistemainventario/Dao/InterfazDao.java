package demo.sistemainventario.Dao;

import java.sql.SQLException;
import java.util.List;

public interface InterfazDao<Entidad> {

    List<Entidad> obtenerTodos() throws SQLException;
    void insertar(Entidad entidad) throws SQLException;
    void actualizar(Entidad entidad) throws SQLException;
    void eliminar(String string) throws SQLException;
}

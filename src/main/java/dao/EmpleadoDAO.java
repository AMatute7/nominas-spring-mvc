package dao;

import modelo.DatosNoCorrectosException;
import modelo.Empleado;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * DAO de la tabla empleados: contiene todas las consultas SQL sobre empleados.
 */
@Repository
public class EmpleadoDAO {

    private final DataSource dataSource;

    public EmpleadoDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /** Inserta un nuevo empleado. */
    public void insertar(Empleado empleado) throws SQLException {
        String sql = """
                INSERT INTO empleados (dni, nombre, sexo, categoria, anyos)
                VALUES (?, ?, ?, ?, ?)""";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleado.getDni());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, String.valueOf(empleado.getSexo()));
            ps.setInt(4, empleado.getCategoria());
            ps.setInt(5, empleado.getAnyos());
            ps.executeUpdate();
        }
    }

    /** Obtiene todos los empleados ordenados por nombre. */
    public ArrayList<Empleado> obtenerTodos() throws SQLException, DatosNoCorrectosException {
        ArrayList<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT dni, nombre, sexo, categoria, anyos FROM empleados ORDER BY nombre";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empleados.add(mapear(rs));
            }
        }
        return empleados;
    }

    /** Busca un empleado por su DNI exacto; devuelve null si no existe. */
    public Empleado buscarPorDni(String dni) throws SQLException, DatosNoCorrectosException {
        String sql = "SELECT dni, nombre, sexo, categoria, anyos FROM empleados WHERE dni = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    /** Actualiza un empleado existente; el DNI lo localiza y no se modifica. */
    public void actualizar(Empleado empleado) throws SQLException {
        String sql = "UPDATE empleados SET nombre = ?, sexo = ?, categoria = ?, anyos = ? WHERE dni = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleado.getNombre());
            ps.setString(2, String.valueOf(empleado.getSexo()));
            ps.setInt(3, empleado.getCategoria());
            ps.setInt(4, empleado.getAnyos());
            ps.setString(5, empleado.getDni());
            ps.executeUpdate();
        }
    }

    /** Elimina el empleado con el DNI indicado. */
    public void eliminar(String dni) throws SQLException {
        String sql = "DELETE FROM empleados WHERE dni = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            ps.executeUpdate();
        }
    }

    /** Busca empleados cuyo DNI contiene el texto indicado (LIKE). */
    public ArrayList<Empleado> buscarPorDniParcial(String texto) throws SQLException, DatosNoCorrectosException {
        ArrayList<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT dni, nombre, sexo, categoria, anyos FROM empleados WHERE dni LIKE ? ORDER BY nombre";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    empleados.add(mapear(rs));
                }
            }
        }
        return empleados;
    }

    /** Convierte la fila actual del ResultSet en un Empleado. */
    private Empleado mapear(ResultSet rs) throws SQLException, DatosNoCorrectosException {
        return new Empleado(
                rs.getString("nombre"),
                rs.getString("dni"),
                rs.getString("sexo").charAt(0),
                rs.getInt("categoria"),
                rs.getInt("anyos"));
    }
}

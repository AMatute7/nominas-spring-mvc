package dao;

import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * DAO de la tabla nominas: guarda y borra el sueldo de cada empleado.
 */
@Repository
public class NominaDAO {

    private final DataSource dataSource;

    public NominaDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /** Guarda el sueldo de un empleado; si ya tenía nómina, la actualiza. */
    public void guardarSueldo(String dni, int sueldo) throws SQLException {
        String sql = """
                INSERT INTO nominas (dni, sueldo) VALUES (?, ?)
                ON DUPLICATE KEY UPDATE sueldo = VALUES(sueldo)""";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            ps.setInt(2, sueldo);
            ps.executeUpdate();
        }
    }

    /** Elimina la nómina del DNI indicado (antes de borrar al empleado). */
    public void eliminar(String dni) throws SQLException {
        String sql = "DELETE FROM nominas WHERE dni = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            ps.executeUpdate();
        }
    }
}

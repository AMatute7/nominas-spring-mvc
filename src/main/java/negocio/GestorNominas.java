package negocio;

import dao.EmpleadoDAO;
import dao.NominaDAO;
import dto.EmpleadoNominaDTO;
import modelo.DatosNoCorrectosException;
import modelo.Empleado;
import modelo.Nomina;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Capa de negocio: coordina los DAO y el cálculo de nóminas.
 * Spring le inyecta los DAO por constructor.
 */
@Service
public class GestorNominas {

    private final EmpleadoDAO empleadoDAO;
    private final NominaDAO nominaDAO;

    public GestorNominas(EmpleadoDAO empleadoDAO, NominaDAO nominaDAO) {
        this.empleadoDAO = empleadoDAO;
        this.nominaDAO = nominaDAO;
    }

    /** Da de alta un empleado y guarda su sueldo calculado. */
    public void altaEmpleado(Empleado empleado) throws SQLException, DatosNoCorrectosException {
        if (empleadoDAO.buscarPorDni(empleado.getDni()) != null) {
            throw new IllegalArgumentException("Ya existe un empleado con el DNI " + empleado.getDni() + ".");
        }
        empleadoDAO.insertar(empleado);
        nominaDAO.guardarSueldo(empleado.getDni(), Nomina.sueldo(empleado));
    }

    /** Lista todos los empleados con su sueldo. */
    public List<EmpleadoNominaDTO> listarEmpleados() throws SQLException, DatosNoCorrectosException {
        List<EmpleadoNominaDTO> lista = new ArrayList<>();
        for (Empleado e : empleadoDAO.obtenerTodos()) {
            lista.add(aDTO(e));
        }
        return lista;
    }

    /** Consulta un empleado y su sueldo por DNI exacto; null si no existe. */
    public EmpleadoNominaDTO consultarPorDni(String dni) throws SQLException, DatosNoCorrectosException {
        Empleado e = empleadoDAO.buscarPorDni(dni);
        return (e == null) ? null : aDTO(e);
    }

    /** Actualiza un empleado y recalcula su sueldo. */
    public void modificarEmpleado(Empleado empleado) throws SQLException, DatosNoCorrectosException {
        if (empleadoDAO.buscarPorDni(empleado.getDni()) == null) {
            throw new IllegalArgumentException("No existe ningún empleado con el DNI " + empleado.getDni() + ".");
        }
        empleadoDAO.actualizar(empleado);
        nominaDAO.guardarSueldo(empleado.getDni(), Nomina.sueldo(empleado));
    }

    /** Da de baja a un empleado: borra primero su nómina y luego el empleado. */
    public void bajaEmpleado(String dni) throws SQLException, DatosNoCorrectosException {
        if (empleadoDAO.buscarPorDni(dni) == null) {
            throw new IllegalArgumentException("No existe ningún empleado con el DNI " + dni + ".");
        }
        nominaDAO.eliminar(dni);
        empleadoDAO.eliminar(dni);
    }

    /** Busca empleados por DNI (parcial); si el texto es null o vacío devuelve todos. */
    public List<EmpleadoNominaDTO> buscarEmpleados(String textoDni) throws SQLException, DatosNoCorrectosException {
        if (textoDni == null || textoDni.isBlank()) {
            return listarEmpleados();
        }
        List<EmpleadoNominaDTO> lista = new ArrayList<>();
        for (Empleado e : empleadoDAO.buscarPorDniParcial(textoDni.trim().toUpperCase())) {
            lista.add(aDTO(e));
        }
        return lista;
    }

    /** Convierte un Empleado en un DTO calculando su sueldo. */
    private EmpleadoNominaDTO aDTO(Empleado e) {
        return new EmpleadoNominaDTO(e.getNombre(), e.getDni(), e.getSexo(),
                e.getCategoria(), e.getAnyos(), Nomina.sueldo(e));
    }
}

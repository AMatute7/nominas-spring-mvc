package controlador;

import dto.EmpleadoNominaDTO;
import modelo.DatosNoCorrectosException;
import modelo.Empleado;
import negocio.GestorNominas;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de Spring MVC: sustituye al FrontController y a los 8 comandos.
 * Cada método atiende una URL y devuelve el nombre de la vista (o "redirect:").
 */
@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private static final String MSG_DATOS =
            "Datos no correctos: rellena todos los campos, la categoría debe estar entre 1 y 10 y los años no pueden ser negativos.";

    private final GestorNominas gestor;

    public EmpleadoController(GestorNominas gestor) {
        this.gestor = gestor;
    }

    /** Listado de empleados; si llega "dni" filtra por búsqueda parcial. */
    @GetMapping
    public String listar(@RequestParam(name = "dni", required = false) String dni, Model model) throws Exception {
        model.addAttribute("empleados", gestor.buscarEmpleados(dni));
        return "listar";
    }

    /** Formulario vacío de alta. */
    @GetMapping("/nuevo")
    public String formAlta() {
        return "alta";
    }

    /** Alta de empleado. Si hay datos incorrectos o DNI repetido vuelve al formulario. */
    @PostMapping
    public String alta(@RequestParam(name = "nombre", defaultValue = "") String nombre,
                       @RequestParam(name = "dni", defaultValue = "") String dni,
                       @RequestParam(name = "sexo", defaultValue = "") String sexo,
                       @RequestParam(name = "categoria", defaultValue = "") String categoria,
                       @RequestParam(name = "anyos", defaultValue = "") String anyos,
                       Model model) throws Exception {
        try {
            Empleado empleado = crearEmpleado(nombre, dni, sexo, categoria, anyos);
            gestor.altaEmpleado(empleado);
            // Post/Redirect/Get: evita reenviar el formulario al recargar
            return "redirect:/empleados";

        } catch (DatosNoCorrectosException | NumberFormatException e) {
            model.addAttribute("error", MSG_DATOS);
            return "alta";
        } catch (IllegalArgumentException e) {
            // DNI repetido (lo lanza GestorNominas)
            model.addAttribute("error", e.getMessage());
            return "alta";
        }
    }

    /** Consulta del sueldo de un empleado por DNI exacto. */
    @GetMapping("/consulta")
    public String consulta(@RequestParam(name = "dni", required = false) String dni, Model model) throws Exception {
        if (dni != null && !dni.isBlank()) {
            EmpleadoNominaDTO resultado = gestor.consultarPorDni(dni.trim().toUpperCase());
            if (resultado == null) {
                model.addAttribute("error", "No existe ningún empleado con ese DNI.");
            } else {
                model.addAttribute("resultado", resultado);
            }
        }
        return "consulta";
    }

    /** Formulario de modificación con los datos actuales del empleado. */
    @GetMapping("/{dni}/modificar")
    public String formModificar(@PathVariable("dni") String dni, Model model) throws Exception {
        EmpleadoNominaDTO empleado = gestor.consultarPorDni(dni.trim().toUpperCase());
        if (empleado == null) {
            model.addAttribute("error", "No existe ningún empleado con ese DNI.");
            return "error";
        }
        model.addAttribute("empleado", empleado);
        return "modificar";
    }

    /** Guarda los cambios de un empleado. */
    @PostMapping("/{dni}/modificar")
    public String modificar(@PathVariable("dni") String dni,
                            @RequestParam(name = "nombre", defaultValue = "") String nombre,
                            @RequestParam(name = "sexo", defaultValue = "") String sexo,
                            @RequestParam(name = "categoria", defaultValue = "") String categoria,
                            @RequestParam(name = "anyos", defaultValue = "") String anyos,
                            Model model) throws Exception {
        try {
            Empleado empleado = crearEmpleado(nombre, dni, sexo, categoria, anyos);
            gestor.modificarEmpleado(empleado);
            return "redirect:/empleados";

        } catch (DatosNoCorrectosException | NumberFormatException e) {
            model.addAttribute("error", MSG_DATOS);
            // Se vuelve a mostrar el formulario con lo que había en la BD como respaldo
            model.addAttribute("empleado", gestor.consultarPorDni(dni.trim().toUpperCase()));
            return "modificar";
        }
        // Si el empleado no existe, GestorNominas lanza IllegalArgumentException
        // y lo recoge GestorErrores (@ControllerAdvice).
    }

    /** Baja de un empleado. */
    @PostMapping("/{dni}/baja")
    public String baja(@PathVariable("dni") String dni) throws Exception {
        gestor.bajaEmpleado(dni.trim().toUpperCase());
        return "redirect:/empleados";
    }

    /** Construye y valida un Empleado a partir de los parámetros del formulario. */
    private Empleado crearEmpleado(String nombre, String dni, String sexo, String categoria, String anyos)
            throws DatosNoCorrectosException {
        nombre = nombre.trim();
        dni = dni.trim().toUpperCase();
        sexo = sexo.trim();
        if (nombre.isEmpty() || dni.isEmpty() || sexo.isEmpty()) {
            throw new DatosNoCorrectosException();
        }
        return new Empleado(nombre, dni, sexo.charAt(0),
                Integer.parseInt(categoria.trim()), Integer.parseInt(anyos.trim()));
    }
}
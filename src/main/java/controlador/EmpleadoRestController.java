package controlador;

import dto.EmpleadoNominaDTO;
import dto.EmpleadoRequest;
import modelo.DatosNoCorrectosException;
import modelo.Empleado;
import negocio.GestorNominas;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;

/** API REST de empleados. Todas las respuestas de datos se serializan como JSON. */
@RestController
@RequestMapping(value = "/api/empleados", produces = "application/json")
public class EmpleadoRestController {

    private final GestorNominas gestor;

    public EmpleadoRestController(GestorNominas gestor) {
        this.gestor = gestor;
    }

    /** GET /api/empleados y GET /api/empleados?dni=texto */
    @GetMapping
    public List<EmpleadoNominaDTO> listar(@RequestParam(required = false) String dni)
            throws SQLException, DatosNoCorrectosException {
        return gestor.buscarEmpleados(dni);
    }

    /** GET /api/empleados/{dni}; 404 si no existe. */
    @GetMapping("/{dni}")
    public ResponseEntity<EmpleadoNominaDTO> obtener(@PathVariable String dni)
            throws SQLException, DatosNoCorrectosException {
        EmpleadoNominaDTO dto = gestor.consultarPorDni(normalizarDni(dni));
        return dto == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(dto);
    }

    /** POST /api/empleados; devuelve 201 y la URI del nuevo recurso. */
    @PostMapping(consumes = "application/json")
    public ResponseEntity<EmpleadoNominaDTO> crear(@RequestBody EmpleadoRequest request)
            throws SQLException, DatosNoCorrectosException {
        Empleado empleado = convertir(request, true);
        gestor.altaEmpleado(empleado);
        EmpleadoNominaDTO creado = gestor.consultarPorDni(empleado.getDni());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{dni}").buildAndExpand(empleado.getDni()).toUri();
        return ResponseEntity.created(location).body(creado);
    }

    /** PUT /api/empleados/{dni}; actualiza datos y recalcula la nomina. */
    @PutMapping(value = "/{dni}", consumes = "application/json")
    public ResponseEntity<EmpleadoNominaDTO> modificar(@PathVariable String dni,
                                                        @RequestBody EmpleadoRequest request)
            throws SQLException, DatosNoCorrectosException {
        String dniNormalizado = normalizarDni(dni);
        if (request.dni() != null && !request.dni().isBlank()
                && !dniNormalizado.equals(normalizarDni(request.dni()))) {
            throw new IllegalArgumentException("El DNI del cuerpo debe coincidir con el DNI de la URL.");
        }
        Empleado empleado = convertir(new EmpleadoRequest(request.nombre(), dniNormalizado,
                request.sexo(), request.categoria(), request.anyos()), false);
        gestor.modificarEmpleado(empleado);
        return ResponseEntity.ok(gestor.consultarPorDni(dniNormalizado));
    }

    /** DELETE /api/empleados/{dni}; 204 si se elimina correctamente. */
    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> eliminar(@PathVariable String dni)
            throws SQLException, DatosNoCorrectosException {
        gestor.bajaEmpleado(normalizarDni(dni));
        return ResponseEntity.noContent().build();
    }

    private Empleado convertir(EmpleadoRequest request, boolean exigirDni)
            throws DatosNoCorrectosException {
        if (request == null || request.nombre() == null || request.nombre().isBlank()
                || request.sexo() == null || request.sexo().isBlank()
                || request.categoria() == null || request.anyos() == null
                || (exigirDni && (request.dni() == null || request.dni().isBlank()))) {
            throw new IllegalArgumentException("Faltan campos obligatorios: nombre, DNI, sexo, categoria y anyos.");
        }
        String sexo = request.sexo().trim().toUpperCase();
        if (!sexo.equals("M") && !sexo.equals("F")) {
            throw new IllegalArgumentException("El sexo debe ser M o F.");
        }
        String dni = exigirDni ? normalizarDni(request.dni()) : request.dni();
        return new Empleado(request.nombre().trim(), dni, sexo.charAt(0),
                request.categoria(), request.anyos());
    }

    private String normalizarDni(String dni) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI es obligatorio.");
        }
        return dni.trim().toUpperCase();
    }
}

package controlador;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/** Respuestas de error JSON para la API; no afecta a las vistas MVC. */
@RestControllerAdvice(assignableTypes = EmpleadoRestController.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ErroresRest {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> datosInvalidos(IllegalArgumentException ex) {
        String message = ex.getMessage() == null ? "Solicitud no valida." : ex.getMessage();
        if (message.startsWith("No existe ningun empleado") || message.startsWith("No existe ningún empleado")) {
            return respuesta(HttpStatus.NOT_FOUND, message);
        }
        if (message.startsWith("Ya existe un empleado")) {
            return respuesta(HttpStatus.CONFLICT, message);
        }
        return respuesta(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<Map<String, Object>> errorBaseDatos(SQLException ex) {
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR,
                "No se pudo completar la operacion con la base de datos.");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> errorGeneral(Exception ex) {
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR, "Se ha producido un error interno.");
    }

    private ResponseEntity<Map<String, Object>> respuesta(HttpStatus status, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message == null ? "Solicitud no valida." : message);
        return ResponseEntity.status(status).body(body);
    }
}

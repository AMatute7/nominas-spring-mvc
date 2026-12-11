package controlador;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/** Manejo centralizado de errores de las vistas MVC. La API REST usa ErroresRest. */
@ControllerAdvice(assignableTypes = EmpleadoController.class)
public class GestorErrores {

    @ExceptionHandler(IllegalArgumentException.class)
    public String negocio(IllegalArgumentException e, Model model) {
        model.addAttribute("error", e.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String general(Exception e, Model model) {
        model.addAttribute("error", "Se ha producido un error inesperado. Comprueba la conexion con la base de datos.");
        return "error";
    }
}

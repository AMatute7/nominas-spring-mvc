package modelo;

/**
 * Excepción que se lanza cuando los datos de un empleado no son válidos
 * (campos vacíos, categoría fuera de 1-10 o años negativos).
 */
public class DatosNoCorrectosException extends Exception {

    public DatosNoCorrectosException() {
        super("Datos no correctos");
    }
}
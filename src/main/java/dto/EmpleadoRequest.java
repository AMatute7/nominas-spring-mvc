package dto;

/** Datos de entrada para crear o modificar un empleado mediante la API REST. */
public record EmpleadoRequest(String nombre, String dni, String sexo, Integer categoria, Integer anyos) {
}

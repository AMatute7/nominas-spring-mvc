package dto;

/**
 * DTO (Data Transfer Object): datos de un empleado junto con su sueldo,
 * listos para mostrarse en las vistas JSP. Es inmutable.
 */
public class EmpleadoNominaDTO {

    private final String nombre;
    private final String dni;
    private final char sexo;
    private final int categoria;
    private final int anyos;
    private final int sueldo;

    public EmpleadoNominaDTO(String nombre, String dni, char sexo, int categoria, int anyos, int sueldo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
        this.categoria = categoria;
        this.anyos = anyos;
        this.sueldo = sueldo;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public char getSexo() { return sexo; }
    public int getCategoria() { return categoria; }
    public int getAnyos() { return anyos; }
    public int getSueldo() { return sueldo; }
}
package modelo;

/**
 * Clase base con los datos comunes de una persona: nombre, DNI y sexo.
 */
public class Persona {
    protected String nombre, dni;
    protected char sexo;

    /**
     * @param nombre nombre de la persona
     * @param dni DNI de la persona
     * @param sexo 'M' o 'F'
     */
    protected Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public String getNombre() { return nombre; }

    public String getDni() { return dni; }

    public char getSexo() { return sexo; }
}

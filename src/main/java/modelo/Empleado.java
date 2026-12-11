package modelo;

/**
 * Empleado de la empresa: es una {@link Persona} con categoría (1-10) y años trabajados.
 */
public class Empleado extends Persona {

    /** Propiedades de empleado (usando
     * también las de persona con el extends) */

    private int categoria;
    private int anyos;

    /**
     * Constructor con los datos de persona más los propios.
     *
     * @param nombre nombre del empleado
     * @param dni DNI del empleado
     * @param sexo 'M' o 'F'
     * @param categoria categoría entre 1 y 10
     * @param anyos años trabajados (no negativos)
     * @throws DatosNoCorrectosException si la categoría o los años no son válidos
     */

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        if (categoria < 1 || categoria > 10 || anyos < 0) {
            throw new DatosNoCorrectosException();
        }
        this.categoria = categoria;
        this.anyos = anyos;
    }

    /**
     * Constructor que fija categoría 1 y 0 años trabajados.
     *
     * @param nombre nombre del empleado
     * @param sexo 'M' o 'F'
     * @param dni DNI del empleado
     * @throws DatosNoCorrectosException nunca en la práctica, ya que los valores fijados son válidos
     */

    public Empleado(String nombre, char sexo, String dni) throws DatosNoCorrectosException {
        this(nombre, dni, sexo, 1, 0);
    }

    /**
     * Cambia la categoría del empleado.
     *
     * @param nuevaCategoria nueva categoría entre 1 y 10
     * @throws DatosNoCorrectosException si está fuera de ese rango
     */
    public void setCategoria(int nuevaCategoria) throws DatosNoCorrectosException {
        if (nuevaCategoria < 1 || nuevaCategoria > 10) {
            throw new DatosNoCorrectosException();
        }
        this.categoria = nuevaCategoria;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getAnyos() {
        return anyos;
    }

    /** Suma un año trabajado al empleado. */
    public void incrAnyo() {
        anyos++;
    }

    /** Muestra por consola los datos del empleado. */
    public void imprime() {
        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("Sexo: " + sexo);
        System.out.println("Categoría: " + categoria);
        System.out.println("Años trabajados: " + anyos);
    }
}
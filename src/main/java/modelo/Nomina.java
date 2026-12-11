package modelo;

/**
 * Calcula el sueldo de un empleado según su categoría y sus años trabajados.
 */
public class Nomina {

    /** Sueldo base de cada categoría (posición 0 = categoría 1). */

    private static final int SUELDO_BASE[] = {50000, 70000, 90000, 110000, 130000, 150000, 170000, 190000, 210000, 230000};

    /**
     * Calcula el sueldo: sueldo base de la categoría más 5000 por cada año trabajado.
     *
     * @param e empleado del que se calcula el sueldo
     * @return sueldo del empleado
     */

    public static int sueldo (Empleado e) {
        int sueldoBase = SUELDO_BASE[e.getCategoria() - 1];
        return sueldoBase + 5000 * e.getAnyos();
    }
}
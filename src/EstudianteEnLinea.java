/**
 * Clase Derivada: EstudianteEnLinea
 * Descripción: Hereda de la clase base Estudiante usando 'extends'.
 *              Agrega atributos y métodos exclusivos de la modalidad en línea.
 * Actividad Formativa 3 — Herencia
 */
public class EstudianteEnLinea extends Estudiante {

    // ── Atributos exclusivos de esta subclase ──
    private String plataforma;           // Ej: Moodle, Canvas
    private int    actividadesEntregadas;
    private int    actividadesTotales;

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────

    /**
     * Constructor de EstudianteEnLinea.
     * Usa super() para llamar al constructor de la clase base Estudiante.
     */
    public EstudianteEnLinea(int id, String nombre, String apellido,
                             double promedio, String carrera,
                             String plataforma, int entregadas, int totales) {
        // Llamada al constructor de la clase base
        super(id, nombre, apellido, promedio, carrera);
        this.plataforma            = plataforma;
        this.actividadesEntregadas = entregadas;
        this.actividadesTotales    = totales;
    }

    // ── Getters exclusivos ──
    public String getPlataforma()            { return plataforma; }
    public int    getActividadesEntregadas() { return actividadesEntregadas; }
    public int    getActividadesTotales()    { return actividadesTotales; }

    /**
     * Método exclusivo: calcula el porcentaje de actividades entregadas.
     */
    public double calcularAvance() {
        if (actividadesTotales == 0) return 0;
        return (actividadesEntregadas * 100.0) / actividadesTotales;
    }

    /**
     * Sobrescritura del método mostrarInfo() de la clase base.
     * Usa @Override e invoca super.mostrarInfo() para reutilizar el código base.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el método de la clase base
        System.out.println("[Modalidad: En Línea]");
        System.out.println("Plataforma : " + plataforma);
        System.out.printf ("Avance     : %.1f%%  (%d/%d actividades)%n",
                           calcularAvance(), actividadesEntregadas, actividadesTotales);
        System.out.println("================================");
    }
}

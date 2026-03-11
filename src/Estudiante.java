/**
 * Clase: Estudiante
 * Descripción: Representa a un estudiante con sus atributos y comportamientos básicos.
 * Actividad Formativa 2 — Programación Orientada a Objetos
 *
 * Atributos:
 *   - id        : Identificador único del estudiante
 *   - nombre    : Nombre del estudiante
 *   - apellido  : Apellido del estudiante
 *   - promedio  : Promedio académico (escala 0.0 - 10.0)
 *   - carrera   : Carrera que cursa el estudiante
 */
public class Estudiante {

    // ── Atributos privados (encapsulamiento) ──
    private int    id;
    private String nombre;
    private String apellido;
    private double promedio;
    private String carrera;

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────

    /**
     * Constructor parametrizado.
     * Inicializa todos los atributos del estudiante al momento de crear el objeto.
     *
     * @param id        Identificador único
     * @param nombre    Nombre del estudiante
     * @param apellido  Apellido del estudiante
     * @param promedio  Promedio académico
     * @param carrera   Carrera que cursa
     */
    public Estudiante(int id, String nombre, String apellido,
                      double promedio, String carrera) {
        this.id       = id;
        this.nombre   = nombre;
        this.apellido = apellido;
        this.promedio = promedio;
        this.carrera  = carrera;
    }

    // ────────────────────────────────────────
    //  GETTERS — acceso controlado a atributos
    // ────────────────────────────────────────

    /** @return Identificador del estudiante */
    public int    getId()       { return id; }

    /** @return Nombre del estudiante */
    public String getNombre()   { return nombre; }

    /** @return Apellido del estudiante */
    public String getApellido() { return apellido; }

    /** @return Promedio académico */
    public double getPromedio() { return promedio; }

    /** @return Carrera del estudiante */
    public String getCarrera()  { return carrera; }

    // ────────────────────────────────────────
    //  SETTERS — modificación controlada
    // ────────────────────────────────────────

    /** @param promedio Nuevo promedio académico */
    public void setPromedio(double promedio) { this.promedio = promedio; }

    /** @param carrera Nueva carrera */
    public void setCarrera(String carrera)   { this.carrera  = carrera; }

    // ────────────────────────────────────────
    //  MÉTODOS DE COMPORTAMIENTO
    // ────────────────────────────────────────

    /**
     * Determina si el estudiante está aprobado.
     * Se considera aprobado si su promedio es mayor o igual a 6.0.
     *
     * @return true si está aprobado, false en caso contrario
     */
    public boolean estaAprobado() {
        return this.promedio >= 6.0;
    }

    /**
     * Muestra en consola la información completa del estudiante.
     * Incluye ID, nombre, carrera, promedio y estado académico.
     */
    public void mostrarInfo() {
        System.out.println("================================");
        System.out.println("ID      : " + id);
        System.out.println("Nombre  : " + nombre + " " + apellido);
        System.out.println("Carrera : " + carrera);
        System.out.printf ("Promedio: %.2f%n", promedio);
        System.out.println("Estado  : " + (estaAprobado() ? "Aprobado" : "Reprobado"));
        System.out.println("================================");
    }
}

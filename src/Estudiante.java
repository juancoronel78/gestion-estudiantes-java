/**
 * Clase Base: Estudiante
 * Descripción: Define los atributos y métodos comunes a todos los tipos de estudiante.
 *              Los atributos se cambian a 'protected' para que las subclases
 *              puedan acceder a ellos directamente mediante herencia.
 * Actividad Formativa 3 — Herencia
 */
public class Estudiante {

    // ── Atributos protected (accesibles por las subclases) ──
    protected int    id;
    protected String nombre;
    protected String apellido;
    protected double promedio;
    protected String carrera;

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────

    /**
     * Constructor parametrizado de la clase base.
     * Es llamado desde las subclases usando super().
     */
    public Estudiante(int id, String nombre, String apellido,
                      double promedio, String carrera) {
        this.id       = id;
        this.nombre   = nombre;
        this.apellido = apellido;
        this.promedio = promedio;
        this.carrera  = carrera;
    }

    // ── Getters ──
    public int    getId()       { return id; }
    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }
    public double getPromedio() { return promedio; }
    public String getCarrera()  { return carrera; }

    // ── Setters ──
    public void setPromedio(double promedio) { this.promedio = promedio; }
    public void setCarrera(String carrera)   { this.carrera  = carrera; }

    /**
     * Determina si el estudiante está aprobado (promedio >= 6.0).
     */
    public boolean estaAprobado() {
        return this.promedio >= 6.0;
    }

    /**
     * Método mostrarInfo() — puede ser sobrescrito por las subclases con @Override.
     */
    public void mostrarInfo() {
        System.out.println("================================");
        System.out.println("[Estudiante Base]");
        System.out.println("ID      : " + id);
        System.out.println("Nombre  : " + nombre + " " + apellido);
        System.out.println("Carrera : " + carrera);
        System.out.printf ("Promedio: %.2f%n", promedio);
        System.out.println("Estado  : " + (estaAprobado() ? "Aprobado" : "Reprobado"));
        System.out.println("================================");
    }
}

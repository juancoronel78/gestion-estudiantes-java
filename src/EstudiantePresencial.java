/**
 * Clase Derivada: EstudiantePresencial
 * Descripción: Hereda de la clase base Estudiante usando 'extends'.
 *              Agrega atributos y métodos exclusivos de la modalidad presencial.
 * Actividad Formativa 3 — Herencia
 */
public class EstudiantePresencial extends Estudiante {

    // ── Atributos exclusivos de esta subclase ──
    private String campus;
    private int    asistencia; // Porcentaje de asistencia (0-100)

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────

    /**
     * Constructor de EstudiantePresencial.
     * Usa super() para llamar al constructor de la clase base Estudiante.
     */
    public EstudiantePresencial(int id, String nombre, String apellido,
                                double promedio, String carrera,
                                String campus, int asistencia) {
        // Llamada al constructor de la clase base
        super(id, nombre, apellido, promedio, carrera);
        this.campus     = campus;
        this.asistencia = asistencia;
    }

    // ── Getters y Setters exclusivos ──
    public String getCampus()     { return campus; }
    public int    getAsistencia() { return asistencia; }
    public void   setAsistencia(int asistencia) { this.asistencia = asistencia; }

    /**
     * Método exclusivo: verifica si cumple el mínimo de asistencia (>= 80%).
     */
    public boolean cumpleAsistencia() {
        return this.asistencia >= 80;
    }

    /**
     * Sobrescritura del método mostrarInfo() de la clase base.
     * Usa @Override e invoca super.mostrarInfo() para reutilizar el código base.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el método de la clase base
        System.out.println("[Modalidad: Presencial]");
        System.out.println("Campus     : " + campus);
        System.out.println("Asistencia : " + asistencia + "%  ("
                + (cumpleAsistencia() ? "Suficiente" : "Insuficiente") + ")");
        System.out.println("================================");
    }
}

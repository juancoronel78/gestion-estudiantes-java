import java.util.ArrayList;
import java.util.List;

/**
 * Clase: GestionEstudiantes
 * Descripción: Administra una colección de objetos de tipo Estudiante.
 *              Permite agregar, buscar y mostrar estudiantes registrados.
 * Actividad Formativa 2 — Programación Orientada a Objetos
 */
public class GestionEstudiantes {

    // ── Atributo: lista interna de estudiantes ──
    private List<Estudiante> listaEstudiantes;

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────

    /**
     * Constructor sin parámetros.
     * Inicializa la lista vacía al crear el objeto GestionEstudiantes.
     */
    public GestionEstudiantes() {
        this.listaEstudiantes = new ArrayList<>();
    }

    // ────────────────────────────────────────
    //  MÉTODOS
    // ────────────────────────────────────────

    /**
     * Agrega un estudiante a la lista de registro.
     *
     * @param e Objeto de tipo Estudiante a agregar
     */
    public void agregarEstudiante(Estudiante e) {
        listaEstudiantes.add(e);
        System.out.println("✔ Estudiante agregado: " + e.getNombre() + " " + e.getApellido());
    }

    /**
     * Muestra en consola la información de todos los estudiantes registrados.
     * Si la lista está vacía, notifica al usuario.
     */
    public void mostrarTodos() {
        if (listaEstudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.println("\n=== LISTA COMPLETA DE ESTUDIANTES ===");
        for (Estudiante e : listaEstudiantes) {
            e.mostrarInfo();
        }
    }

    /**
     * Busca un estudiante en la lista por su ID.
     *
     * @param id Identificador a buscar
     * @return El objeto Estudiante si se encuentra, null en caso contrario
     */
    public Estudiante buscarPorId(int id) {
        for (Estudiante e : listaEstudiantes) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null; // No encontrado
    }

    /**
     * Devuelve el número total de estudiantes registrados.
     *
     * @return Cantidad de estudiantes en la lista
     */
    public int totalEstudiantes() {
        return listaEstudiantes.size();
    }
}

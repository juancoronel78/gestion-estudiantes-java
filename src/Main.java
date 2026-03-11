/**
 * Clase: Main
 * Descripción: Clase principal del programa.
 *              Instancia objetos de las clases Estudiante y GestionEstudiantes,
 *              y prueba el funcionamiento de sus métodos y constructores.
 * Actividad Formativa 2 — Programación Orientada a Objetos
 */
public class Main {

    public static void main(String[] args) {

        // ── Instanciación de GestionEstudiantes ──
        // Se crea el objeto gestor que administrará la colección de estudiantes
        GestionEstudiantes gestion = new GestionEstudiantes();

        // ── Instanciación de objetos Estudiante usando el constructor parametrizado ──
        Estudiante e1 = new Estudiante(1, "Ana",    "García",   8.5, "Ingeniería en Software");
        Estudiante e2 = new Estudiante(2, "Carlos", "López",    5.8, "Administración");
        Estudiante e3 = new Estudiante(3, "María",  "Martínez", 9.1, "Ingeniería en Software");

        // ── Uso del método agregarEstudiante ──
        System.out.println("=== REGISTRO DE ESTUDIANTES ===");
        gestion.agregarEstudiante(e1);
        gestion.agregarEstudiante(e2);
        gestion.agregarEstudiante(e3);

        // ── Uso del método mostrarTodos ──
        gestion.mostrarTodos();

        // ── Uso del método buscarPorId ──
        System.out.println("\nBuscando estudiante con ID 2...");
        Estudiante encontrado = gestion.buscarPorId(2);
        if (encontrado != null) {
            encontrado.mostrarInfo();
        } else {
            System.out.println("Estudiante no encontrado.");
        }

        // ── Uso del setter para actualizar promedio ──
        System.out.println("\nActualizando promedio de Carlos a 7.0...");
        e2.setPromedio(7.0);
        e2.mostrarInfo();

        // ── Uso del método totalEstudiantes ──
        System.out.println("Total de estudiantes registrados: " + gestion.totalEstudiantes());
    }
}

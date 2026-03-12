/**
 * Clase: Main — Programa Principal
 * Descripción: Demuestra el uso de herencia instanciando objetos
 *              de las subclases EstudiantePresencial y EstudianteEnLinea.
 *              También muestra polimorfismo usando referencias de tipo base.
 * Actividad Formativa 3 — Herencia
 */
public class Main {

    public static void main(String[] args) {

        // ── Instanciación de subclases (herencia) ──
        EstudiantePresencial ep1 = new EstudiantePresencial(
            1, "Ana", "Garcia", 8.5, "Ingenieria en Software",
            "Campus Norte", 92
        );
        EstudiantePresencial ep2 = new EstudiantePresencial(
            2, "Carlos", "Lopez", 5.8, "Administracion",
            "Campus Sur", 74
        );
        EstudianteEnLinea eo1 = new EstudianteEnLinea(
            3, "Maria", "Martinez", 9.1, "Ingenieria en Software",
            "Moodle", 18, 20
        );
        EstudianteEnLinea eo2 = new EstudianteEnLinea(
            4, "Luis", "Perez", 7.3, "Diseno Grafico",
            "Canvas", 10, 20
        );

        // ── Polimorfismo: arreglo de tipo base Estudiante ──
        // Puede almacenar objetos de cualquier subclase
        Estudiante[] todos = { ep1, ep2, eo1, eo2 };

        System.out.println("=== TODOS LOS ESTUDIANTES (polimorfismo) ===");
        for (Estudiante e : todos) {
            e.mostrarInfo(); // Llama al metodo sobrescrito de cada subclase
        }

        // ── Métodos exclusivos de EstudiantePresencial ──
        System.out.println("\n=== VERIFICACION DE ASISTENCIA ===");
        System.out.println(ep1.getNombre() + ": " +
            (ep1.cumpleAsistencia() ? "Asistencia OK" : "Asistencia insuficiente"));
        System.out.println(ep2.getNombre() + ": " +
            (ep2.cumpleAsistencia() ? "Asistencia OK" : "Asistencia insuficiente"));

        // ── Métodos exclusivos de EstudianteEnLinea ──
        System.out.println("\n=== AVANCE EN LINEA ===");
        System.out.printf("%s: %.1f%% de avance%n",
            eo1.getNombre(), eo1.calcularAvance());
        System.out.printf("%s: %.1f%% de avance%n",
            eo2.getNombre(), eo2.calcularAvance());
    }
}

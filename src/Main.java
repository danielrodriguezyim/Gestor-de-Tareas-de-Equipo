import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<Integer, Runnable> menu = new HashMap<>();
    private static boolean ejecutando = true;

    private static final GestorTareas gestor = new GestorTareas();

    public static void main(String[] args) {

        inicializarMenu();

        while (ejecutando) {
            try {
                mostrarMenu();
                int opcion = leerOpcion();
                ejecutarOpcion(opcion);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void inicializarMenu() {
        menu.put(1, Main::añadirTarea);
        menu.put(2, gestor::mostrarTareas);
        menu.put(3, () -> ejecutando = false);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Gestor de tareas ===");
        System.out.println("1. Añadir tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Salir");
        System.out.println("========================");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un número válido.");
        }
    }

    private static void ejecutarOpcion(int opcion) {
        Runnable accion = menu.get(opcion);

        if (accion == null) {
            throw new IllegalArgumentException("La opción seleccionada no existe.");
        }

        accion.run();
    }

    private static void añadirTarea() {
        System.out.print("Descripción de la tarea: ");
        String descripcion = scanner.nextLine();

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }

        gestor.añadirTarea(descripcion);
        System.out.println("Tarea añadida correctamente.");
    }
}

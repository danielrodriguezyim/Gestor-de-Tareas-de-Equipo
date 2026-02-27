import java.util.ArrayList;
import java.util.List;

public class GestorTareas {

    private final List<Tarea> tareas = new ArrayList<>();

    public void añadirTarea(String descripcion) {
        tareas.add(new Tarea(descripcion.trim()));
    }
}

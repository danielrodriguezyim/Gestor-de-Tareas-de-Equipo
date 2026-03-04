import java.util.ArrayList;
import java.util.List;

public class GestorTareas {

    private final List<Tarea> tareas = new ArrayList<>();

    public void añadirTarea(String descripcion) {
        tareas.add(new Tarea(descripcion.trim()));
    }

    public void mostrarTareas(){
        if (tareas.isEmpty()){
            System.out.println("No hay tareas registradas");
        } else {
            int contador = 1;
            for (Tarea tarea : tareas){
                System.out.println(contador + ". " + tarea.getDescripcion() + (tarea.isTerminada() ? "[COMPLETADA]" : " [PENDIENTE] " ));
                contador++;
            }
        }
    }
}

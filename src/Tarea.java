public class Tarea {
    private String descripcion;
    private boolean terminada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.terminada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isTerminada() {
        return terminada;
    }

    public void setTerminada(boolean terminada) {
        this.terminada = terminada;
    }

    @Override
    public String toString() {
        return "Tarea{" + "descripcion=" + descripcion + ", terminada=" + terminada + '}';
    }
}

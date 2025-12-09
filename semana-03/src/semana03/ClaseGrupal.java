package src.semana03;

public class ClaseGrupal {
    private String nombre;
    private int cupos;
    private int inscritos;

    public ClaseGrupal(String nombre) {
        this(nombre, 10);
    }

    public ClaseGrupal(String nombre, int cupos) {
        this.nombre = nombre;
        this.cupos = cupos;
        this.inscritos = 0;
    }

    public boolean inscribir() {
        if (inscritos < cupos) {
            inscritos++;
            return true;
        }
        return false;
    }

    public String obtenerInfo() {
        return nombre + " - Inscritos: " + inscritos + "/" + cupos;
    }
}


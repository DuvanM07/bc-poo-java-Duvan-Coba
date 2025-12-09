package src.semana05;

public class ClaseGrupal extends Actividad {

    private final int cupos;

    public ClaseGrupal(String nombre, int duracion, int cupos) {
        super(nombre, duracion);
        this.cupos = cupos;
    }

    @Override
    public String obtenerDescripcion() {
        return "Clase Grupal: " + nombre + " | Cupos: " + cupos + " | " + duracion + " min";
    }
}


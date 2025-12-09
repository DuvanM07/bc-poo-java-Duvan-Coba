package src.semana05;

public class Rutina extends Actividad {

    private final String nivel;

    public Rutina(String nombre, int duracion, String nivel) {
        super(nombre, duracion);
        this.nivel = nivel;
    }

    @Override
    public String obtenerDescripcion() {
        return "Rutina: " + nombre + " | Nivel: " + nivel + " | " + duracion + " min";
    }
}


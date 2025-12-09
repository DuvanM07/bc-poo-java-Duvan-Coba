package src.semana05;

public class Actividad {

    protected String nombre;
    protected int duracion; // minutos

    public Actividad(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public String obtenerDescripcion() {
        return "Actividad: " + nombre + " | Duración: " + duracion + " min";
    }
}


package src.semana03;

public class Rutina {
    private String nombre;
    private int duracion;
    private String nivel;

    public Rutina(String nombre) {
        this(nombre, 30, "Principiante");
    }

    public Rutina(String nombre, int duracion, String nivel) {
        this.nombre = nombre;
        setDuracion(duracion);
        this.nivel = nivel;
    }

    public void setDuracion(int duracion) {
        if (duracion >= 10) {
            this.duracion = duracion;
        } else {
            this.duracion = 10;
        }
    }

    public String obtenerInfo() {
        return nombre + " - Duración: " + duracion + " min - Nivel: " + nivel;
    }
}


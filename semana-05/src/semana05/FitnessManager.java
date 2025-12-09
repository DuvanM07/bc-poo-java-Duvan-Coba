package src.semana05;

import java.util.ArrayList;

public class FitnessManager {

    private final ArrayList<Actividad> actividades;

    public FitnessManager() {
        actividades = new ArrayList<>();
    }

    // Método polimórfico: acepta cualquier subclase de Actividad
    public void agregarActividad(Actividad actividad) {
        actividades.add(actividad);
    }

    // Sobrecarga: agregar actividad por parámetros
    public void agregarActividad(String nombre, int duracion) {
        actividades.add(new Actividad(nombre, duracion));
    }

    // Sobrecarga: agregar actividad completa
    public void agregarActividad(String nombre, int duracion, String nivel) {
        actividades.add(new Rutina(nombre, duracion, nivel));
    }

    public void mostrarActividades() {
        for (Actividad a : actividades) {
            System.out.println(a.obtenerDescripcion());
        }
    }
}


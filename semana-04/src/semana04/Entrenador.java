package src.semana04;

public class Entrenador extends Persona {

    private final String especialidad;

    public Entrenador(String nombre, int edad, String especialidad) {
        super(nombre, edad);
        this.especialidad = especialidad;
    }

    @Override
    public String obtenerInfo() {
        return super.obtenerInfo() + " - Especialidad: " + especialidad;
    }
}


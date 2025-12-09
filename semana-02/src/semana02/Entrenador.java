package src.semana02;
public class Entrenador {
    private String nombre;
    private String especialidad;
    private int experiencia;

    public Entrenador(String nombre, String especialidad, int experiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.experiencia = experiencia;
    }

    public String obtenerInfo() {
        return nombre + " - Especialidad: " + especialidad + " - " + experiencia + " años exp.";
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public int getExperiencia() { return experiencia; }
}

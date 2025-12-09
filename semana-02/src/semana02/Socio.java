package src.semana02;

public class Socio {
    private final String nombre;
    private final int edad;
    private final String tipoMembresia;
    private Entrenador entrenadorAsignado;

    public Socio(String nombre, int edad, String tipoMembresia) {
        this.nombre = nombre;
        this.edad = edad;
        this.tipoMembresia = tipoMembresia;
    }

    public String obtenerInfo() {
        String entrenador = (entrenadorAsignado != null) ?
                entrenadorAsignado.getNombre() : "Sin entrenador";
        return nombre + " - Membresía: " + tipoMembresia + " - Entrenador: " + entrenador;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getTipoMembresia() { return tipoMembresia; }
    public Entrenador getEntrenadorAsignado() { return entrenadorAsignado; }

    public void setEntrenadorAsignado(Entrenador e) { this.entrenadorAsignado = e; }
}

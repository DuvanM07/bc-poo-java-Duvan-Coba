package src.semana04;

public class Socio extends Persona {

    private final String tipoMembresia;

    public Socio(String nombre, int edad, String tipoMembresia) {
        super(nombre, edad);
        this.tipoMembresia = tipoMembresia;
    }

    @Override
    public String obtenerInfo() {
        return super.obtenerInfo() + " - Membresía: " + tipoMembresia;
    }
}


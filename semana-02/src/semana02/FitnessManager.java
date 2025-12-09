package src.semana02;
import java.util.ArrayList;

public class FitnessManager {

    private ArrayList<Socio> socios;
    private ArrayList<Entrenador> entrenadores;

    public FitnessManager() {
        socios = new ArrayList<>();
        entrenadores = new ArrayList<>();
    }

    public void agregarSocio(Socio s) { socios.add(s); }
    public void agregarEntrenador(Entrenador e) { entrenadores.add(e); }

    public void mostrarSocios() {
        for (Socio s : socios) {
            System.out.println(s.obtenerInfo());
        }
    }

    public void mostrarEntrenadores() {
        for (Entrenador e : entrenadores) {
            System.out.println(e.obtenerInfo());
        }
    }
}

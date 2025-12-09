package src.semana02;

public class Main {
    public static void main(String[] args) {

        Entrenador e1 = new Entrenador("Carlos Ruiz", "Crossfit", 5);
        Entrenador e2 = new Entrenador("Marta López", "Yoga", 8);

        Socio s1 = new Socio("Juan Pérez", 25, "Premium");
        Socio s2 = new Socio("María Gómez", 30, "Básica");

        s1.setEntrenadorAsignado(e1);

        FitnessManager gym = new FitnessManager();

        gym.agregarEntrenador(e1);
        gym.agregarEntrenador(e2);

        gym.agregarSocio(s1);
        gym.agregarSocio(s2);

        gym.mostrarEntrenadores();
        System.out.println("-------------------------");
        gym.mostrarSocios();

    }
}

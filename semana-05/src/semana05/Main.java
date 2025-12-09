package src.semana05;

public class Main {
    public static void main(String[] args) {

        FitnessManager manager = new FitnessManager();

        Actividad a1 = new Actividad("Estiramiento", 15);
        Rutina r1 = new Rutina("Cardio Extremo", 45, "Avanzado");
        ClaseGrupal c1 = new ClaseGrupal("Spinning", 50, 20);

        // Polimorfismo: todas se guardan como Actividad
        manager.agregarActividad(a1);
        manager.agregarActividad(r1);
        manager.agregarActividad(c1);

        // Sobrecarga
        manager.agregarActividad("Yoga Suave", 30);
        manager.agregarActividad("HIIT", 25, "Intenso");

        // Mostrar resultados
        manager.mostrarActividades();
    }
}


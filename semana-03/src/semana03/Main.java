package src.semana03;

public class Main {
    public static void main(String[] args) {

        Rutina r = new Rutina("Cardio Extremo", 45, "Intermedio");
        ClaseGrupal cg = new ClaseGrupal("Spinning", 12);

        System.out.println(r.obtenerInfo());
        cg.inscribir();
        cg.inscribir();
        System.out.println(cg.obtenerInfo());
    }
}

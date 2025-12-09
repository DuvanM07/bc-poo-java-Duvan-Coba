package src.semana04;

public class Main {
    public static void main(String[] args) {

        Persona[] personas = new Persona[3];

        personas[0] = new Persona("Alejandro", 40);
        personas[1] = new Socio("Jorge", 25, "Premium");
        personas[2] = new Entrenador("Laura", 35, "Pilates");

        for (Persona p : personas) {
            System.out.println(p.obtenerInfo());
        }
    }
}


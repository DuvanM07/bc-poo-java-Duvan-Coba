public class Main {
    public static void main(String[] args) {

        GymMembership m1 = new GymMembership("MEM-001", "Juan Pérez", "Mensual");
        GymMembership m2 = new GymMembership("MEM-002", "María López", "Trimestral");
        GymMembership m3 = new GymMembership("MEM-003", "Carlos Gómez", "Anual");
        GymMembership m4 = new GymMembership("MEM-004", "Laura Rodríguez", "Semestral");
        GymMembership m5 = new GymMembership("MEM-005", "Andrés Martínez", "Mensual");

        m1.showInfo();
        m2.showInfo();
        m3.showInfo();
        m4.showInfo();
        m5.showInfo();
    }
}

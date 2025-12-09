public class GymMembership {

    // Atributos
    String membershipNumber;
    String memberName;
    String planType;

    // Constructor
    public GymMembership(String membershipNumber, String memberName, String planType) {
        this.membershipNumber = membershipNumber;
        this.memberName = memberName;
        this.planType = planType;
    }

    // Metodo para montrar informacion
    public void showInfo() {
        System.out.println("Membresía #: " + membershipNumber);
        System.out.println("Socio: " + memberName);
        System.out.println("Plan: " + planType);
        System.out.println("----------------------------");
    }
}

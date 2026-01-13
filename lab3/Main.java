package Lab3;

public class Main {
    public static void main(String[] args) {

        ElectricStove stove1 = new ElectricStove("Bosch Serie 4", "Induction", 3.2, "Bosch", 4, true, "Silver");
        ElectricStove stove2 = new ElectricStove("Philips Cook", "Standard", 2.8, "Philips", 2, false, "White");

        stove1.showInfo();
        stove2.showInfo();

        stove1.comparePower(stove2);

        double energy = stove1.calculateEnergy(5);
        System.out.println(stove1.name + " consumes " + energy + " kWh in 5 hours of operation.");
    }
}

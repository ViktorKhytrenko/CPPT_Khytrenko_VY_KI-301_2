package Lab3;

public class ElectricStove extends Appliance implements EnergyCalculable {

    private int burners;
    private boolean hasOven;
    private String color;

    public ElectricStove(String name, String type, double power, String manufacturer,
                         int burners, boolean hasOven, String color) {
        super(name, type, power, manufacturer);
        this.burners = burners;
        this.hasOven = hasOven;
        this.color = color;
    }

    public ElectricStove() {
        super();
        this.burners = 0;
        this.hasOven = false;
        this.color = "Unknown";
    }

    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Power (kW): " + power);
        System.out.println("Number of burners: " + burners);
        System.out.println("Has oven: " + hasOven);
        System.out.println("Color: " + color);
        System.out.println();
    }

    public double calculateEnergy(double hours) {
        return power * hours;
    }
}

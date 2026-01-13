package Lab3;

public abstract class Appliance {
    protected String name;
    protected String type;
    protected double power;
    protected String manufacturer;

    public Appliance(String name, String type, double power, String manufacturer) {
        this.name = name;
        this.type = type;
        this.power = power;
        this.manufacturer = manufacturer;
    }

    public Appliance() {
        
        this("Unknown", "Unknown", 0.0, "Unknown");
    }

    public abstract void showInfo();

    public void comparePower(Appliance other) {
        if (this.power > other.power) {
            System.out.println(this.name + " has higher power than " + other.name);
        } else if (this.power < other.power) {
            System.out.println(this.name + " has lower power than " + other.name);
        } else {
            System.out.println(this.name + " has equal power to " + other.name);
        }
    }
}

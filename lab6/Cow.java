package Lab6;

public class Cow implements Comparable<Cow> {
    private String name;
    private double weight;

    public Cow(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public int compareTo(Cow other) {
        return Double.compare(this.weight, other.weight);
    }

    @Override
    public String toString() {
        return "Cow{name='" + name + "', weight=" + weight + "}";
    }
}

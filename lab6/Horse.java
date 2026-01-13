package Lab6;

public class Horse implements Comparable<Horse> {
    private String name;
    private int speed;

    public Horse(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    public int compareTo(Horse other) {
        return Integer.compare(this.speed, other.speed);
    }

    @Override
    public String toString() {
        return "Horse{name='" + name + "', speed=" + speed + "}";
    }
}

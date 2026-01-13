package Lab6;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Barn Management System ===");

        // Barn for cows
        Barn<Cow> cowBarn = new Barn<>();
        cowBarn.add(new Cow("Bessie", 450.5));
        cowBarn.add(new Cow("Molly", 470.2));
        cowBarn.add(new Cow("Daisy", 430.0));
        cowBarn.showAll();
        System.out.println("Heaviest cow: " + cowBarn.findMax());

        System.out.println("\n-----------------------------\n");

        // Barn for horses
        Barn<Horse> horseBarn = new Barn<>();
        horseBarn.add(new Horse("Spirit", 60));
        horseBarn.add(new Horse("Storm", 75));
        horseBarn.add(new Horse("Lucky", 55));
        horseBarn.showAll();
        System.out.println("Fastest horse: " + horseBarn.findMax());
    }
}

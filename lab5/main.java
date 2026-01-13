package Lab5;

import java.io.IOException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ExpressionCalculator calculator = new ExpressionCalculator();
        FileHandler fileHandler = new FileHandler();

        System.out.print("Enter x value: ");
        double x = input.nextDouble();

        try {
            double y = calculator.calculate(x);
            System.out.println("Result y = " + y);

            fileHandler.writeText("result.txt", x, y);
            System.out.println("Result saved to 'src/Lab5/result.txt'.");

            fileHandler.writeBinary("result.bin", x, y);
            System.out.println("Result saved to 'src/Lab5/result.bin'.");

            fileHandler.readText("result.txt");
            fileHandler.readBinary("result.bin");

        } catch (ArithmeticException e) {
            System.out.println("Calculation error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File operation error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        input.close();
    }
}

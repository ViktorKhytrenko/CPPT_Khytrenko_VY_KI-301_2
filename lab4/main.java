package Lab4;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ExpressionCalculator calculator = new ExpressionCalculator();

        System.out.print("Enter x value: ");
        double x = input.nextDouble();

        try {
            double y = calculator.calculate(x);
            System.out.println("Result y = " + y);

            try (PrintWriter writer = new PrintWriter(new FileWriter("result.txt"))) {
                writer.println("Expression: y = ctg(8x) / x");
                writer.println("x = " + x);
                writer.println("y = " + y);
                System.out.println("Result saved to file 'result.txt'.");
            } catch (IOException e) {
                System.out.println("File writing error: " + e.getMessage());
            }

        } catch (ArithmeticException e) {
            System.out.println("Calculation error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        input.close();
    }
}

package Lab4;

public class ExpressionCalculator {
    public double calculate(double x) throws ArithmeticException {
        if (x == 0) {
            throw new ArithmeticException("Division by zero: x cannot be zero.");
        }

        double sinValue = Math.sin(8 * x);
        double cosValue = Math.cos(8 * x);

        if (sinValue == 0) {
            throw new ArithmeticException("Undefined value: sin(8x) = 0 (ctg is undefined).");
        }

        double ctg = cosValue / sinValue;
        return ctg / x;
    }
}


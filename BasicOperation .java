/** Binary calculator operations. */
public class BasicOperation extends CalculatorOperation {
    public BasicOperation(String symbol) {
        super(symbol);
    }

    @Override
    public double execute(double first, double second) {
        switch (getOperationName()) {
            case "+": return first + second;
            case "-":
            case "−": return first - second;
            case "×":
            case "*": return first * second;
            case "÷":
            case "/":
                if (second == 0.0) throw new ArithmeticException("Cannot divide by zero.");
                return first / second;
            case "xʸ":
            case "^": return Math.pow(first, second);
            case "mod":
                if (second == 0.0) throw new ArithmeticException("Modulus by zero is not allowed.");
                return first % second;
            default: throw new IllegalArgumentException("Unknown operation: " + getOperationName());
        }
    }
}

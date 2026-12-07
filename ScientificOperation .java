public class ScientificOperation extends CalculatorOperation {
    private final boolean degreesMode;

    public ScientificOperation(String functionName) {
        this(functionName, true);
    }

    public ScientificOperation(String functionName, boolean degreesMode) {
        super(functionName);
        this.degreesMode = degreesMode;
    }

    @Override
    public double execute(double value, double unused) {
        switch (getOperationName()) {
            case "√":
                if (value < 0) throw new ArithmeticException("Square root requires a non-negative number.");
                return Math.sqrt(value);
            case "squared": return value * value;
            case "cubed": return value * value * value;
            case "cbrt": return Math.cbrt(value);
            case "tenPower": return Math.pow(10.0, value);
            case "reciprocal":
                if (value == 0.0) throw new ArithmeticException("Cannot divide by zero.");
                return 1.0 / value;
            case "percent": return value / 100.0;
            case "sin": return Math.sin(toAngle(value));
            case "cos": return Math.cos(toAngle(value));
            case "tan":
                if (Math.abs(Math.cos(toAngle(value))) < 1e-12) {
                    throw new ArithmeticException("Tangent is undefined at this angle.");
                }
                return Math.tan(toAngle(value));
            case "sinInverse":
                validateUnitInterval(value, "sin⁻¹");
                return fromAngle(Math.asin(value));
            case "cosInverse":
                validateUnitInterval(value, "cos⁻¹");
                return fromAngle(Math.acos(value));
            case "tanInverse": return fromAngle(Math.atan(value));
            case "log":
                if (value <= 0) throw new ArithmeticException("Log requires a positive number.");
                return Math.log10(value);
            case "ln":
                if (value <= 0) throw new ArithmeticException("Natural log requires a positive number.");
                return Math.log(value);
            case "n!": return factorial(value);
            case "abs": return Math.abs(value);
            case "exp": return Math.exp(value);
            default: throw new IllegalArgumentException("Unknown scientific function: " + getOperationName());
        }
    private double toAngle(double value) {
        return degreesMode ? Math.toRadians(value) : value;
    }

    private double fromAngle(double value) {
        return degreesMode ? Math.toDegrees(value) : value;
    }

    private void validateUnitInterval(double value, String function) {
        if (value < -1.0 || value > 1.0) {
            throw new ArithmeticException(function + " requires an input from -1 to 1.");
        }
    }

    private double factorial(double value) {
        if (value < 0 || value != Math.floor(value) || value > 170) {
            throw new ArithmeticException("Factorial requires a whole number from 0 to 170.");
        }
        double result = 1.0;
        for (int i = 2; i <= (int) value; i++) result *= i;
        return result;
    }
}

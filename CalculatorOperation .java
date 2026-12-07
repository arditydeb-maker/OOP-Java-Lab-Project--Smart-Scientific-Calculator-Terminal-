
public abstract class CalculatorOperation {
    private final String operationName;

    protected CalculatorOperation(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public abstract double execute(double first, double second);

    public double execute(double value) {
        return execute(value, 0.0);
    }
}

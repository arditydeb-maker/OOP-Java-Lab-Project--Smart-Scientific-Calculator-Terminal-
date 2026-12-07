public class HistoryEntry {
    private final long timestamp;
    private final String expression;
    private final String result;

    public HistoryEntry(long timestamp, String expression, String result) {
        this.timestamp = timestamp;
        this.expression = expression;
        this.result = result;
    }

    public long getTimestamp() { return timestamp; }
    public String getExpression() { return expression; }
    public String getResult() { return result; }
}

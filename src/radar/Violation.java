package radar;

public class Violation {
    private final String ruleName;
    private final int fee;
    private final String description;

    public Violation(String ruleName, int fee, String description) {
        this.ruleName = ruleName;
        this.fee = fee;
        this.description = description;
    }

    public String getRuleName() {
        return ruleName;
    }

    public int getFee() {
        return fee;
    }

    public String getDescription() {
        return description;
    }
}
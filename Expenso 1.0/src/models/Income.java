package models;

public class Income extends Transaction {
    private String source;

    public Income(double amount, String date, String description, String source) {
        super(amount, date, description);
        this.source = source;
    }

    public String getSource()           { return source; }
    public void setSource(String source){ this.source = source; }

    @Override
    public void display() {
        System.out.println("--------------------------------------------------");
        System.out.println("  [INCOME]");
        System.out.println("  ID          : " + getTransactionId());
        System.out.println("  Date        : " + getDate());
        System.out.println("  Amount      : +$" + String.format("%.2f", getAmount()));
        System.out.println("  Source      : " + source);
        System.out.println("  Description : " + getDescription());
        System.out.println("--------------------------------------------------");
    }

    @Override
    public String toString() {
        return "[INCOME] " + super.toString() + " | Source: " + source;
    }
}
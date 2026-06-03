package models;

public class Expense extends Transaction {
    private String category;

    public Expense(double amount, String date, String description, String category) {
        super(amount, date, description);
        this.category = category;
    }

    public String getCategory()              { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public void display() {
        System.out.println("--------------------------------------------------");
        System.out.println("  [EXPENSE]");
        System.out.println("  ID          : " + getTransactionId());
        System.out.println("  Date        : " + getDate());
        System.out.println("  Amount      : -$" + String.format("%.2f", getAmount()));
        System.out.println("  Category    : " + category);
        System.out.println("  Description : " + getDescription());
        System.out.println("--------------------------------------------------");
    }

    @Override
    public String toString() {
        return "[EXPENSE] " + super.toString() + " | Category: " + category;
    }
}
package models;

public abstract class Transaction {
    private static int idCounter = 1;
    private String transactionId;
    private double amount;
    private String date;
    private String description;

    public Transaction(double amount, String date, String description) {
        this.transactionId = "TXN-" + idCounter++;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount()        { return amount; }
    public String getDate()          { return date; }
    public String getDescription()   { return description; }
    public void setAmount(double amount)           { this.amount = amount; }
    public void setDate(String date)               { this.date = date; }
    public void setDescription(String description) { this.description = description; }
    public static void resetIdCounter()            { idCounter = 1; }

    public abstract void display();

    @Override
    public String toString() {
        return "ID: " + transactionId + " | $" + String.format("%.2f", amount) + " | " + date + " | " + description;
    }
}
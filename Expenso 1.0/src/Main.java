import Benchmark.BenchMarkRunner;
import interfaces.Storable;
import models.Expense;
import models.Income;
import models.Transaction;
import storage.ArrayListStorage;
import storage.TreeMapStorage;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static Storable store;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     SMART EXPENSE TRACKER v1.0          ");
        System.out.println("==========================================");
        chooseDataStructure();
        while (true) {
            try {
                printMenu();
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> addExpense();
                    case 2 -> addIncome();
                    case 3 -> viewAll();
                    case 4 -> searchRecord();
                    case 5 -> deleteRecord();
                    case 6 -> BenchMarkRunner.run();
                    case 0 -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void chooseDataStructure() {
        while (true) {
            try {
                System.out.println("\nSelect Data Structure:");
                System.out.println("1. ArrayList  (O(N) operations)");
                System.out.println("2. TreeMap    (O(log N) operations)");
                System.out.print("Choice: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 1) { store = new ArrayListStorage(); System.out.println("Using ArrayList.\n"); return; }
                if (choice == 2) { store = new TreeMapStorage();   System.out.println("Using TreeMap.\n");   return; }
                System.out.println("Enter 1 or 2.");
            } catch (NumberFormatException e) { System.out.println("Enter a number."); }
        }
    }

    private static void printMenu() {
        System.out.println("\n------------------------------------------");
        System.out.println("  1. Add Expense");
        System.out.println("  2. Add Income");
        System.out.println("  3. View All");
        System.out.println("  4. Search by ID");
        System.out.println("  5. Delete by ID");
        System.out.println("  6. Run Benchmark");
        System.out.println("  0. Exit");
        System.out.print("Choice: ");
    }

    private static void addExpense() {
        try {
            System.out.print("Amount: $"); double amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) { System.out.println("Must be positive."); return; }
            System.out.print("Date (YYYY-MM-DD): "); String date = validateDate(scanner.nextLine().trim());
            if (date == null) return;
            System.out.print("Description: "); String desc = scanner.nextLine().trim();
            if (desc.isEmpty()) { System.out.println("Cannot be empty."); return; }
            System.out.print("Category: "); String category = scanner.nextLine().trim();
            if (category.isEmpty()) { System.out.println("Cannot be empty."); return; }
            Expense e = new Expense(amount, date, desc, category);
            store.insert(e);
            System.out.println("Saved! ID: " + e.getTransactionId());
        } catch (NumberFormatException e) { System.out.println("Invalid amount."); }
    }

    private static void addIncome() {
        try {
            System.out.print("Amount: $"); double amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) { System.out.println("Must be positive."); return; }
            System.out.print("Date (YYYY-MM-DD): "); String date = validateDate(scanner.nextLine().trim());
            if (date == null) return;
            System.out.print("Description: "); String desc = scanner.nextLine().trim();
            if (desc.isEmpty()) { System.out.println("Cannot be empty."); return; }
            System.out.print("Source: "); String source = scanner.nextLine().trim();
            if (source.isEmpty()) { System.out.println("Cannot be empty."); return; }
            Income i = new Income(amount, date, desc, source);
            store.insert(i);
            System.out.println("Saved! ID: " + i.getTransactionId());
        } catch (NumberFormatException e) { System.out.println("Invalid amount."); }
    }

    private static void viewAll() {
        List<Transaction> records = store.getAllRecords();
        if (records.isEmpty()) { System.out.println("No records."); return; }
        for (Transaction t : records) t.display();
    }

    private static void searchRecord() {
        try {
            System.out.print("Enter ID (e.g. TXN-1): ");
            String id = scanner.nextLine().trim();
            Transaction t = store.search(id);
            if (t == null) System.out.println("Not found.");
            else t.display();
        } catch (Exception e) { System.out.println("Invalid input."); }
    }

    private static void deleteRecord() {
        try {
            System.out.print("Enter ID to delete (e.g. TXN-1): ");
            String id = scanner.nextLine().trim();
            if (store.delete(id)) System.out.println("Deleted.");
            else System.out.println("Not found.");
        } catch (Exception e) { System.out.println("Invalid input."); }
    }

    private static String validateDate(String input) {
        try { LocalDate.parse(input); return input; }
        catch (DateTimeParseException e) { System.out.println("Use YYYY-MM-DD format."); return null; }
    }
}
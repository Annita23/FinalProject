package Benchmark;

import models.Expense;
import models.Transaction;
import storage.ArrayListStorage;
import storage.TreeMapStorage;
import interfaces.Storable;
import java.util.ArrayList;
import java.util.Random;

public class BenchMarkRunner {
    private static final String[] CATEGORIES = {"Food", "Utilities", "Transport", "Entertainment"};
    private static final int[] SIZES = {1000, 10000, 100000};
    private static final Random RANDOM = new Random();

    public static void run() {
        System.out.println("\n====================================================");
        System.out.println("        DATA STRUCTURES PERFORMANCE BENCHMARK       ");
        System.out.println("====================================================");
        System.out.printf("%-15s %-10s %-12s %-12s %-12s%n", "Structure", "N", "Insert(ms)", "Search(ms)", "Delete(ms)");
        System.out.println("----------------------------------------------------");

        for (int size : SIZES) {
            ArrayList<Transaction> testData = generateData(size);
            String targetId = "TXN-" + (size - 5);

            Transaction.resetIdCounter();
            runTest("ArrayList", size, new ArrayListStorage(), testData, targetId);

            Transaction.resetIdCounter();
            runTest("TreeMap",   size, new TreeMapStorage(),   testData, targetId);

            System.out.println("----------------------------------------------------");
        }
    }

    private static void runTest(String name, int size, Storable backend, ArrayList<Transaction> data, String targetId) {
        long start = System.nanoTime();
        for (Transaction t : data) backend.insert(t);
        double insertMs = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        backend.search(targetId);
        double searchMs = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        backend.delete(targetId);
        double deleteMs = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf("%-15s %-10d %-12.4f %-12.6f %-12.6f%n", name, size, insertMs, searchMs, deleteMs);
    }

    private static ArrayList<Transaction> generateData(int size) {
        Transaction.resetIdCounter();
        ArrayList<Transaction> data = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            data.add(new Expense(10 + RANDOM.nextDouble() * 990,
                    "2024-0" + (RANDOM.nextInt(9) + 1) + "-01",
                    "Auto-generated",
                    CATEGORIES[RANDOM.nextInt(CATEGORIES.length)]));
        }
        return data;
    }
}
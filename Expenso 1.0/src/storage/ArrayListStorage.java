package storage;

import interfaces.Storable;
import models.Transaction;
import java.util.ArrayList;
import java.util.List;

public class ArrayListStorage implements Storable {
    private final ArrayList<Transaction> dataMemoryBlock = new ArrayList<>();

    @Override
    public void insert(Transaction t) {
        dataMemoryBlock.add(t);
    }

    @Override
    public boolean delete(String id) {
        for (int i = 0; i < dataMemoryBlock.size(); i++) {
            if (dataMemoryBlock.get(i).getTransactionId().equals(id)) {
                dataMemoryBlock.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean update(String id, Transaction t) {
        for (int i = 0; i < dataMemoryBlock.size(); i++) {
            if (dataMemoryBlock.get(i).getTransactionId().equals(id)) {
                dataMemoryBlock.set(i, t);
                return true;
            }
        }
        return false;
    }

    @Override
    public Transaction search(String id) {
        for (Transaction t : dataMemoryBlock) {
            if (t.getTransactionId().equals(id)) return t;
        }
        return null;
    }

    @Override
    public List<Transaction> getAllRecords() {
        return new ArrayList<>(dataMemoryBlock);
    }
}
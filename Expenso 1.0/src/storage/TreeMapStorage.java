package storage;

import interfaces.Storable;
import models.Transaction;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class TreeMapStorage implements Storable {
    private final TreeMap<String, Transaction> storage = new TreeMap<>();

    @Override
    public void insert(Transaction t) {
        if (t == null) return;
        storage.put(t.getTransactionId(), t);
    }

    @Override
    public boolean delete(String id) {
        return storage.remove(id) != null;
    }

    @Override
    public boolean update(String id, Transaction t) {
        if (!storage.containsKey(id)) return false;
        storage.put(id, t);
        return true;
    }

    @Override
    public Transaction search(String id) {
        return storage.get(id);
    }

    @Override
    public List<Transaction> getAllRecords() {
        return new ArrayList<>(storage.values());
    }
}
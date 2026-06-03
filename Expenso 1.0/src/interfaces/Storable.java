package interfaces;

import models.Transaction;
import java.util.List;

public interface Storable {
    void insert(Transaction t);
    boolean delete(String id);
    boolean update(String id, Transaction t);
    Transaction search(String id);
    List<Transaction> getAllRecords();
}
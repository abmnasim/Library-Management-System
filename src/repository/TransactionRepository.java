package src.repository;

import java.util.ArrayList;
import java.util.List;

import src.model.Transaction;

public class TransactionRepository {
    private final List<Transaction> transactions;

    public TransactionRepository() {
        transactions = new ArrayList<>();
    }

    public TransactionRepository(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public void add(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public long count() {
        return transactions.size();
    }
}

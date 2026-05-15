package controller;

import dao.TransactionDAO;
import model.Transaction;

import java.util.List;

public class TransactionController {
    
    private final TransactionDAO transactionDAO;

    public TransactionController() {
        this.transactionDAO = new TransactionDAO();
    }

    public List<Transaction> getAllTransactions() {
        return transactionDAO.getAllTransactions();
    }
}

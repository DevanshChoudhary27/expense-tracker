package controller;

import dao.ExpenseDAO;
import model.Expense;

import java.util.List;

public class ExpenseController {
    
    private final ExpenseDAO expenseDAO;

    public ExpenseController() {
        this.expenseDAO = new ExpenseDAO();
    }

    public boolean addExpense(Expense expense) {
        return expenseDAO.addExpense(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseDAO.getAllExpenses();
    }

    public boolean deleteExpense(int id) {
        return expenseDAO.deleteExpense(id);
    }
}

package controller;

import dao.IncomeDAO;
import model.Income;

import java.util.List;

public class IncomeController {
    
    private final IncomeDAO incomeDAO;

    public IncomeController() {
        this.incomeDAO = new IncomeDAO();
    }

    public boolean addIncome(Income income) {
        return incomeDAO.addIncome(income);
    }

    public List<Income> getAllIncomes() {
        return incomeDAO.getAllIncomes();
    }

    public boolean deleteIncome(int id) {
        return incomeDAO.deleteIncome(id);
    }
}

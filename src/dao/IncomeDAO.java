package dao;

import config.DBConnection;
import model.Income;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncomeDAO {

    public boolean addIncome(Income income) {
        String query = "INSERT INTO incomes (source, amount, date, category) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, income.getSource());
            ps.setDouble(2, income.getAmount());
            ps.setDate(3, income.getDate());
            ps.setString(4, income.getCategory());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Income> getAllIncomes() {
        List<Income> incomes = new ArrayList<>();
        String query = "SELECT * FROM incomes ORDER BY date DESC";
        
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Income income = new Income(
                        rs.getInt("id"),
                        rs.getString("source"),
                        rs.getDouble("amount"),
                        rs.getDate("date"),
                        rs.getString("category")
                );
                incomes.add(income);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return incomes;
    }

    public boolean deleteIncome(int id) {
        String query = "DELETE FROM incomes WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

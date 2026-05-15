package dao;

import config.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String query = 
            "SELECT id, description, amount, date, category, 'Expense' AS type FROM expenses " +
            "UNION ALL " +
            "SELECT id, source AS description, amount, date, category, 'Income' AS type FROM incomes " +
            "ORDER BY date DESC";
        
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getDouble("amount"),
                        rs.getDate("date"),
                        rs.getString("category"),
                        rs.getString("type")
                );
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}

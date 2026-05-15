package view;

import controller.TransactionController;
import model.Transaction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TransactionPanel extends JPanel {

    private final TransactionController controller;
    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    public TransactionPanel() {
        controller = new TransactionController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Summary Panel (Top)
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Financial Summary"));
        
        JPanel incomeCard = new JPanel(new BorderLayout());
        incomeCard.putClientProperty("FlatLaf.style", "arc: 15; background: #2ECC71;"); // Vivid Green
        incomeCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        incomeLabel = new JLabel("Total Income: $0.00", SwingConstants.CENTER);
        incomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        incomeLabel.setForeground(Color.WHITE);
        incomeCard.add(incomeLabel, BorderLayout.CENTER);

        JPanel expenseCard = new JPanel(new BorderLayout());
        expenseCard.putClientProperty("FlatLaf.style", "arc: 15; background: #E74C3C;"); // Vivid Red
        expenseCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        expenseLabel = new JLabel("Total Expenses: $0.00", SwingConstants.CENTER);
        expenseLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        expenseLabel.setForeground(Color.WHITE);
        expenseCard.add(expenseLabel, BorderLayout.CENTER);

        JPanel balanceCard = new JPanel(new BorderLayout());
        balanceCard.putClientProperty("FlatLaf.style", "arc: 15; background: #3498DB;"); // Vivid Blue
        balanceCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        balanceLabel = new JLabel("Balance: $0.00", SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        balanceLabel.setForeground(Color.WHITE);
        balanceCard.add(balanceLabel, BorderLayout.CENTER);
        
        summaryPanel.add(incomeCard);
        summaryPanel.add(expenseCard);
        summaryPanel.add(balanceCard);

        add(summaryPanel, BorderLayout.NORTH);

        // Table Panel (Center)
        tableModel = new DefaultTableModel(new String[]{"Type", "Description", "Amount", "Date", "Category"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("All Transactions History"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Refresh Button (South)
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        refreshButton.putClientProperty("FlatLaf.styleClass", "primary");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.setPreferredSize(new Dimension(150, 35));
        refreshButton.addActionListener(e -> loadData());
        actionPanel.add(refreshButton);
        add(actionPanel, BorderLayout.SOUTH);
    }

    public void loadData() {
        tableModel.setRowCount(0); // Clear table
        List<Transaction> transactions = controller.getAllTransactions();
        
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            tableModel.addRow(new Object[]{
                    t.getType(),
                    t.getDescription(),
                    String.format("$%.2f", t.getAmount()),
                    t.getDate(),
                    t.getCategory()
            });

            if ("Income".equalsIgnoreCase(t.getType())) {
                totalIncome += t.getAmount();
            } else if ("Expense".equalsIgnoreCase(t.getType())) {
                totalExpense += t.getAmount();
            }
        }
        
        double balance = totalIncome - totalExpense;

        incomeLabel.setText(String.format("Total Income: $%.2f", totalIncome));
        expenseLabel.setText(String.format("Total Expenses: $%.2f", totalExpense));
        balanceLabel.setText(String.format("Balance Left: $%.2f", balance));

    }
}

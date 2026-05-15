package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Personal Financial Tracker");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Top Panel with Title
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Personal Financial Tracker");
        titleLabel.putClientProperty("FlatLaf.styleClass", "h1");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        add(topPanel, BorderLayout.NORTH);

        // Tabbed Pane for Expense and Income
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        ExpensePanel expensePanel = new ExpensePanel();
        IncomePanel incomePanel = new IncomePanel();
        TransactionPanel transactionPanel = new TransactionPanel();

        tabbedPane.addTab("Expenses", expensePanel);
        tabbedPane.addTab("Incomes", incomePanel);
        tabbedPane.addTab("All Transactions", transactionPanel);

        tabbedPane.addChangeListener(e -> {
            int selectedIndex = tabbedPane.getSelectedIndex();
            if (selectedIndex == 2) {
                transactionPanel.loadData();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);
    }
}

package view;

import controller.IncomeController;
import model.Income;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class IncomePanel extends JPanel {

    private final IncomeController controller;
    private JTable table;
    private DefaultTableModel tableModel;

    // Form fields
    private JTextField sourceField;
    private JTextField amountField;
    private JTextField dateField;
    private JComboBox<String> categoryBox;

    public IncomePanel() {
        controller = new IncomeController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Income"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Source:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        sourceField = new JTextField();
        sourceField.putClientProperty("JTextField.placeholderText", "Enter income source...");
        formPanel.add(sourceField, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Amount ($):"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1.0;
        amountField = new JTextField();
        amountField.putClientProperty("JTextField.placeholderText", "0.00");
        formPanel.add(amountField, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        dateField = new JTextField(new java.sql.Date(System.currentTimeMillis()).toString());
        formPanel.add(dateField, gbc);

        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 1.0;
        String[] categories = {"Salary", "Freelance", "Investment", "Gift", "Other"};
        categoryBox = new JComboBox<>(categories);
        formPanel.add(categoryBox, gbc);

        // Row 2 (Button)
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4; gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton addButton = new JButton("Add Income");
        addButton.putClientProperty("FlatLaf.styleClass", "primary");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setPreferredSize(new Dimension(150, 35));
        addButton.addActionListener(e -> addIncome());
        formPanel.add(addButton, gbc);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel (Center)
        tableModel = new DefaultTableModel(new String[]{"ID", "Source", "Amount", "Date", "Category"}, 0) {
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
        scrollPane.setBorder(BorderFactory.createTitledBorder("Income History"));
        add(scrollPane, BorderLayout.CENTER);

        // Action Panel (South)
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.putClientProperty("FlatLaf.styleClass", "primary");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.setPreferredSize(new Dimension(150, 35));
        refreshButton.addActionListener(e -> loadData());
        actionPanel.add(refreshButton);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.putClientProperty("FlatLaf.style", "background: #d9534f; foreground: #ffffff; hoverBackground: #c9302c;");
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deleteButton.setPreferredSize(new Dimension(150, 35));
        deleteButton.addActionListener(e -> deleteIncome());
        actionPanel.add(deleteButton);
        add(actionPanel, BorderLayout.SOUTH);
    }

    private void loadData() {
        tableModel.setRowCount(0); // Clear table
        List<Income> incomes = controller.getAllIncomes();
        for (Income inc : incomes) {
            tableModel.addRow(new Object[]{
                    inc.getId(),
                    inc.getSource(),
                    String.format("$%.2f", inc.getAmount()),
                    inc.getDate(),
                    inc.getCategory()
            });
        }
    }

    private void addIncome() {
        try {
            String source = sourceField.getText().trim();
            if (source.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Source cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double amount = Double.parseDouble(amountField.getText().trim());
            Date date = Date.valueOf(dateField.getText().trim());
            String category = (String) categoryBox.getSelectedItem();

            Income income = new Income(source, amount, date, category);
            if (controller.addIncome(income)) {
                loadData();
                sourceField.setText("");
                amountField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save to database.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input formats. Please check amount and date.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteIncome() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this income?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.deleteIncome(id)) {
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete from database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an income to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}

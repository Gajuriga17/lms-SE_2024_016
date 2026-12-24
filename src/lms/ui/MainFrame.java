package lms.ui;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import lms.service.LibraryController;
import lms.service.OverdueChecker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class MainFrame extends JFrame {

    private final LibraryController controller;
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JLabel statusLabel;
    private final JLabel overdueLabel;
    private final JProgressBar progressBar;
    private final JButton importButton;
    private final JComboBox<String> typeBox;
    private final JTextField idField;
    private final JTextField titleField;
    private final JTextField detailField;
    private final JTextField searchField;
    private final JComboBox<String> memberBox;

    public MainFrame(LibraryController controller) {
        super("Library Management System");
        this.controller = controller;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel northPanel = new JPanel(new BorderLayout());
        JLabel heading = new JLabel("Library Management System", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        northPanel.add(heading, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search"));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        JButton availableButton = new JButton("Available Only");
        JButton borrowedButton = new JButton("Borrowed Only");
        JButton loanReportButton = new JButton("Loan Report");
        searchPanel.add(new JLabel("Title:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        searchPanel.add(availableButton);
        searchPanel.add(borrowedButton);
        searchPanel.add(loanReportButton);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Title", "Type", "Detail", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 8));
        form.setBorder(BorderFactory.createTitledBorder("Add Item"));

        form.add(new JLabel("Type:"));
        typeBox = new JComboBox<>(new String[]{"Book", "DVD", "Magazine"});
        form.add(typeBox);

        form.add(new JLabel("ID:"));
        idField = new JTextField(10);
        form.add(idField);

        form.add(new JLabel("Title:"));
        titleField = new JTextField(10);
        form.add(titleField);

        form.add(new JLabel("Detail:"));
        detailField = new JTextField(10);
        form.add(detailField);

        form.add(new JLabel(""));
        JButton addButton = new JButton("Add Item");
        form.add(addButton);

        JPanel westWrapper = new JPanel(new BorderLayout());
        westWrapper.add(form, BorderLayout.NORTH);
        add(westWrapper, BorderLayout.WEST);

        JPanel southPanel = new JPanel(new BorderLayout());
        statusLabel = new JLabel(" Ready");
        overdueLabel = new JLabel("Overdue (>14 days): 0");
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.add(statusLabel);
        statusPanel.add(new JLabel("   |   "));
        statusPanel.add(overdueLabel);
        statusPanel.add(progressBar);
        southPanel.add(statusPanel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        memberBox = new JComboBox<>();
        for (Member m : controller.getMembers()) {
            memberBox.addItem(m.getMemberId() + " - " + m.getName());
        }
        importButton = new JButton("Import Sample Books");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        buttonPanel.add(importButton);
        buttonPanel.add(new JLabel("Member:"));
        buttonPanel.add(memberBox);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        southPanel.add(buttonPanel, BorderLayout.EAST);
        add(southPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> onAdd());
        borrowButton.addActionListener(e -> onBorrow());
        returnButton.addActionListener(e -> onReturn());
        searchButton.addActionListener(e -> onSearch());
        searchField.addActionListener(e -> onSearch());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
            statusLabel.setText(" Showing all items");
        });
        availableButton.addActionListener(e -> {
            showItems(controller.availableItems());
            statusLabel.setText(" Showing available items only");
        });
        borrowedButton.addActionListener(e -> {
            showItems(controller.borrowedItems());
            statusLabel.setText(" Showing borrowed items only");
        });
        loanReportButton.addActionListener(e -> onLoanReport());
        importButton.addActionListener(e -> onImport());

        refreshTable();
        startOverdueChecker();
    }

    private void onImport() {
        importButton.setEnabled(false);
        progressBar.setValue(0);
        statusLabel.setText(" Importing...");
        new ImportWorker(controller, progressBar, importButton, () -> {
            refreshTable();
            statusLabel.setText(" Import finished");
        }).execute();
    }

    private void startOverdueChecker() {
        OverdueChecker checker = new OverdueChecker(controller, 5000, count ->
                SwingUtilities.invokeLater(() ->
                        overdueLabel.setText("Overdue (>14 days): " + count)));
        Thread thread = new Thread(checker, "overdue-checker");
        thread.setDaemon(true);
        thread.start();
    }

    private void onSearch() {
        String keyword = searchField.getText().trim();
        List<LibraryItem> results = controller.search(keyword);
        showItems(results);
        statusLabel.setText(" Search '" + keyword + "': " + results.size() + " item(s) found");
    }

    private void onLoanReport() {
        Map<String, Integer> report = controller.loansPerMember();
        StringBuilder sb = new StringBuilder("Loans per member:\n\n");
        report.forEach((name, count) ->
                sb.append(name).append(": ").append(count).append(" borrowed\n"));
        JOptionPane.showMessageDialog(this, sb.toString(),
                "Loan Report", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onAdd() {
        try {
            controller.addItem(
                    (String) typeBox.getSelectedItem(),
                    idField.getText().trim(),
                    titleField.getText().trim(),
                    detailField.getText().trim());
            statusLabel.setText(" Added: " + titleField.getText().trim());
            idField.setText("");
            titleField.setText("");
            detailField.setText("");
            refreshTable();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Cannot add item", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void onBorrow() {
        String itemId = selectedItemId();
        if (itemId == null) return;
        String selected = (String) memberBox.getSelectedItem();
        if (selected == null) return;
        String memberId = selected.split(" - ")[0];
        try {
            controller.borrow(itemId, memberId);
            statusLabel.setText(" Borrowed: " + itemId);
            refreshTable();
        } catch (ItemNotAvailableException | MemberNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Cannot borrow", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void onReturn() {
        String itemId = selectedItemId();
        if (itemId == null) return;
        String input = JOptionPane.showInputDialog(this,
                "Enter days late (0 if on time):", "Return Item",
                JOptionPane.QUESTION_MESSAGE);
        if (input == null) return;
        try {
            int daysLate = Integer.parseInt(input.trim());
            if (daysLate < 0) daysLate = 0;
            double fine = daysLate * 50.0;
            controller.giveBack(itemId);
            statusLabel.setText(" Returned: " + itemId + " | Fine: Rs. " + fine);
            refreshTable();
            JOptionPane.showMessageDialog(this,
                    "Returned: " + itemId + "\nDays late: " + daysLate
                            + "\nFine per day: Rs. 50.00\nTotal fine: Rs. " + fine,
                    "Fine Calculation", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a number.",
                    "Invalid input", JOptionPane.WARNING_MESSAGE);
        } catch (ItemNotAvailableException | MemberNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Cannot return", JOptionPane.WARNING_MESSAGE);
        }
    }

    private String selectedItemId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item in the table first.",
                    "No item selected", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }
        return (String) tableModel.getValueAt(row, 0);
    }

    public void refreshTable() {
        showItems(controller.getItems());
    }

    private void showItems(List<LibraryItem> itemsToShow) {
        tableModel.setRowCount(0);
        for (LibraryItem item : itemsToShow) {
            String type;
            String detail;
            if (item instanceof Book book) {
                type = "Book";
                detail = book.getAuthor();
            } else if (item instanceof DVD dvd) {
                type = "DVD";
                detail = dvd.getDurationMinutes() + " min";
            } else if (item instanceof Magazine mag) {
                type = "Magazine";
                detail = "Issue " + mag.getIssueNumber();
            } else {
                type = "Item";
                detail = "";
            }
            String status = item.isBorrowed() && item.getBorrower() != null
                    ? "On loan: " + item.getBorrower().getName()
                    : "Available";
            tableModel.addRow(new Object[]{item.getItemId(), item.getTitle(), type, detail, status});
        }
    }
}
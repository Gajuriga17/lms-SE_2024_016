package lms.ui;

import lms.Book;
import lms.DVD;
import lms.Library;
import lms.LibraryItem;
import lms.Magazine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Library library;
    private final DefaultTableModel tableModel;
    private final JLabel statusLabel;

    public MainFrame(Library library) {
        super("Library Management System");
        this.library = library;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // --- NORTH: Heading ---
        JLabel heading = new JLabel("Library Management System", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        // --- CENTER: Table ---
        String[] columns = {"ID", "Title", "Type", "Detail", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // --- WEST: Form ---
        JPanel form = new JPanel(new GridLayout(0, 2, 6, 8));
        form.setBorder(BorderFactory.createTitledBorder("Add Item"));

        form.add(new JLabel("Type:"));
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "DVD", "Magazine"});
        form.add(typeBox);

        form.add(new JLabel("ID:"));
        JTextField idField = new JTextField(10);
        form.add(idField);

        form.add(new JLabel("Title:"));
        JTextField titleField = new JTextField(10);
        form.add(titleField);

        form.add(new JLabel("Detail:"));
        JTextField detailField = new JTextField(10);
        form.add(detailField);

        JButton addButton = new JButton("Add Item");
        form.add(new JLabel(""));
        form.add(addButton);

        // Wrapper - form ah stretch aagama mela vekka
        JPanel westWrapper = new JPanel(new BorderLayout());
        westWrapper.add(form, BorderLayout.NORTH);
        add(westWrapper, BorderLayout.WEST);

        // --- SOUTH: Status + Buttons ---
        JPanel southPanel = new JPanel(new BorderLayout());
        statusLabel = new JLabel(" Ready");
        southPanel.add(statusLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(new JButton("Borrow"));
        buttonPanel.add(new JButton("Return"));
        southPanel.add(buttonPanel, BorderLayout.EAST);
        add(southPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (LibraryItem item : library.getItems()) {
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
            String status = item.isBorrowed() ? "On Loan" : "Available";
            tableModel.addRow(new Object[]{item.getId(), item.getTitle(), type, detail, status});
        }
    }
}
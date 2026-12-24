package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.service.Library;
import lms.ui.MainFrame;

import javax.swing.*;

public class GuiMain {
    public static void main(String[] args) {
        Library library = new Library();
        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        library.addItem(new Book("B002", "Effective Java", "Joshua Bloch"));
        library.addItem(new DVD("D001", "Introduction to Algorithms", 120));
        library.addItem(new Magazine("M001", "Tech Today", 42));

        SwingUtilities.invokeLater(() -> new MainFrame(library).setVisible(true));
    }
}
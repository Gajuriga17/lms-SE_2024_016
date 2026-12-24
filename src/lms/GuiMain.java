package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Staff;
import lms.model.Student;
import lms.service.Library;
import lms.service.LibraryController;
import lms.ui.MainFrame;

import javax.swing.SwingUtilities;

public class GuiMain {
    public static void main(String[] args) {
        Library library = new Library();

        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        library.addItem(new Book("B002", "Effective Java", "Joshua Bloch"));
        library.addItem(new DVD("D001", "Inception", 148));
        library.addItem(new Magazine("M001", "National Geographic", 42));

        library.addMember(new Student("S001", "Nadeesha Perera"));
        library.addMember(new Student("S002", "Kasun Silva"));
        library.addMember(new Staff("T001", "Dr. Fernando"));

        SwingUtilities.invokeLater(() ->
                new MainFrame(new LibraryController(library)).setVisible(true));
    }
}
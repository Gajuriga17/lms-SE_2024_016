package lms;

import lms.model.*;
import lms.service.*;
import lms.ui.MainFrame;
import javax.swing.SwingUtilities;

public class GuiMain {
    public static void main(String[] args) throws Exception {
        Library library = new Library();
        Database db = new Database();
        db.init();
        library.setDatabase(db);

        if (db.isEmpty()) {
            Book b1 = new Book("B001", "Clean Code", "Robert C. Martin");
            Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
            DVD d1 = new DVD("D001", "Inception", 148);
            Magazine m1 = new Magazine("M001", "National Geographic", 42);
            Student s1 = new Student("S001", "Nadeesha Perera");
            Student s2 = new Student("S002", "Kasun Silva");
            Staff t1 = new Staff("T001", "Dr. Fernando");

            library.addItem(b1); library.addItem(b2);
            library.addItem(d1); library.addItem(m1);
            library.addMember(s1); library.addMember(s2); library.addMember(t1);

            db.insertItem(b1); db.insertItem(b2);
            db.insertItem(d1); db.insertItem(m1);
            db.insertMember(s1); db.insertMember(s2); db.insertMember(t1);
            System.out.println("Seeded database");
        } else {
            db.loadAll(library);
            System.out.println("Loaded from database: " + library.getItems().size() + " items");
        }

        SwingUtilities.invokeLater(() ->
                new MainFrame(new LibraryController(library)).setVisible(true));
    }
}

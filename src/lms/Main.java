package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Member;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Books & DVD - Lab 2 ku pudhusa id kuduthom
        Book b1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
        DVD d1 = new DVD("D001", "Introduction to Algorithms", 120);

        // addItem overloads - declared type vachu decide aagum
        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);

        // Members - Student limit 3, Staff limit 10
        Member m1 = new Student("M001", "Nadeesha Perera");
        Member m2 = new Staff("M002", "Kasun Silva");
        library.addMember(m1);
        library.addMember(m2);

        // List
        library.listItems();
        library.listMembers();

        // Polymorphism - Book na 30.0, DVD na 75.0
        library.printAllLateFees(3);

        // instanceof test
        library.streamIfPossible(d1);
        library.streamIfPossible(b1);
    }
}


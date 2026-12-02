package lms.service;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Staff;
import lms.model.Student;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book = new Book("B001", "Clean Code", "Robert Martin");
        DVD dvd = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine magazine = new Magazine("M001", "Software Weekly", 42);

        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);

        Student student = new Student("S01", "Nadeesha Perera");
        Staff staff = new Staff("T01", "Mr. Kasun Silva");

        library.addMember(student);
        library.addMember(staff);

        library.printAllLateFees(3);

        System.out.println("--- Loans ---");
        library.lend(book, student);
        library.lend(book, staff);
        library.lend(dvd, staff);
        library.lend(magazine, staff);

        System.out.println("--- Reservations ---");
        library.reserveIfPossible(book, staff);
        library.reserveIfPossible(dvd, staff);

        System.out.println("--- Members ranked by activity ---");
        library.printMembersByActivity();
    }
}
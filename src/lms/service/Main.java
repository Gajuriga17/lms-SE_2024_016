package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import lms.service.Library;

public class Main {

    private static void attempt(Library library, String itemId, String memberId) {
        try {
            library.borrowItem(itemId, memberId);
        } catch (ItemNotAvailableException e) {
            System.out.println("Cannot borrow: " + e.getMessage());
        } catch (MemberNotFoundException e) {
            System.out.println("Unknown member: " + e.getMemberId());
        } finally {
            System.out.println(" (attempt finished: item " + itemId + ", member " + memberId + ")");
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        // Items
        Book book1 = new Book("B001", "Clean Code", "Robert Martin");
        DVD dvd = new DVD("D001", "Introduction to Algorithms", "Cormen");
        Magazine mag = new Magazine("M001", "Software Weekly", "Editor", 12);
        Book book2 = new Book("B002", "Head First Java", "Kathy Sierra");
        Book book3 = new Book("B003", "Effective Java", "Joshua Bloch");
        Book book4 = new Book("B004", "Java Basics", "Author");
        library.addItem(book1);
        library.addItem(dvd);
        library.addItem(mag);
        library.addItem(book2);
        library.addItem(book3);
        library.addItem(book4);

        // Members
        Student student = new Student("M001", "Nadeesha Perera");
        Staff staff = new Staff("M002", "Mr. Kasun Silva");
        library.addMember(student);
        library.addMember(staff);

        // 1. Success
        System.out.println("--- 1. Success ---");
        attempt(library, "B001", "M001");

        // 2. Already on loan
        System.out.println("--- 2. Already on loan (checked exception) ---");
        attempt(library, "B001", "M002");

        // 3. Unknown member
        System.out.println("--- 3. Unknown member (unchecked exception) ---");
        attempt(library, "D001", "M999");

        // 4. Unknown item
        System.out.println("--- 4. Unknown item ---");
        attempt(library, "X404", "M001");

        // 5. Returning something not on loan
        System.out.println("--- 5. Returning something not on loan ---");
        try {
            library.returnItem("D001");
        } catch (ItemNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        // 6. Bad data
        System.out.println("--- 6. Bad data (IllegalArgumentException) ---");
        try {
            new Book("B002", " ", "Someone");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid book: " + e.getMessage());
        }

        // 7. Student limit 3
        System.out.println("--- 7. Student limit ---");
        attempt(library, "D001", "M001");
        attempt(library, "M001", "M001");
        attempt(library, "B002", "M001"); // 4th try - limit error varanum

        // 8. Return frees a slot
        System.out.println("--- 8. Return frees a slot ---");
        try {
            library.returnItem("B001");
        } catch (ItemNotAvailableException e) {
            System.out.println(e.getMessage());
        }
        attempt(library, "B004", "M001");

        System.out.println("--- Members ranked by activity ---");
        library.printMembersByActivity();
    }
}
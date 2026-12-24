
package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
import lms.model.Member;

import java.util.List;

public class LibraryController {
    private final Library library;

    public LibraryController(Library library) {
        this.library = library;
    }

    public void addItem(String type, String id, String title, String detail) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        if (library.hasItem(id)) {
            throw new IllegalArgumentException("An item with ID " + id + " already exists");
        }
        LibraryItem item;
        switch (type) {
            case "Book" -> item = new Book(id, title, detail);
            case "DVD" -> item = new DVD(id, title, parseWholeNumber(detail));
            case "Magazine" -> item = new Magazine(id, title, parseWholeNumber(detail));
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        }
        library.addItem(item);
    }

    private int parseWholeNumber(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Duration must be a whole number");
        }
    }

    public void borrow(String itemId, String memberId)
            throws ItemNotAvailableException, MemberNotFoundException {
        library.borrowItem(itemId, memberId);
    }

    public void giveBack(String itemId)
            throws ItemNotAvailableException, MemberNotFoundException {
        library.returnItem(itemId);
    }

    public List<LibraryItem> getItems() {
        return library.getItems();
    }

    public List<Member> getMembers() {
        return library.getMembers();
    }
}
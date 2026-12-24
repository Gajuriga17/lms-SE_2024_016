package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
import lms.model.Member;

import java.util.List;
import java.util.Map;

public class LibraryController {
    private final Library library;

    public LibraryController(Library library) {
        this.library = library;
    }

    public synchronized void addItem(String type, String id, String title, String detail) {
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

    public synchronized void borrow(String itemId, String memberId)
            throws ItemNotAvailableException, MemberNotFoundException {
        library.borrowItem(itemId, memberId);
    }

    public synchronized void giveBack(String itemId)
            throws ItemNotAvailableException, MemberNotFoundException {
        library.returnItem(itemId);
    }

    public List<LibraryItem> getItems() {
        return library.getItems();
    }

    public List<Member> getMembers() {
        return library.getMembers();
    }

    public List<LibraryItem> search(String keyword) {
        return library.search(keyword);
    }

    public Map<String, Integer> loansPerMember() {
        return library.loansPerMember();
    }

    public List<LibraryItem> availableItems() {
        return library.availableItems();
    }

    public List<LibraryItem> borrowedItems() {
        return library.borrowedItems();
    }
    public int countOverdue() {
        int days = Integer.getInteger("lms.loan.days", 14);
        return library.countOverdue(days);
    }
}
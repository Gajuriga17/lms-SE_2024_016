package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Library {
    private Repository<LibraryItem> items = new Repository<>();
    private Repository<Member> members = new Repository<>();
    private Database db;
    public void setDatabase(Database db) { this.db = db; }

    public void addItem(LibraryItem item) { items.add(item); try { if (db != null) db.insertItem(item); } catch (Exception e) { System.out.println(e.getMessage()); } }
    public void addMember(Member member) { members.add(member); try { if (db != null) db.insertMember(member); } catch (Exception e) { System.out.println(e.getMessage()); } }

    public Member findMember(String memberId) {
        return members.find(m -> m.getMemberId().equals(memberId))
                .orElseThrow(() -> new MemberNotFoundException(memberId));
    }

    public LibraryItem findItem(String itemId) throws ItemNotAvailableException {
        return items.find(i -> i.getItemId().equals(itemId))
                .orElseThrow(() -> new ItemNotAvailableException("No item with id '" + itemId + "'"));
    }

    public void borrowItem(String itemId, String memberId) throws ItemNotAvailableException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        item.loan(member);
        save(item);
    }

    private void save(LibraryItem item) {
        try { if (db != null) db.updateItem(item); }
        catch (Exception e) { System.out.println("DB error: " + e.getMessage()); }
    }

    public void listItems() {
        System.out.println("--- Items ---");
        for (LibraryItem item : items.getAll()) {
            System.out.println(item);
        }
    }

    public void listMembers() {
        System.out.println("--- Members ---");
        for (Member m : members.getAll()) {
            System.out.println(m);
        }
    }

    public List<LibraryItem> getItems() {
        return items.getAll();
    }

    public void printAllLateFees(int daysLate) {
        System.out.println("--- Late fees if " + daysLate + " day(s) late ---");
        for (LibraryItem item : items.getAll()) {
            System.out.println(item.getTitle() + ": " + item.calculateLateFee(daysLate));
        }
    }

    public void returnItem(String itemId) throws ItemNotAvailableException {
        LibraryItem item = findItem(itemId);
        try {
            item.returnItem();
            save(item);
        } catch (ItemNotAvailableException e) {
            throw new ItemNotAvailableException("Cannot return: " + e.getMessage());
        }
    }

    public void lend(Loanable thing, Member member) throws ItemNotAvailableException {
        thing.loan(member);
    }

    public void reserveIfPossible(LibraryItem item, Member member) {
        if (item instanceof Reservable r) {
            r.reserve(member);
        } else {
            System.out.println(item.getTitle() + " cannot be reserved.");
        }
    }

    public void printMembersByActivity() {
        List<Member> copy = new ArrayList<>(members.getAll());
        Collections.sort(copy);
        for (Member m : copy) {
            System.out.println(m.getName() + " (" + m.getBorrowedCount() + " borrowed)");
        }
    }

    public void streamIfPossible(LibraryItem item) {
        if (item instanceof DVD) {
            System.out.println(item.getTitle() + " can be streamed.");
        } else {
            System.out.println(item.getTitle() + " cannot be streamed.");
        }
    }

    public boolean hasItem(String id) {
        return items.find(i -> i.getItemId().equals(id)).isPresent();
    }

    public List<Member> getMembers() {
        return members.getAll();
    }

    // Task 3a: Search items by title keyword
    public List<LibraryItem> search(String keyword) {
        return items.getAll().stream()
                .filter(item -> item.getTitle().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Task 3b: How many loans each member has
    public Map<String, Integer> loansPerMember() {
        return members.getAll().stream()
                .collect(Collectors.toMap(
                        Member::getName,
                        Member::getBorrowedCount
                ));
    }

    // Task 3c: Only available items
    public List<LibraryItem> availableItems() {
        return items.getAll().stream()
                .filter(item -> !item.isBorrowed())
                .collect(Collectors.toList());
    }

    public List<LibraryItem> borrowedItems() {
        return items.getAll().stream()
                .filter(LibraryItem::isBorrowed)
                .collect(Collectors.toList());
    }
}


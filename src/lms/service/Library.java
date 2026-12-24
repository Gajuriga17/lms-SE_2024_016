package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {
    private List<LibraryItem> items = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addItem(LibraryItem item) { items.add(item); }
    public void addMember(Member member) { members.add(member); }

    public Member findMember(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) return m;
        }
        throw new MemberNotFoundException(memberId);
    }

    public LibraryItem findItem(String itemId) throws ItemNotAvailableException {
        for (LibraryItem i : items) {
            if (i.getItemId().equals(itemId)) return i;
        }
        throw new ItemNotAvailableException("No item with id '" + itemId + "'");
    }

    public void borrowItem(String itemId, String memberId) throws ItemNotAvailableException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        item.loan(member);
    }

    public void listItems() {
        System.out.println("--- Items ---");
        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }

    public void listMembers() {
        System.out.println("--- Members ---");
        for (Member m : members) {
            System.out.println(m);
        }
    }

    public List<LibraryItem> getItems() {
        return new ArrayList<>(items);
    }

    public void printAllLateFees(int daysLate) {
        System.out.println("--- Late fees if " + daysLate + " day(s) late ---");
        for (LibraryItem item : items) {
            System.out.println(item.getTitle() + ": " + item.calculateLateFee(daysLate));
        }
    }

    public void returnItem(String itemId) throws ItemNotAvailableException {
        LibraryItem item = findItem(itemId);
        try {
            item.returnItem();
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
        List<Member> copy = new ArrayList<>(members);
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
        for (LibraryItem i : items) {
            if (i.getItemId().equals(id)) return true;
        }
        return false;
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }
}
package lms.model;

public abstract class Member implements Comparable<Member> {
    protected String memberId;
    protected String name;
    protected int borrowedCount;
    protected int maxBorrowLimit;

    public Member(String memberId, String name, int maxBorrowLimit) {
        this.memberId = memberId;
        this.name = name;
public class Member {
    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowLimit;

    public Member(String memberId, String name, int maxBorrowLimit) {
        setMemberId(memberId);
        setName(name);
        this.maxBorrowLimit = maxBorrowLimit;
        this.borrowedCount = 0;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public int getBorrowedCount() { return borrowedCount; }
    public int getMaxBorrowLimit() { return maxBorrowLimit; }
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("MemberId cannot be blank");
        }
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void incrementBorrowedCount() {
        borrowedCount++;
    }

    public void decrementBorrowedCount() {
        if (borrowedCount > 0) borrowedCount--;
    }

    @Override
    public int compareTo(Member other) {
        return Integer.compare(other.borrowedCount, this.borrowedCount);
    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount < 0) {
            throw new IllegalArgumentException("Borrowed count cannot be negative");
        }
        this.borrowedCount = borrowedCount;
    }

    public void incrementBorrowedCount() {
        setBorrowedCount(this.borrowedCount + 1);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{memberId='" + memberId + "', name='" + name + "', borrowed=" + borrowedCount + "}";
        return getClass().getSimpleName() + "{id='" + memberId + "', name='" + name + "', borrowedCount=" + borrowedCount + ", limit=" + maxBorrowLimit + "}";
    }
}
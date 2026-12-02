package lms.model;

public class Member implements Comparable<Member> {
    private String memberId;
    private String name;
    private int maxBorrowLimit;
    private int borrowedCount;

    public Member(String memberId, String name, int maxBorrowLimit) {
        this.memberId = memberId;
        setName(name);
        this.maxBorrowLimit = maxBorrowLimit;
        this.borrowedCount = 0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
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
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    @Override
    public int compareTo(Member other) {
        return Integer.compare(other.borrowedCount, this.borrowedCount);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{memberId='" + memberId + "', name='" + name + "', borrowed=" + borrowedCount + "}";
    }
}
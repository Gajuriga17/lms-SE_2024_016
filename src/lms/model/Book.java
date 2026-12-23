package lms.model;

public class Book extends LibraryItem implemenhttps://github.com/Gajuriga17/lms-SE_2024_016/pull/3/conflict?name=src%252Flms%252Fmodel%252FBook.java&base_oid=94a3e871c35ae3d8093ca28f8bf665e2f30f590a&head_oid=c46c7381893d5f1932ff69024adb5d8fc1c0c9f8ts Reservable {
    private String author;
    private Member reservedBy;
public class Book extends LibraryItem {
    private String author;

    public Book(String id, String title, String author) {
        super(id, title);
        setAuthor(author);
        this.reservedBy = null;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }

    @Override
    public void reserve(Member m) {
        reservedBy = m;
        System.out.println(getTitle() + " reserved for " + m.getName());
    }

    @Override
    public void cancelReservation() {
        reservedBy = null;
        System.out.println(getTitle() + " reservation cancelled.");
    }

    @Override
    public boolean isReserved() {
        return reservedBy != null;
    }
}
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) {
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author cannot be blank");
        this.author = author;
    }
}


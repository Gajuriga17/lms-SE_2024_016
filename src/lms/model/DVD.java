package lms.model;

public class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(String itemId, String title, int durationMinutes) {
        super(itemId, title, "");
        setDurationMinutes(durationMinutes);
    }

    public int getDurationMinutes() { return durationMinutes; }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration must be positive");
        this.durationMinutes = durationMinutes;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 25.0;
    }
}
package bookingtennisclub;

public class Session {
    private final String name;
    private final int capacity;
    private int booked;

    public Session(String name, int capacity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.name = name.strip();
        this.capacity = capacity;
        booked = 0;
    }

    public int getAvailable() {
        return capacity - booked;
    }

    @Override
    public String toString() {
        return "Booked: %d; available: %d".formatted(booked, getAvailable());
    }

    public boolean book(int slots) {
        if (slots > 0 && slots <= getAvailable()) {
            booked += slots;
            return true;
        }
        return false;
    }

    public boolean cancel(int slots) {
        if (slots > 0 && slots <= booked) {
            booked -= slots;
            return true;
        }
        return false;
    }
}

package bookingtennisclub;

public class Session {
    private final String sessionId;
    private final String name;
    private final int capacity;
    private int booked;

    public Session(String sessionId, String name, int capacity) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("Session id must not be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.sessionId = sessionId.strip();
        this.name = name.strip();
        this.capacity = capacity;
        booked = 0;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getName() {
        return name;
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

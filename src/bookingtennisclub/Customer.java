package bookingtennisclub;

public class Customer {

    private final String customerId;
    private String name;

    public Customer(String customerId, String name) {
        if (customerId == null || customerId.trim().isBlank()) {
            throw new IllegalArgumentException("Id must not be null or blank");
        }

        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank");
        }

        this.customerId = customerId.strip();
        this.name = name.strip();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

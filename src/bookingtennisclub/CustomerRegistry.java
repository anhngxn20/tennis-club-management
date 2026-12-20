package bookingtennisclub;

import java.util.HashMap;
import java.util.Map;

public class CustomerRegistry {

    private final Map<String, Customer> customers = new HashMap<>();

    public boolean registerCustomer(Customer customer) {
        if (customer == null) throw new IllegalArgumentException("Cannot register null customer");
        return customers.putIfAbsent(customer.getCustomerId(), customer) == null;
    }

    public int getCustomerCount() {
        return customers.size();
    }

    public Customer retrieveCustomerInfo(String customerId) {
        if (customerId == null || customerId.trim().isBlank()) {
            throw new IllegalArgumentException("Invalid customerId");
        }
        customerId = customerId.strip();
        return customers.get(customerId);
    }
}

package tickets;

public class Customer extends User {

    private int customerId;

    // Constructor

    public Customer(int customerId, String name, String phone) {

        super(name, phone);

        this.customerId = customerId;
    }

    // Getter

    public int getCustomerId() {
        return customerId;
    }

    // Setter

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // Method Overriding

    @Override
    public void displayDetails() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + getName());
        System.out.println("Phone Number: " + getPhone());
    }
}
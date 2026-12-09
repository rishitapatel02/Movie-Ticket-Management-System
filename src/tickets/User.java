package tickets;

public class User {

    private String name;
    private String phone;

    // Constructor
    public User(String name, String phone) {

        this.name = name;
        this.phone = phone;
    }

    // Getter methods

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // Setter methods

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Parent class method

    public void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }
}
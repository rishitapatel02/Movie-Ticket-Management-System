package tickets;

public class Booking {

    private int bookingId;
    private Customer customer;
    private Movie movie;
    private int tickets;
    private double totalAmount;

    // Constructor

    public Booking(int bookingId, Customer customer,
                   Movie movie, int tickets) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.movie = movie;
        this.tickets = tickets;

        this.totalAmount = movie.getTicketPrice() * tickets;
    }

    // Getter methods

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getTickets() {
        return tickets;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Setter methods

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // Display booking details

    public void displayBooking() {

        System.out.println("\n----- BOOKING DETAILS -----");

        System.out.println("Booking ID: " + bookingId);

        // Calling overridden method
        customer.displayDetails();

        System.out.println("Movie: " + movie.getMovieName());
        System.out.println("Tickets: " + tickets);
        System.out.println("Total Amount: Rs. " + totalAmount);

        System.out.println("---------------------------");
    }
}
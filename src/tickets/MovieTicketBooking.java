package tickets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MovieTicketBooking {

    static ArrayList<Movie> movies = new ArrayList<>();

    static ArrayList<Booking> bookings = new ArrayList<>();

    static HashMap<Integer, Integer> availableSeats = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    static int nextMovieId = 4;
    static int nextBookingId = 1001;
    static int nextCustomerId = 501;

    public static void main(String[] args) {

        // Default Movies

        movies.add(new Movie(1, "Pushpa 2", 200, 50));
        movies.add(new Movie(2, "Stree 2", 150, 40));
        movies.add(new Movie(3, "Jawan", 180, 30));

        // Available Seats

        availableSeats.put(1, 50);
        availableSeats.put(2, 40);
        availableSeats.put(3, 30);

        int choice;

        while (true) {

            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");

            System.out.println("\n1. Display Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Check Available Seats");
            System.out.println("4. Book Tickets");
            System.out.println("5. View All Bookings");
            System.out.println("6. Search Booking");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMovies();
                    break;

                case 2:
                    addMovie();
                    break;

                case 3:
                    checkSeats();
                    break;

                case 4:
                    bookTickets();
                    break;

                case 5:
                    viewBookings();
                    break;

                case 6:
                    searchBooking();
                    break;

                case 7:
                    cancelBooking();
                    break;

                case 8:
                    System.out.println("Thank you for using Movie Ticket Booking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Display Movies

    public static void displayMovies() {

        System.out.println("\n----- AVAILABLE MOVIES -----");

        if (movies.isEmpty()) {

            System.out.println("No movies available.");
            return;
        }

        for (Movie m : movies) {

            m.displayMovie();

            System.out.println("Available Seats: "
                    + availableSeats.get(m.getMovieId()));
        }
    }

    // Add Movie

    public static void addMovie() {

        sc.nextLine();

        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Total Seats: ");
        int seats = sc.nextInt();

        if (name.trim().isEmpty() || price <= 0 || seats <= 0) {

            System.out.println("Invalid movie details!");
            return;
        }

        Movie m = new Movie(nextMovieId, name, price, seats);

        movies.add(m);

        availableSeats.put(nextMovieId, seats);

        System.out.println("Movie added successfully!");

        nextMovieId++;
    }

    // Check Seats

    public static void checkSeats() {

        displayMovies();

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        Movie m = findMovie(id);

        if (m != null) {

            System.out.println("Movie: " + m.getMovieName());

            System.out.println("Available Seats: "
                    + availableSeats.get(id));

        } else {

            System.out.println("Movie not found!");
        }
    }

    // Book Tickets

    public static void bookTickets() {

        displayMovies();

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        Movie m = findMovie(id);

        if (m == null) {

            System.out.println("Movie not found!");
            return;
        }

        int seats = availableSeats.get(id);

        System.out.println("Available Seats: " + seats);

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        if (tickets <= 0) {

            System.out.println("Enter a valid number of tickets.");
            return;
        }

        if (tickets > seats) {

            System.out.println("Sorry! Not enough seats available.");
            return;
        }

        sc.nextLine();

        // Name Validation

        String name;

        while (true) {

            System.out.print("Enter Customer Name: ");
            name = sc.nextLine();

            if (isValidName(name)) {
                break;
            } else {
                System.out.println("Invalid name! Enter letters only.");
            }
        }

        // Phone Validation

        String phone;

        while (true) {

            System.out.print("Enter Phone Number: ");
            phone = sc.nextLine();

            if (isValidPhone(phone)) {
                break;
            } else {
                System.out.println("Enter exactly 10 digits!");
            }
        }

        // Create Customer

        Customer c = new Customer(nextCustomerId, name, phone);

        // Create Booking

        Booking b = new Booking(nextBookingId, c, m, tickets);

        bookings.add(b);

        // Update Seats

        availableSeats.put(id, seats - tickets);

        System.out.println("\nTickets booked successfully!");

        b.displayBooking();

        System.out.println("\nThank you for booking with us!");
        System.out.println("Exiting Movie Ticket Booking System...");

        sc.close();

        System.exit(0);
    }

    // Name Validation

    public static boolean isValidName(String name) {

        return name.matches("[a-zA-Z ]+");
    }

    // Phone Validation

    public static boolean isValidPhone(String phone) {

        return phone.matches("[0-9]{10}");
    }

    // View All Bookings

    public static void viewBookings() {

        if (bookings.isEmpty()) {

            System.out.println("No bookings available.");

        } else {

            for (Booking b : bookings) {
                b.displayBooking();
            }
        }
    }

    // Search Booking

    public static void searchBooking() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        Booking b = findBooking(id);

        if (b != null) {

            System.out.println("Booking found!");

            b.displayBooking();

        } else {

            System.out.println("Booking not found!");
        }
    }

    // Cancel Booking

    public static void cancelBooking() {

        System.out.print("Enter Booking ID to cancel: ");
        int id = sc.nextInt();

        Booking b = findBooking(id);

        if (b != null) {

            int movieId = b.getMovie().getMovieId();

            int oldSeats = availableSeats.get(movieId);

            availableSeats.put(movieId, oldSeats + b.getTickets());

            bookings.remove(b);

            System.out.println("Booking cancelled successfully!");

        } else {

            System.out.println("Booking not found!");
        }
    }

    // Find Movie

    public static Movie findMovie(int id) {

        for (Movie m : movies) {

            if (m.getMovieId() == id) {
                return m;
            }
        }

        return null;
    }

    // Find Booking

    public static Booking findBooking(int id) {

        for (Booking b : bookings) {

            if (b.getBookingId() == id) {
                return b;
            }
        }

        return null;
    }
}
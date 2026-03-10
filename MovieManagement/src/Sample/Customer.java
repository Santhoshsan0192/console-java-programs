package Sample;
import java.util.*;

public class Customer extends User {
    public List<String> myBookings = new ArrayList<>();

    public Customer(String u, String p) {
        super(u, p, "CUSTOMER");
    }

    public void viewProfile() {
        System.out.println("Username: " + username + ", Role: " + role);
    }
    public void editProfile() {
        System.out.print("Enter new password: ");
        password = sc.nextLine();
        System.out.println("Password updated!");
    }
    public void allMovies() {
        System.out.println("Movies: " + Admin.movies);
        System.out.println("Shows: " + Staff.shows);
    }
    public void bookTicket() {
       allMovies();
        System.out.print("Enter movie to book: ");
        String m = sc.nextLine();
        String booking = username + " booked " + m ;
        myBookings.add(booking);
        Admin.bookings.add(booking);
        System.out.println("Ticket booked!");
    }
    public void viewBookingHistory() {
        System.out.println("Booking History: " + myBookings);
    }
   
}

package Sample;
import java.util.*;
public class App {
    @SuppressWarnings("resource")
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<User> users = new ArrayList<>();
        users.add(new User("admin", "1234", "ADMIN"));

        while (true) {
            System.out.println("\n--- Movie Booking System ---");
            System.out.println("1. Register\n2. Login\n3. Exit");
            int choice = sc.nextInt(); sc.nextLine();
            
            switch(choice) {
            case 1: User.register(users);
            case 2:
                User u = User.login(users);
                if (u == null) break;
                
                switch (u.getRole()) {
                    case "ADMIN": adminMenu((Admin) u); break;
                    case "STAFF": staffMenu((Staff) u); break;
                    case "CUSTOMER": customerMenu((Customer) u); break;
                }
                break;
                case 3:return;
               default:System.out.println("Enter a value:");;

        }}
        
    }

    public static void adminMenu(Admin a) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1.View Movies 2.Add Movie 3.Update Movie 4.Delete Movie 5.View Bookings 6.Exit");
            
            int ch = User.sc.nextInt(); User.sc.nextLine();
            switch(ch) {
                case 1: a.viewMoviesAndShows(); break;
                case 2: a.addMovie(); break;
                case 3: a.updateMovie(); break;
                case 4: a.deleteMovie(); break;
                case 5: a.viewAllBookings(); break;
                case 6: return;
            }
        }
    }

    public static void staffMenu(Staff s) {
        while (true) {
            System.out.println("\n--- Staff Menu ---");
            System.out.println("1.Schedule Show 2.Update Show 3.Cancel Show  4.Exit");
            int ch = User.sc.nextInt(); User.sc.nextLine();
            switch(ch) {
                case 1: s.scheduleShow(); break;
                case 2: s.updateShowDetails(); break;
                case 3: s.cancelShow(); break;
                case 4: return;
            }
        }
    }

    public static void customerMenu(Customer c) {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1.View Profile 2.Edit Profile 3.Movies 4.Book Ticket 5.View History 6..Exit");
            int ch = User.sc.nextInt(); User.sc.nextLine();
            switch(ch) {
                case 1: c.viewProfile(); break;
                case 2: c.editProfile(); break;
                case 3: c.allMovies(); break;
                case 4: c.bookTicket(); break;
                case 5: c.viewBookingHistory(); break;
                case 6: return;
            }
        }
        
    }
   
}

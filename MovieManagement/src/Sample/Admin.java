package Sample;
import java.util.*;


public class Admin extends User {
    public static List<String> movies =new ArrayList<>();
    public static List<String> bookings = new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    
    static {
    	bookings.add("San booked VIP");
    	bookings.add("Abi booked Minions");
    }
    static {
    	movies.add("Tenet");
    	movies.add("Spiderman");
    	movies.add("VIP");
    	movies.add("Minions");
    	movies.add("Interstelar");
    }
    public Admin(String u, String p) {
        super(u, p, "ADMIN");
    }

    public void viewMoviesAndShows() { System.out.println("Movies: " + movies); }  
    public void addMovie() {
        System.out.print("Enter movie name: ");
        String m = sc.nextLine();
        movies.add(m);
        System.out.println("Movie added!");
    }
    public void updateMovie() {
        viewMoviesAndShows();
        System.out.print("Enter index to update: ");
        int i = sc.nextInt();
        sc.nextLine();
        if (i >= 0 && i < movies.size()) {
            System.out.print("Enter new name: ");
            movies.set(i, sc.nextLine());
            System.out.println("Movie updated!");
        }
    }
    public void deleteMovie() {
        viewMoviesAndShows();
        System.out.print("Enter index to delete: ");
        int i = sc.nextInt(); sc.nextLine();
        if (i >= 0 && i < movies.size()) {
            movies.remove(i);
            System.out.println("Movie deleted!");
        }
    }
    public void viewAllBookings() { System.out.println("All Bookings: " + bookings); }
   
}

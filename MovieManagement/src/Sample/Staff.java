package Sample;
import java.util.*;

public class Staff extends User {
    public static List<String> shows =new ArrayList<>();
    
    static {
    	shows.add("Minions:8am");
    	shows.add("Interstelar:10am");
    	shows.add("VIP:1pm");
    	shows.add("Tenet:3pm");
    	shows.add("Spiderman:5pm");
    }
    Scanner sc=new Scanner(System.in);
    public Staff(String u, String p) {
        super(u, p, "STAFF");
    }

    public void scheduleShow() {
        System.out.print("Enter show details: ");
        String s = sc.nextLine();
        shows.add(s);
        System.out.println("Show scheduled!");
    }
    public void updateShowDetails() {
        System.out.println("Shows: " + shows);
        System.out.print("Enter index to update: ");
        int i = sc.nextInt();
        sc.nextLine();
        if (i >= 0 && i < shows.size()) {
            System.out.print("Enter new details: ");
            shows.set(i, sc.nextLine());
            System.out.println("Show updated!");
        }
    }
    public void cancelShow() {
        System.out.println("Shows: " + shows);
        System.out.print("Enter index to cancel: ");
        int i = sc.nextInt(); sc.nextLine();
        if (i >= 0 && i < shows.size()) {
            shows.remove(i);
            System.out.println("Show canceled!");
        }
    }

}

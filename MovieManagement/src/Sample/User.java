package Sample;
import java.util.*;

public class User {
    protected String username;
	protected String password;
	protected String role;
    public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	static Scanner sc = new Scanner(System.in);

    public User(String u, String p, String r) {
        username = u;
        password = p;
        role = r;
    }

    public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public static void register(List<User> users) {
		
		System.out.print("Enter role (ADMIN/STAFF/CUSTOMER): ");
        String r = sc.nextLine().toUpperCase();
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();
        if (!r.equals("ADMIN") && !r.equals("STAFF") && !r.equals("CUSTOMER")) {
            System.out.println("Invalid role!");
            return;
        }
        users.add(new User(u, p, r));
        System.out.println("User registered successfully!");
        
    }

    public static User login(List<User> users) {
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        for (User user : users) {
            if (user.username.equals(u) && user.password.equals(p)) {
                System.out.println("Login successful as " + user.role);
                if (user.role.equals("ADMIN")) return new Admin(u, p);
                if (user.role.equals("STAFF")) return new Staff(u, p);
                if (user.role.equals("CUSTOMER")) return new Customer(u, p);
            }
        }
        System.out.println("Invalid Username");
        return null;
    }
}

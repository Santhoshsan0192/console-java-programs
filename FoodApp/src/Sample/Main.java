package Sample;
import java.util.*;

public class Main {
    public static void main(String[] a) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        String name = in.nextLine();
        System.out.print("Enter Customer Email: ");
        String email = in.nextLine();
        Customer c = new Customer(name, email);

        Restaurant r = new Restaurant();
        Fooditem f = new Fooditem();
        Deliverypartner d = new Deliverypartner();

        System.out.println("Customer Name: " + c.getName());

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Choose Restaurant");
            System.out.println("2. Place Food Order");
            System.out.println("3. Delivery Details");
            System.out.println("4. Give Feedback & Exit");
            System.out.print("Enter choice: ");
            int choice = in.nextInt();

            switch (choice) {
                case 1:
                    r.Show();
                    System.out.println("Choose your Restaurant (1 to 4):");
                    int num = in.nextInt();
                    System.out.println(r.display(num));
                    break;

                case 2:
                    System.out.println("Menu ::");
                    f.Orders();
                    char c1 = 'y';
                    while (c1 == 'y' || c1 == 'Y') {
                        System.out.println("Place your Order : ");
                        String order = in.next();
                        f.Calculate(order);

                        System.out.println("Do you want to add more? (y/n)");
                        c1 = in.next().charAt(0);
                    }
                    System.out.println("Total Price :: " + f.Total());
                    break;

                case 3:
                    System.out.println("Enter Your Address: ");
                    in.nextLine();
                    String Address = in.nextLine();
                    d.setAddress(Address);

                    System.out.println("Enter Restaurant Number for Delivery Partner: ");
                    int restNum = in.nextInt();
                    System.out.println("Your Delivery Partner: " + d.display(restNum));
                    break;

                case 4:
                    System.out.println("Enter your Feedback: ");
                    in.nextLine(); 
                    String value = in.nextLine();
                    d.Checkorder(value);
                    System.out.println("Thank you for your Feedback!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        in.close();
    }
}

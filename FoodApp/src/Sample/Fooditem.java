package Sample;
import java.util.*;
public class Fooditem {
    private String name;
    private double price;
    private double sum=0.0;

    static Map<String, Double> menu = new HashMap<>();

    static {
        menu.put("Pizza", 250.0);
        menu.put("Burger", 120.0);
        menu.put("Pasta", 180.0);
        menu.put("Sandwich", 90.0);
    }
    public void Orders() {
        menu.forEach((food, price) ->
            System.out.println(food + " -- ₹" + price));
    }
    public Fooditem() {
        this.name = "Dosa";
        this.price = 50.0;
    }
    public Fooditem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public void Calculate(String name) {
        if (menu.containsKey(name)) {
            sum += menu.get(name);
//            System.out.println(name + " added! Price: ₹" + menu.get(name));
        } else {
            System.out.println("Sorry, " + name + " not in menu.");
        }
    }
    public double Total() {
    	return  sum;
    }
    
	@Override
    public String toString() {
        return name + " : " + price;
    }
}
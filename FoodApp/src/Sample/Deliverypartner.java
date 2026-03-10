package Sample;
import java.util.*;
public class Deliverypartner {
	
	private List<String> partners=Arrays.asList("Ram","Vishnu","Joe","Abinesh");
	private int Rating;
    private String address;
    
	  public String display(int key) { 	    
	            return partners.get(key - 1);	            
	   }
	  
	  public int getRating() {
		  return Rating;
	  }
	  
	  public void setRating(int rating) {
		  Rating = rating;
	  }
	  
	  public String getAddress() {
			return address;
	 }
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public void Checkorder(String value) {
		if(value=="YES"||value=="yes") {
			System.out.println("Food Rating:");
			
		}else {
			System.out.println("Your order will arrive soon");
		}
	}
	
}

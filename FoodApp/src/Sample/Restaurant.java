package Sample;
import java.util.*;
public class Restaurant{
   
    private List<Integer> items =new ArrayList<>();
  private List<String> restaurantNames = Arrays.asList("KFC", "A2B", "Annapoorna", "Cheap and Best");
    
  
  	public void Show() {
  		for(int i=0;i<restaurantNames.size();i++) {
    		System.out.println(i+1+"."+restaurantNames.get(i));
    	}
		
  	}
  
    public String display(int key) { 	
        if (key >= 1 && key <= restaurantNames.size()) {
            return restaurantNames.get(key - 1);
        } else {
            return "No valid restaurant selected.";
        }
    }
	
	
	public List<Integer> getItems() {
		return items;
	}
	public void setItems(List<Integer> items) {
		this.items = items;
	}
    
}

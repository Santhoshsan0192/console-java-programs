package sample;

public class Booking {

    int bookingId;
    int customerId;
    Location from;
    Location to;
    int pickupTime;
    int dropTime;
    int amount;

    public Booking(int bookingId, int customerId, Location from,
                   Location to, int pickupTime, int dropTime, int amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.from = from;
        this.to = to;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.amount = amount;
    }
}


//package sample;
//import java.util.*;
//import sample.Taxi;
//public class Booking {
//	public char pickUp;
//	public char drop;
//	public int pickupTime;
//	public int cost ;
//	public int totaltime;
//	public int totaldistance;
//	
//	List<Character>lt=Arrays.asList('A','B','C','D','E','F');
//	
//	public Booking(char pickUp,char drop,int pickupTime) {
//		this.pickUp=pickUp;
//		this.pickupTime=pickupTime;
//		this.drop=drop;
//	}
//	
//	public void Calculate() {
//		cost =100;
//		totaltime=0;
//		int p=Arrays.asList().indexOf(pickUp);
//		int d=Arrays.asList().indexOf(drop);
//		int difference=Math.abs(p-d);
//		totaldistance=(difference *15);
//		int distance=(difference * 15)-5;
//		cost+=(distance*10);		
//		totaltime=difference; 
//	}
//	
//	
//	public int getCost() {
//		return cost;
//	}
//	
//	public char getPickUp() {
//		return pickUp;
//	}
//	public void setPickUp(char pickUp) {
//		this.pickUp = pickUp;
//	}
//	public char getDrop() {
//		return drop;
//	}
//	public void setDrop(char drop) {
//		this.drop = drop;
//	}
//	public int getTotaltime() {
//		return totaltime;
//	}
//
//	public int getTotaldistance() {
//		return totaldistance;
//	}
//	public int getPickupTime() {
//		return pickupTime;
//	}
//	public void setPickupTime(int pickupTime) {
//		this.pickupTime = pickupTime;
//	}
//	
//}

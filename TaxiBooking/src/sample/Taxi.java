package sample;

import java.util.ArrayList;
import java.util.List;

public class Taxi {

    int taxiId;
    Location currentLocation;
    int freeAtTime;
    int totalEarnings;
    List<Booking> bookings;

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentLocation = Location.A;
        this.freeAtTime = 0;
        this.totalEarnings = 0;
        this.bookings = new ArrayList<>();
    }

    public boolean isAvailable(int pickupTime) {
        return freeAtTime <= pickupTime;
    }

    public int distanceTo(Location pickup) {
        return Math.abs(currentLocation.ordinal() - pickup.ordinal());
    }

    public void assignBooking(Booking booking) {
        bookings.add(booking);
        totalEarnings += booking.amount;
        currentLocation = booking.to;
        freeAtTime = booking.dropTime;
    }
}


//package sample;
//import java.util.*;
//import sample.Booking;
//public class Taxi {
//	public int id;
//	public char city ;
//	public boolean isFree;
//	public int TotalEarnings;
//	
//	List<Booking>TripHistory=new  ArrayList<>();
//	Taxi(int id,char city){
//		this.id=id;
//		this.city=city;
//		this.isFree=true;
//		this.TotalEarnings=0;	
//	}
//	
//	public void addTrip(Booking booking) {
//		TripHistory.add(booking);
//		TotalEarnings += booking.getCost();
//	    city = booking.getDrop();
//	    isFree = true;
//	}
//	
//	
//	
//}

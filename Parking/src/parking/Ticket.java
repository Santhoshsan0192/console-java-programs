package parking;

public class Ticket {
	static int count=1;
	int ticketid;
	int floor;
	int slot;
	Vehicle vehiclenumber;
	public void Ticket(int floor,int slot,Vehicle vehiclenumber) {
		this.ticketid=count++;;
		this.floor=floor;
		this.slot=slot;
		this.vehiclenumber=vehiclenumber;
	}
}

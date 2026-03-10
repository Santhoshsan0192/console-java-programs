package parking;

public class Slot {
	int slotid;
	Vehicle type;
	Vehicle vehicle;
	Boolean occupied;
	
	public Slot(int slotid,Vehicle type) {
		this.slotid=slotid;
		this.type=type;
		this.occupied=false;
		
	}
	public void park(Vehicle v) {
		this.vehicle=v;
		this.occupied=true;
	}
	public void unpark() {
		this.vehicle=null;
		this.occupied=false;
		
	}
	public Boolean isfree(Slot slot) {
		return !occupied;
	}
	 	
}

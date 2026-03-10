package parking;
import java.util.*;

public class Floor {
	int FloorNumber;
	List<Slot>slots;
	
	public Floor(int FloorNumber) {
		this.FloorNumber=FloorNumber;
		slots=new ArrayList<>();
	}
	
	public void addSlot(Slot slot) {
		slots.add(slot);
	}	
//	public Slot findFreeSlot(VehicleType type) {
//		for(Slot s:slots) {
//			if(s.type == type && s.isfree()) {
//				return s;
//			}
//		}
//		return null;
//	}
	
}

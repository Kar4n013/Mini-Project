package master;


import Entities.ParkingFloor;
import Entities.ParkingLot;
import Entities.ParkingSpot;

public class Main {
	public static void main(String[] args) {
		AlotSpots alotSpots = new AlotSpots();
		ParkingLot parkingLot = alotSpots.startAloocation("ABC", 3, 25);
		System.out.println("Parking Lot name: " + parkingLot.getName());
		
		//System.out.println("Parking Lot floors: " + parkingLot.getParkingFloors().size());
		
		for (ParkingFloor floor : parkingLot.getParkingFloors()) {
			System.out.println("Parking Lot floor: " + floor.getFloor_count());
			for (ParkingSpot spot : floor.getParkingSpots()) {
				System.out.println(spot);
			}
		}
		
		
	}
}

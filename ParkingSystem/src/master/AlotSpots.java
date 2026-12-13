package master;

import java.util.ArrayList;
import java.util.List;

import Entities.ParkingFloor;
import Entities.ParkingLot;
import Entities.ParkingSpot;
import Entities.VehicleType;

public class AlotSpots {

	public ParkingLot startAloocation(String lot_name, int floor_count, int total_spot) {

		ParkingLot parkingLot;
		ParkingFloor parkingFloor;
		ParkingSpot parkingSpot;
		List<ParkingFloor> floors;
		List<ParkingSpot> spots;

		parkingLot = new ParkingLot();
		parkingLot.setName(lot_name);

		floors = new ArrayList<ParkingFloor>();
		for (int i = 1; i <= floor_count; i++) {
			parkingFloor = new ParkingFloor();
			parkingFloor.setFloor_count(i);
			parkingFloor.setFloor_status(true);
			spots = new ArrayList<ParkingSpot>();
			for (int j = 0; j < total_spot; j++) {
				parkingSpot = new ParkingSpot();

				parkingSpot.setSpot_id(i * 1000 + j + 1);
				parkingSpot.setSpot_status(true);

				if (j < 6) {
					parkingSpot.setVehicleType(VehicleType.Bike);
				} else if (j < 15) {
					parkingSpot.setVehicleType(VehicleType.Car);
				} else {
					parkingSpot.setVehicleType(VehicleType.Truck);
				}

				spots.add(parkingSpot);
			}
			parkingFloor.setParkingSpots(spots);
			floors.add(parkingFloor);
		}
		parkingLot.setParkingFloors(floors);
		return parkingLot;

	}
}

package Entities;

import java.util.List;

public class ParkingFloor {
	private int floor_count;
	private List<ParkingSpot> parkingSpots;
	private boolean floor_status;
	
	public int getFloor_count() {
		return floor_count;
	}
	public void setFloor_count(int floor_count) {
		this.floor_count = floor_count;
	}
	public List<ParkingSpot> getParkingSpots() {
		return parkingSpots;
	}
	public void setParkingSpots(List<ParkingSpot> parkingSpots) {
		this.parkingSpots = parkingSpots;
	}
	public boolean isFloor_status() {
		return floor_status;
	}
	public void setFloor_status(boolean floor_status) {
		this.floor_status = floor_status;
	}

	
}

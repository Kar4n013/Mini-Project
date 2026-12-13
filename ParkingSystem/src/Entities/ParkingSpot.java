package Entities;

public class ParkingSpot {
	private int spot_id;
	private VehicleType vehicleType;
	private boolean spot_status;
	
	public int getSpot_id() {
		return spot_id;
	}
	public void setSpot_id(int spot_id) {
		this.spot_id = spot_id;
	}
	public VehicleType getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(VehicleType vehicleType) {
		this.vehicleType = vehicleType;
	}
	@Override
	public String toString() {
		return "ParkingSpot [spot_id=" + spot_id + ", vehicleType=" + vehicleType + ", spot_status=" + spot_status
				+ "]";
	}
	public boolean isSpot_status() {
		return spot_status;
	}
	public void setSpot_status(boolean spot_status) {
		this.spot_status = spot_status;
	}
	
	
	
	
}

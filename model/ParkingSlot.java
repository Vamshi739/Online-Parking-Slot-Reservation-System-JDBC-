package com.codegnan.model;

public class ParkingSlot {
	private int slotId;
	private String vehicleNumber;
	private String vehicleType;
	private String entryTime;
	private String exitTime;
	private String status;
	public ParkingSlot(int slotId, String vehicleNumber, String vehicleType, String entryTime, String exitTime,
			String status) {
		super();
		this.slotId = slotId;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.entryTime = entryTime;
		this.exitTime = exitTime;
		this.status = status;
	}
	public int getSlotId() {
		return slotId;
	}
	public void setSlotId(int slotId) {
		this.slotId = slotId;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(String entryTime) {
		this.entryTime = entryTime;
	}
	public String getExitTime() {
		return exitTime;
	}
	public void setExitTime(String exitTime) {
		this.exitTime = exitTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "ParkingSlot [slotId=" + slotId + ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType
				+ ", entryTime=" + entryTime + ", exitTime=" + exitTime + ", status=" + status + "]";
	}
	
	

}

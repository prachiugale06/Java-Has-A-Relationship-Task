package com.tka.dec22_Inheritance2;

public class CellPhone extends Phone {
	
	private int batteryCapacity;
	private String networkType;
	
	public CellPhone() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CellPhone(int batteryCapacity, String networkType) {
		super();
		this.batteryCapacity = batteryCapacity;
		this.networkType = networkType;
	}
	
	public int getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(int batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	public String getNetworkType() {
		return networkType;
	}
	public void setNetworkType(String networkType) {
		this.networkType = networkType;
	}
	
	@Override
	public String toString() {
		return "CellPhone [batteryCapacity=" + batteryCapacity + ", networkType=" + networkType + "]";
	}
	
	

}

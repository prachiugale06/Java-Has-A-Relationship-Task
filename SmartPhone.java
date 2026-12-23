package com.tka.dec22_Inheritance2;

public class SmartPhone extends Phone {
	
	private String operatingSystem;
	private int ram;
	private int camera;
	
	public SmartPhone() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public SmartPhone(String operatingSystem, int ram, int camera) {
		super();
		this.operatingSystem = operatingSystem;
		this.ram = ram;
		this.camera = camera;
	}
	
	public String getOperatingSystem() {
		return operatingSystem;
	}
	public void setOperatingSystem(String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getCamera() {
		return camera;
	}
	public void setCamera(int camera) {
		this.camera = camera;
	}
	
	@Override
	public String toString() {
		return "SmartPhone [operatingSystem=" + operatingSystem + ", ram=" + ram + ", camera=" + camera + "]";
	}
	
}

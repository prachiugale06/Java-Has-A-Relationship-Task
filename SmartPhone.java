package com.tka.dec22_Inheritance2;

public class SmartPhone extends Phone {
	
	private String operatingSystem;
	private int ram;
	private int camera;

	private Phone phone;
	
	public SmartPhone() {
		super();
	}
	
	public SmartPhone(String operatingSystem, int ram, int camera,Phone phone) {
		super();
		this.operatingSystem = operatingSystem;
		this.ram = ram;
		this.camera = camera;
		this.phone=phone;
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
	public void getPhone(){
		return phone;
	}
	public void setPhone(Phone phone){
		this.phone=phone;
	}
	
	@Override
	public String toString() {
		return "SmartPhone [operatingSystem=" + operatingSystem + ", ram=" + ram + ", camera=" + camera + ", phone=" + phone + "]";
	}
	
}

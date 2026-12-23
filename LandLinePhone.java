package com.tka.dec22_Inheritance2;

public class LandLinePhone {
	
	private String connectionType;
	private boolean callerId;
	private String location;
	
	public LandLinePhone() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public LandLinePhone(String connectionType, boolean callerId, String location) {
		super();
		this.connectionType = connectionType;
		this.callerId = callerId;
		this.location = location;
	}
	
	public String getConnectionType() {
		return connectionType;
	}
	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	public boolean isCallerId() {
		return callerId;
	}
	public void setCallerId(boolean callerId) {
		this.callerId = callerId;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	@Override
	public String toString() {
		return "LandLinePhone [connectionType=" + connectionType + ", callerId=" + callerId + ", location=" + location
				+ "]";
	}
	
}

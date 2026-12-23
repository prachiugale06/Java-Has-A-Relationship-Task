package com.tka.dec22_Inheritance2;

public class PhoneMain {

	public static void main(String[] args) {
		
		CellPhone c=new CellPhone(1800,"4G");
		
		SmartPhone s=new SmartPhone("Android",8,50);
		
		LandLinePhone l=new LandLinePhone("Wired",true,"Pune");
		
		System.out.println("-----PHONE MANAGEMENT SYSTEM-----");
		
		System.out.println(c);
		System.out.println(s);
		System.out.println(l);
	}
}

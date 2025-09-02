package com.interfaceex;

public class Bike implements Vehicle{//inheriting interface 

	@Override
	public void speed() {
		System.out.println("The bike is running at 60km/hr");
		
	}

	@Override
	public void color() {
		System.out.println("The bike color is black");
		
	}

}

package com.interfaceex;

public class Calculation implements Calculate1, Calculate2{

	@Override
	public void mul() {
		System.out.println("Multiplication method");
		
	}

	@Override
	public void div() {
		System.out.println("Division method");
		
	}

	@Override
	public void add() {
		System.out.println("Addition method");
		
	}

	@Override
	public void sub() {
		System.out.println("Substraction method");
		
	}

}

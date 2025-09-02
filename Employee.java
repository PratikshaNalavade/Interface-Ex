package com.interfaceex;

public abstract class Employee {
	String name;
	int id;
	
	Employee(String name, int id)
	{
		this.name=name;
		this.id=id;
	}
	
	abstract double calculateSalary();
	
	void displayInfo()
	{
		System.out.println("Enter name:");
		System.out.println("Enter ID:");
	}

}

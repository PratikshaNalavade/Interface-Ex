package com.interfaceex;

public class UseEmployee {

	public static void main(String[] args) {
		 Employee fullTime = new FullTimeEmployee("Pratiksha", 101, 5000.0);
	     fullTime.displayInfo();
	     System.out.println("Monthly Salary: " + fullTime.calculateSalary());
	     System.out.println();
	     
	     Employee partTime = new PartTimeEmployee("Bob", 102, 20.0, 80);
	     partTime.displayInfo();
	     System.out.println("Monthly Salary: " + partTime.calculateSalary());
	    }

	}



package com.codegnan.OOP;

public class Employee {
	String name;
	Double basicSalary;
	
	public void setDetails(String n, double salary) {
		name=n;
		basicSalary=salary;
	}
	public double calculateHRA() {
		return 0.20*basicSalary;
	}
	public double calculateDRA() {
		return 0.10*basicSalary;
	}
	public double grossSalary() {
		return basicSalary+calculateHRA()+calculateDRA();
	}


}

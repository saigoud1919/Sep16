package com.codegnan.OOP;

public class EmployeeTest {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.setDetails("Teja", 30000);
		double grossSalary=emp.grossSalary();
		
		System.out.println("Employee Name : "+ emp.name);
		System.out.println("Employee Basic Salary : " + emp.basicSalary);
		System.out.println("HRA allowance is : "+ emp.calculateHRA());
		System.out.println("DRA allowance is : "+ emp.calculateDRA());
		System.out.println("Gross Salary "+ grossSalary);
	
	}

}

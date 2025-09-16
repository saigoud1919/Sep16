package com.codegnan.OOP;

public class StudentMarks {

	public static void main(String[] args) {
		Student s1=new Student();
		
		String studentName="Teja";
		int[] studentMarks= {85,95,90,85,90,95};
		s1.setDetails(studentName, studentMarks);
		s1.displayDetails();

	}

}

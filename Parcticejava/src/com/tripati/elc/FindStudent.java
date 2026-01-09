package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.Student;

public class FindStudent {

	public static void main(String[] args) {
		Student s1 = new Student();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your id is");
		int id = Integer.parseInt(sc.nextLine());
		System.out.println("Enter your Name is");
		String name=sc.nextLine();
		System.out.println("Enter your Marks is");
		int marks = Integer.parseInt(sc.nextLine());
		System.out.println("Enter your Grade is");
		s1.setStudentData(id, name, marks);
		s1.calculateGrade();
		System.out.println(s1.displayDetails());
  sc.close();
		


		
	}

}

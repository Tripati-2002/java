package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.Employee;

public class Findemployee {

	public static void main(String[] args) {
		Employee s1 = new Employee();
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter fristname: ");
		String firstname = sc.nextLine();
		System.out.println("Enter lastname: ");
		String lastname = sc.nextLine();
		System.out.println("Enter your employeeId: ");
		int employeeid = Integer.parseInt(sc.nextLine());
		System.out.println("Enter your salary: ");
		double salary = Double.parseDouble(sc.nextLine());
		System.out.println("Enter your Noofprojrct : ");
		int noofproject = Integer.parseInt(sc.nextLine());
		
		s1.setEmployeeData(firstname, lastname, employeeid, salary, noofproject);
		s1.calculateSalary();
		s1.displayDetails();
		sc.close();


		
		
		
	}
	
	

}

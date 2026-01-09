package com.syniriBased.elc;

import java.util.Scanner;

import com.synirioBased.blc.Employee1;

public class EmployeeDoem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter EmployeeNumber: ");
		int employeeNumber=sc.nextInt();
		System.out.println("Enter EmployeeName: ");
		String employeeName=sc.next();
		System.out.println("Enter EmployeeSalary: ");
		double employeeSalary=sc.nextDouble();
		
		Employee1 s1 = new Employee1(employeeNumber, employeeName, employeeSalary);
		System.out.println(s1.toString());
		System.out.println("Enter incermentAmount: ");
		double incermentAmount=sc.nextDouble();
		double Salary=s1.getEmployeeSalary()+incermentAmount;
		s1.setEmployeeSalary(Salary);
		System.out.println("Update Salary"+incermentAmount+s1.getEmployeeDesignation(Salary));
	}

}

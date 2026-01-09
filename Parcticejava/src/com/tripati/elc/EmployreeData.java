package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.EmployeePrpeties;

public class EmployreeData {

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner (System.in);
		System.out.println("firstName");
		String firstName=sc.nextLine();
		System.out.println("lastName");
		String lastName=sc.nextLine();
		System.out.println("employeeId");
		int employeeId=Integer.parseInt(sc.nextLine());
		System.out.println("salary");
		double salary=Double.parseDouble(sc.nextLine());
		System.out.println("NoOfProject");
		int NoOfProject=Integer.parseInt(sc.nextLine());
		 EmployeePrpeties ss= new  EmployeePrpeties(firstName, lastName, employeeId, salary, NoOfProject);
        
        System.out.println(ss.toString());
        ss.calculateSalary();
        sc.close();
}
}

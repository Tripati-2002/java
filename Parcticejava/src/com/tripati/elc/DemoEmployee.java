package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.PorpatiesEmployee;

public class DemoEmployee {

	public static void main(String[] args) {
		PorpatiesEmployee s1 = new PorpatiesEmployee();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee ID");
		int id =Integer.parseInt(sc.nextLine());
		System.out.println("Enter Employee Name");
		String name=sc.nextLine();
		System.out.println("Enter Employee Salary:");
		double salary=Double.parseDouble(sc.nextLine());
		s1.setEmployeeDetalis(id, name, salary);
		System.out.println("--------Employee Information--------");
        System.out.println( s1.toString());
         System.out.println("----- Salary Increment Details -----");
         s1.calculateSalaryIncrement();
         sc.close();
	}

}

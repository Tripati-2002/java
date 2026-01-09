package com.tripati.blc;

public class Employee {
	String firstName;
	String lastName;
	int employeeId;
	double Salary;
	int noOfProject;
	
	public void setEmployeeData(String firstname,String lastname,int employeeid,double salary,int noofproject) {
		firstName =firstname;
		lastName =lastname;
		employeeId=employeeid;
		Salary=salary;
		noOfProject=noofproject;
	}
	public void calculateSalary() {
		if(noOfProject >=5 && noOfProject<=10) {
			Salary=+5000;
		}
		else if(noOfProject >=10 && noOfProject<=20) {
			Salary=+10000;
		} else {
			Salary=+15000;
		}

	}
	
	public void displayDetails() {
		System.out.println("+Enter your firstname"+firstName);
		System.out.println("+Enter your lasttname"+lastName);
		System.out.println("+Enter your employeeid"+employeeId);
		System.out.println("+Enter your salary"+Salary);
		System.out.println("+Enter your noofproject"+noOfProject);




	}
 
}

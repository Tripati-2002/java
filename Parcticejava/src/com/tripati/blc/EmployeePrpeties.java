package com.tripati.blc;

public class EmployeePrpeties {
	private String firstName;
	private String lastName;
	private int employeeId;
	private double salary;
	 private int noOfProject;
	 public EmployeePrpeties(String firstName, String lastName, int employeeId, double salary, int noOfProject) {
		
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeId = employeeId;
		this.salary = salary;
		this.noOfProject = noOfProject;
	 }
	
	
public void calculateSalary()
{
if (noOfProject<0)
{
	System.out.println("Number of projects cannot be negative");
}
else if(noOfProject>=5 && noOfProject<=10)
{
	salary=salary+5000;
	
}
else if(noOfProject>=10 && noOfProject<=20)
{
	salary=salary+10000;
	
}
else 
{
	salary=salary+15000;
}
System.out.println("updated salary:"+salary);
}


@Override
public String toString() {
return "EmployreeData [firstName=" + firstName + ", lastName=" + lastName + ", employeeId=" + employeeId
		+ ", salary=" + salary + ", noOfProject=" + noOfProject + "]";
}
}

package com.tripati.blc;

public class EmployeeD {
private String name;
private int id;
private String department;
private double salary;
public EmployeeD(String name, int id, String department, double salary) {
	
	this.name = name;
	this.id = id;
	this.department = department;
	this.salary = salary;
}

public static EmployeeD createEmployeeObject(String name, int id, String department, double salary)
{
	return new EmployeeD(name,id,department,salary);
}
public double calculateAnnualSalary()
{
	double AnnualSalary=salary*12;
	double bouns=0;
	switch(department)
	{
	case "Sales" ->
	{
		bouns=0.10;
		
	}
	case "Engineering" ->
	{
		bouns=0.15;
		
	}
	case "HR" ->
	{
		bouns=0.08;
		
	}
	case "Other" ->
	{
		bouns=0.05;
		
	}
	}
	bouns=AnnualSalary+bouns;
	return bouns;
}

@Override
public String toString() {
	return "EmployeeD [name=" + name + ", id=" + id + ", department=" + department + ", salary=" + salary + " AnnualSalary=" +calculateAnnualSalary()+"]";
}

}

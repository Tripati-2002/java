package com.synirioBased.blc;

public class Employee1 {
private int employeeNumber;
private String employeeName;
private double employeeSalary;

public Employee1(int employeeNumber,String employeeName,double employeeSalary)
{
	this.employeeNumber=employeeNumber;
	this.employeeName=employeeName;
	this.employeeSalary=employeeSalary;
}
public int getEmployeeNumber()
{
	return this.employeeNumber;
}
public String getEmployeeName()
{
	return this.employeeName;
}
public double getEmployeeSalary()
{
	return this.employeeSalary;
}
public void setEmployeeNumber(int employeeNumber)
{
	this.employeeNumber=employeeNumber;
}
public void setEmployeeName(String employeeName)
{
	this.employeeName=employeeName;
}
public void setEmployeeSalary(double employeeSalary)
{
	this.employeeSalary=employeeSalary;
}
public String getEmployeeDesignation(double Salary)
{
	if(Salary > 120000)
	{
		return "Employee is a HR Manager";
	}
	else if(Salary >90000)
	{
		return "Employee is a Developer.";
	}
	else if(Salary >60000)
	{
		return "Employee is a Designer.";
	}
	else 
	{
		return "Employee is a Tester.";
	}
}
@Override
public String toString() {
	return "Employee1 [employeeNumber=" + employeeNumber + ", employeeName=" + employeeName + ", employeeSalary="
			+ employeeSalary + "]";
}

}

package com.synirioBased.blc;

public class Employee {
private int employeeid;
private String employeeName;
private double basicSalary;
private double hraper;
private double daper;
public Employee(int employeeid, String employeeName, double basicSalary, double hraper, double daper) {
	super();
	this.employeeid = employeeid;
	this.employeeName = employeeName;
	this.basicSalary = basicSalary;
	this.hraper = hraper;
	this.daper = daper;
}

public double calculateGrossSalary()
{
	return basicSalary+hraper+daper;
}

@Override
public String toString() {
	return "Employee [employeeid=" + employeeid + ", employeeName=" + employeeName + ", basicSalary=" + basicSalary
			+ ", hraper=" + hraper + ", daper=" + daper + "]";
}

}

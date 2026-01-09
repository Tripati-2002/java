package com.tripati.blc;

public class PorpatiesEmployee 
{
	
private int id;
private String name;
private double salary;


public void setEmployeeDetalis(int id,String name,double salary)
{
	this.id=id;
	this.name=name;
	this.salary=salary;
}
public void calculateSalaryIncrement()
{
	double increment=0.0;
	if(salary<50000)
	{
		increment=salary*0.10;
	}
	else if(salary >=50000  && salary<= 80000)
	{
		increment=salary*0.07;
	}
	else
	{
		increment=salary*0.05;
	}
	 salary += increment;
	System.out.println("Salary increment amount"+increment);
	
	System.out.println(" Updated salary" + salary);
	
}

public String toString() {
	return "DemoEmployee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
}

}

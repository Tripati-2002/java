package com.tripati.blc;

public class Car 
{
private String model;
private int year;
private double price;
public Car(String model, int year, double price) 
{
	super();
	this.model = model;
	this.year = year;
	if (year<10)
	{
		System.err.println("year must be greater than 2010");
		
	}
	this.price = price;
	if(price<0)
	{
		System.err.println("Price must be positive integer");
		
	}
}

public String toString() {
	return "Car [model=" + model + ", year=" + year + ", price=" + price + "]";
}


}

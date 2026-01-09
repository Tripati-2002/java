package com.tripati.blc;

public class product 
{

	private int id;
	private String name;
	private double price;
	public void setProdcuteDetails(int id,String name,double price)
	{
		this.id=id;
		this.name=name;
		this.price=price;
	}
	public void caluculateDiscount()
	{
		double Discount=0.0;
		if(price<1000)
		{
			Discount=price*0.05;
		}
		else if(price>=1000 && price<=5000)
		{
			Discount=price*0.10;
		}
		else
		{
			Discount=price*0.15;
		}
		
		double priceAfterDiscount =Discount-price;
		System.out.println("Discount Amount"+Discount);
		System.out.println("price After Discount:"+priceAfterDiscount);
		
		
	}
	@Override
	public String toString() {
		return "product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
}

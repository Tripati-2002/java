package com.tripati.blc;

public class Book 
{
	private String title;
	private String author;
	private double price;
	public Book(String title, String author, double price) {
		
		this.title = title;
		this.author = author;
		if (price < 0) {
            System.out.println("Error : Book Price cannot be negative.");
        }
		this.price = price;
	}
	
public void applyDiscount(double discountPercentage)
{
	if(discountPercentage<0)
	{
		System.out.println("Invalid discount percentage.");
	}
}

@Override
public String toString() {
	return "Book [title=" + title + ", author=" + author + ", price=" + price + "]";
}

}

package com.tripati.elc;

import com.tripati.blc.Book;

public class BookDemo {

	public static void main(String[] args) {
		Book book1 = new Book("1984","Georage orwell" , 14);
     book1.applyDiscount(-10);
     System.out.println(book1);
     
     Book ss =new Book("Negative Price Book", "No Author", -5);
     System.out.println(ss);      
     
     
     
     
	}

}

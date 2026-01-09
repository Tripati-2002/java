package claction_blc;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Vector;

public class Library {
public void displayAvailableBooks(Vector<Book>book)
{
	System.out.println("Available Books in the Library :");
	for(Book b :book)
	{
		System.out.println(b);
	}
}
public void issueBook(Vector<Book> book,Scanner sc)
{
	
System.out.println("Enter Book id which for Book issue :");
Integer id = Integer.parseInt(sc.nextLine());
	Iterator<Book> iterator = book.iterator();
	boolean found=false;
	while(iterator.hasNext())
	{
		Book books= iterator.next();
		if(books.id().equals(id))
		{
			iterator.remove();
			System.out.println(" Issued"+books);
			found =true;
			break;
		}
		if(!found)
		{
			System.out.println("Book with Id"+id+"not found");
		}
	}


}
public void searchBook(Vector<Book> book, Scanner sc)
{
	System.out.println("Enter Book id which for Book issue :");
	String keyword=sc.nextLine();
	boolean found=false;
	for(Book books:book)
	{
		if(books.author().equalsIgnoreCase(keyword)||books.titel().equalsIgnoreCase(keyword))
{
	System.out.println("found: "+books);
	found =true;
}
		if(! found)
		{
			System.out.println("No matching books found");
		}

	}
}
}

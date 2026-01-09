package cloaction_elc;

import java.util.Scanner;
import java.util.Vector;

import claction_blc.Book;
import claction_blc.Library;



public class LibrararyMangements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Book> book = new Vector<>();
		book.add(new Book(101,"core java","mr jamesh"));
		book.add(new Book(102,"adv java","mr robert"));
		book.add(new Book(103,"Head First java","Miss Kathy Sierra"));
		book.add(new Book(104,"programing in c","mr Denis"));
		
		Library library = new Library();
		while(true)
		{
			System.out.println("Select from the Menu :");
			System.out.println("1) Display Books Available in the Library :");
			System.out.println("2) Search a Book in the Library :");
			System.out.println(" 3) Issue a Book from the Library :");
			System.out.println("4) Exit from the application :");
			System.out.println("Please Enter your Choice :");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice)
			{
			case 1->
			{
				library.displayAvailableBooks(book);
			}
			case 2->
			{
				library.issueBook(book, sc);
			}
			case 3->
			{
				library.searchBook(book, sc);
			}
			case 4->
			{
				System.out.println("Thank you for Visiting..");
			}
			}
		}
		

	}

}

package interfac.elc;

import java.util.Scanner;

import inteface.blc.CreditCardPayement;
import inteface.blc.DebitCardPayment;
import inteface.blc.ShoppingCart;
import inteface.blc.UPIPayment;

public class Custumor {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your total bill Amount :");
	double amount=Double.parseDouble(sc.nextLine());
	ShoppingCart c = new ShoppingCart(amount);
	System.out.println("Choose Payment Method:");
	System.out.println("1. Credit Card");
	System.out.println("2. Debit Card");
	System.out.println("3. UPI");
	System.out.print("Enter No");
	int choice=Integer.parseInt(sc.nextLine());
	switch(choice)
	{
	case 1->
	{
		ShoppingCart k = new ShoppingCart(amount);
		k.checkout(new CreditCardPayement("MR.Ravi"));
		System.out.println();
		k.cancelOrder(new CreditCardPayement("MR.Ravi") );
		
		
	}
	case 2 ->
	{
		ShoppingCart k = new ShoppingCart(amount);
		k.checkout(new DebitCardPayment("State Bank of India"));
		System.out.println();
		k.cancelOrder(new DebitCardPayment("State Bank of India") );
	}
	case 3 ->
	{
		ShoppingCart k = new ShoppingCart(amount);
		k.checkout(new UPIPayment("reach_scott@upi"));
		System.out.println();
		k.cancelOrder(new UPIPayment("reach_scott@upi") );
	}
	}
 }
}



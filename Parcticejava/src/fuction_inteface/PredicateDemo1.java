package fuction_inteface;

import java.util.Scanner;
import java.util.function.Predicate;

public class PredicateDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	Predicate<Integer> p1 = x -> x >=18;	
	System.out.println("Enter Age");
	int myAge = Integer.parseInt(sc.nextLine());
	System.out.println("my age is "+myAge+" Am i eligible for voting: "+p1.test(myAge));

	}

}

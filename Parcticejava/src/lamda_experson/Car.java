

package lamda_experson;

import java.util.Scanner;
import java.util.function.Predicate;

record Cars(String brand,double price,Integer mileage )
{
	
}
public class Car {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the brand name of the Car:");
		String brand =sc.nextLine();
		System.out.println("Enter the price of the Car :");
		double price=Double.parseDouble(sc.nextLine());
		System.out.println("Enter the mileage of the Car :");
		Integer mileage=Integer.parseInt(sc.nextLine());
		Cars c = new Cars(brand,price,mileage);
		Predicate<Cars> isEligeble = m -> m.price()<=500000 && m.mileage()>20;
		if(isEligeble.test(c))
		{
			System.out.println(c.brand() +"is eligible for sale");
		}
		else
		{
			System.err.println(c.brand()+"is not eligible for sale");
		}
sc.close();
	}

}

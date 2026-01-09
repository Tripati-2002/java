package colaction;

import java.util.Collections;
import java.util.Vector;

record Product(Integer id,String name,Double price)
{
	
}
public class PrductComeator {

	public static void main(String[] args) {
		Vector<Product> listOfProducts = new Vector<>();
		listOfProducts.add(new Product(222,"Mobile",67890D));
        listOfProducts.add(new Product(111,"Laptop",297890D));
        listOfProducts.add(new Product (333,"Camera",22800D));
        
        System.out.println("Sorting based on the product ID :");
        Collections.sort(listOfProducts,(p1,p2)->Integer.compare(p1.id(), p2.id()));
        for(Product p :listOfProducts)
        {
        	System.out.println(p);
        }
        System.out.println("Sorting based on the product Name :");
        Collections.sort(listOfProducts,(p1,p2)->p1.name().compareTo(p2.name()));
        for(Product pro: listOfProducts)
        {
        	System.out.println(pro);
        }
        System.out.println("Sorting based on the product Price :");
        Collections.sort(listOfProducts,(p1,p2)->Double.compare(p1.price(), p2.price()));
        for(Product p :listOfProducts)
        {
        	System.out.println(p);
        }
	}

}

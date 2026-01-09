package lamda_experson;

import java.util.function.Function;

record Product(Integer id,String name,Double price)
{
	
}
public class CalculateProduct {

	public static void main(String[] args) {
	Integer id=Integer.parseInt(IO.readln("Enter Product Id :"));
	String name=IO.readln("Enter Product Name :");
	Double price=Double.parseDouble(IO.readln("Enter Product Price :"));
	Product p1 = new Product(id, name, price);
	
	Function <Product,Double> pro = p ->
	{
		if(p.price()>=5000)
		{
			return p.price()-(p.price()*0.10);
		}
		else
		{
			return p.price()-(p.price()*0.05);
		}
	};
	IO.print("Final price of the product is :"+pro.apply(p1));

	}

}

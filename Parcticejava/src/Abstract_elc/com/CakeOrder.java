package Abstract_elc.com;

import Abstract_blc.com.OrderedCake;

public class CakeOrder {

	public static void main(String[] args) {
		OrderedCake m = new OrderedCake();
		System.out.println(m);
		
	
		OrderedCake s = new OrderedCake("round","chocolate",4);
		System.out.println(s);
		OrderedCake k = new OrderedCake("Square","pineapple",3);
		System.out.println(k);

	}

}

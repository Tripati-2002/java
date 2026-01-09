package fuction_inteface;

import java.util.function.Predicate;

public class Prdictiondemo {

	public static void main(String[] args) {
		Predicate<String> p2 = name -> name.toLowerCase().startsWith("p");
		var name = IO.readln("enter your name");
		IO.println(name+"stritin with Character p :"+p2.test(name));
	}

}

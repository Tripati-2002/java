package lamda_experson;

import java.util.Random;
import java.util.function.Supplier;

public class PasswordGenerator {

	public static void main(String[] args) {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 String lower = "abcdefghijklmnopqrstuvwxyz";
		 String digits = "0123456789";
		 String special = "@#$%!&*";
		 String totalCharecter = upper+lower+digits+special;
		 Supplier<String> pass = ()->
		 {
			 Random rm = new Random();
			 StringBuilder s1 = new StringBuilder();
			 for(int i=1;i<8;i++)
			 {
				int t= rm.nextInt(totalCharecter.length());
				s1.append(totalCharecter.charAt(t));
				 
			 }
			 return s1.toString();
		 };
		 IO.println("Generated Password:"+pass.get());
		 
	}

}

package excpetion_handling;

import exception_blc.ChildClass;

public class Tester {

	public static void main(String[] args) {
		ChildClass c = new ChildClass();
		String s=IO.readln();
		try
		{
		c.loadingClass(s);
			IO.println(s+ "loaded successfully.");
		}
		catch(IllegalArgumentException e)
		{
			IO.println(e.getMessage());
		}
		catch(ClassNotFoundException e)
		{
		IO.println("Error: "+e.toString());	
		}
	}

}

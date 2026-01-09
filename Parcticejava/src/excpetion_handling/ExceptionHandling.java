package excpetion_handling;

public class ExceptionHandling {
public static void handleException(String a)
{
	try
	{
	IO.println("Length of the intput"+a.length());
	IO.println("Converted to integer "+a);
	int n =Integer.parseInt(a);
	IO.println("Uppercase version"+a.toUpperCase());
	}
	catch(NumberFormatException |NullPointerException e)
	{
		IO.print("Input is not a valid integer."+e);
	}
	
}
	public static void main(String[] args) {
//		String str =IO.readln("input: ");
		String str=null;
		handleException(str);
		

	}

}

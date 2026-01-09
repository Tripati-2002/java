package excpetion_handling;

public class ArithmeticException {
public static int performDivision (int dividend ,int divisor)
{
	return dividend/divisor;
}
	public static void main(String[] args) {
		int dividend=Integer.parseInt(IO.readln("Enter dividend"));
		int divisor= Integer.parseInt(IO.readln("Enter divisor"));
		
		try
		{
			int result=performDivision(dividend,divisor);
			IO.println("Result of division :"+result);
		}
		catch( Exception e)
		{
			IO.println("ArithmeticException caught: Division by zero: dividend="+dividend+",divisor="+divisor);
		}

	}

}

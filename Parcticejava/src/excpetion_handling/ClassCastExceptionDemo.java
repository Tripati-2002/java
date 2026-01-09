package excpetion_handling;

public class ClassCastExceptionDemo {
	public static void handleClassCastException()
	{
		Object[] objects= {"java",12,12.0,'A',true};
		for(Object obj :objects)
		{
			try
			{
			String str=(String) obj;
			IO.println("Casting successful:"+str);
			
		}
		
			catch(ClassCastException e)
			{
				IO.println("ClassCastException: Cannot cast java.lang.Boolean to String."+e.getMessage()+e.toString());
				e.printStackTrace();
			}
		}
		
	}
	public static void main(String[] args) {
		
		handleClassCastException();
	}

}

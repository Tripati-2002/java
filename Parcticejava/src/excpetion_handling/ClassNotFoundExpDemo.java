package excpetion_handling;

public class ClassNotFoundExpDemo {
public  ClassNotFoundExpDemo(String className)
{
	 Class<?>cls;
	 try
	 {
		 IO.println("Enter the class name to load:"+Class.forName(className));
	 }
	 catch(Exception e)
	 {
		IO.println("Error: Class "+className+" not found"); 
		e.printStackTrace();
	 }
	
}
	public static void main(String[] args) {
		
		new ClassNotFoundExpDemo("java.lang.String");
	}

}

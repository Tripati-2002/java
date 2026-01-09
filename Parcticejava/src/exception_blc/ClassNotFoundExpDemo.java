package exception_blc;

public class ClassNotFoundExpDemo {
public ClassNotFoundExpDemo(String Cls)
{
	Class<?>cls;
	try
	{
		cls=Class.forName(Cls);
		IO.println("Class loaded successfully: "+cls);
		
	}
	catch(ClassNotFoundException e)
	{
		IO.println("Error not found"+e.toString());
	}
}
	public static void main(String[] args) {
		
String str=IO.readln("Enter the class name to load:");
    new ClassNotFoundExpDemo(str);
    
	}

}

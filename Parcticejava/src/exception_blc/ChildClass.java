package exception_blc;

public class ChildClass extends PrentClass {
	public void loadingClass(String s) throws  ClassNotFoundException 
	{
		if(s==null||s.isEmpty())
		{
			throw new IllegalArgumentException();
		}
		super.loadingClass(s);
	}
}

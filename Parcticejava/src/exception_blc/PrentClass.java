package exception_blc;

public class PrentClass {
public void loadingClass(String s) throws  ClassNotFoundException 
{
	Class.forName(s);
}
}

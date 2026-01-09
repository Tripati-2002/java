package colaction;
import java.util.*;
public class Test1 {
	

	class VectorDemo {
	    public static void main(String args[]) {
	        Vector obj = new Vector(4, 2);

	        obj.addElement(new Integer(3));
	        obj.addElement(new Integer(2));
	        obj.addElement(new Integer(5));

	        System.out.println(obj.capacity());
	    }
	}

}

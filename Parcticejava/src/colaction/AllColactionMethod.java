package colaction;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;

public class AllColactionMethod {

	public static void main(String[] args) {
		Vector<String> listOfCity = new Vector<>();
		listOfCity.add("hyd");
		listOfCity.add("Pune");
		listOfCity.add("kolkata");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");
		
		System.out.println("1) by using to String() method: ");
		System.out.println(listOfCity.toString());
		System.out.println("2) by using Ordinary for loop: ");
		for(int i=0;i<listOfCity.size();i++)
		{
			System.out.println(listOfCity.get(i));
		}
		System.out.println("3) by using for-each loop: ");
		for(String s:listOfCity)
		{
			System.out.println(s);
		}
		System.out.println("4) by using Enumeration interface: ");
		
	       Enumeration<String> elements=    listOfCity.elements();
	       while(elements.hasMoreElements())
	       {
	    	   System.out.println(elements.nextElement());
	       }
	       System.out.println("5) by using Iterator interface: ");
	       Iterator<String> iterator = listOfCity.iterator();
//	       while(iterator.hasNext())
//	       {
//	    	   System.out.println(iterator.next());
//	       }
	       iterator.forEachRemaining(str->System.out.println(str));
	       System.out.println("6) by using ListIterator interface : ");
	       ListIterator<String> listitr =listOfCity.listIterator();
		System.out.println("IN FORWARD DIRACTION");
		while(listitr.hasNext())
		{
			System.out.println(listitr.next());
		}
		System.out.println("IN BACKWARD DIRACTION");
		while(listitr.hasPrevious())
		{
			System.out.println(listitr.previous());
		}
		System.out.println("7) by using Spliterator interface: ");
		Spliterator<String> spliterator =listOfCity.spliterator();
spliterator.forEachRemaining(str->System.out.println(str));
System.out.println("8) by using forEach(): ");
listOfCity.forEach(city->System.out.println(city));
System.out.println("9) by using Method Referance: ");
listOfCity.forEach(str->System.out.println(str));
System.out.println("10) by using stream() method: ");
listOfCity.stream().forEach(str->System.out.println(str));
System.out.println("11) by using parallelStream() method: ");
listOfCity.parallelStream().forEach(str->System.out.println(str));
		
	}

}

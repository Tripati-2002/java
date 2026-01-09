package colaction;

import java.util.Arrays;
import java.util.Comparator;

record Manager(Integer id,String name )
{
	
}
public class Comperator {

	public static void main(String[] args) {
		Manager managers[]= new Manager[2];
		managers[0]= new Manager(222,"sanker");
		managers[1]= new Manager(111,"hari");
   Comparator <Manager> cmpId = new Comparator<Manager>()
   {
	   @Override
	  public int compare(Manager m1 ,Manager m2)
	  {
		  return Integer.compare(m1.id(), m2.id());
	  }
   };
   Arrays.sort(managers,cmpId);
   for(Manager manger:managers)
   {
	   System.out.println(manger);
   }
	
	Comparator <Manager> cmpName=(m1,m2)->m1.name().compareTo(m2.name());
Arrays.sort(managers,cmpName);
for(Manager m : managers)
{
	System.out.println(m);
}
	}
}

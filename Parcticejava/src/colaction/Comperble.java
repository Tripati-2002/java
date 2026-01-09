package colaction;

import java.util.Arrays;

record Emplyee(int id,String name,double price)implements Comparable<Emplyee>
{
public int compareTo(Emplyee e2) {
	return this.name.compareTo(e2.name());
}
}
	

public class Comperble 
{
public static void main(String[] args)
{
	Emplyee [] emplyees = new Emplyee[3];
	emplyees [0]= new Emplyee(333,"rama",2000d);
	emplyees [1]= new Emplyee(444,"siva",40000d);
	emplyees[2]= new Emplyee(555,"giri",50000d);
	Arrays.sort(emplyees);
	for( Emplyee s :emplyees)
	{
		System.out.println(s);
	}
	
}
}




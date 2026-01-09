package lamda_experson;

import java.util.function.Predicate;

public class Caluclation {
public static boolean testPredicate(int num,Predicate<Integer>a)
{
	return a.test(num);
}
	public static void main(String[] args) {
		Predicate<Integer>iseven = num -> num %2 ==0;
		Predicate <Integer>isGrater = num -> num>10;
		Predicate <Integer>isPrime= num ->
		{
			if(num < 0)
				return false;
			for(int i=2;i<=Math.sqrt(num);i++)
			{
				if(num%i==0)
				
					return false;
				
			}
			return true;
		};
		int num=18;
		System.out.println(num+"is even: "+testPredicate(num,iseven));
		System.out.println(num+"is greater: "+testPredicate(num,isGrater));
		System.out.println(num+"is prime: "+testPredicate(num,isPrime));
		System.out.println();
		int num1=6;
		System.out.println(num1+"is even: "+testPredicate(num1,iseven));
		System.out.println(num1+"is greater: "+testPredicate(num1,isGrater));
		System.out.println(num1+"is prime: "+testPredicate(num1,isPrime));
		System.out.println();

		int num2=17;
		System.out.println(num2+"is even: "+testPredicate(num2,iseven));
		System.out.println(num2+"is greater: "+testPredicate(num2,isGrater));
		System.out.println(num2+"is prime: "+testPredicate(num2,isPrime));
	}

}

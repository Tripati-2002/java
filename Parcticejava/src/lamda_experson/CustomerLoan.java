package lamda_experson;

import java.util.Scanner;
import java.util.function.Predicate;

record Customer(String name,double salary,Integer cerditScore,Integer age)
{

}
public class CustomerLoan {

	public boolean checkLoanEligible()
	{
		return checkLoanEligible.test(new Customer(name,salary,cerditScore,age));
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Customer Name:");
		String name =sc.nextLine();
		System.out.println("Enter Salary: ");
		double salary=Double.parseDouble(sc.nextLine());
		System.out.println("Enter Credit Score:");
		Integer cerditScore=Integer.parseInt(sc.nextLine());
		System.out.println("Enter Age");
		Integer age =Integer.parseInt(sc.nextLine());
		Customer c1 = new Customer(name,salary,cerditScore,age);


		Predicate<Customer> isEligebleLoan = m-> m.salary()>25000 && m.cerditScore()>700D && m.age()>21;
		if(isEligebleLoan.test(c1))
		{
			IO.println(c1.name()+"is Eligible for Loan...");
		}
		else {
			System.err.println(c1.name()+"  Not is Eligible for Loan...");
		}
		sc.close();
	}

}

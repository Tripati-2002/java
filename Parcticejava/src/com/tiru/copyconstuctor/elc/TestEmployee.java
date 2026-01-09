package com.tiru.copyconstuctor.elc;

import com.synirioBased.blc.Employee;
import com.synirioBased.blc.Manager;
import com.synirioBased.blc.Sourcing;
import com.synirioBased.blc.TaxUtil;
import com.synirioBased.blc.Trainer;

public class TestEmployee {

	public static void main(String[] args) {
		TaxUtil ss = new TaxUtil();
		System.out.println("===========Employee Detalis=================");
		
		Employee s1 = new Employee(111, "rock", 50000, 1000, 1000);
		System.out.println(s1);
		double calculateTax = ss.calculateTax(s1);
		System.out.println("The employee have to pay the tax of rs: "+calculateTax);

	System.out.println("===========Manager Detalis=================");
		Manager se = new Manager(112, "King", 40000, 1000, 2000,3000);
		System.out.println(se);

     calculateTax = ss.calculateTax(se);
	System.out.println("The Manager have to pay the tax of rs: "+calculateTax);

	System.out.println("===========Trtiner Detalis=================");
	Trainer sr = new Trainer(114, "Ravi", 25000, 1000, 1000, 15, 300);
	System.out.println(sr);
	calculateTax =ss.calculateTax(sr);
	System.out.println("The Trineer have to pay the tax of rs: "+calculateTax);
	System.out.println("===========Sourcing Detalis=================");
	Sourcing dd = new Sourcing(115, "rama", 75000, 3000, 1500, 20, 15, 300);
	System.out.println(dd);
	calculateTax =ss.calculateTax(dd);
	System.out.println("The Sourcing have to pay the tax of rs: "+calculateTax);

	}

}

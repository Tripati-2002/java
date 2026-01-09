package cloaction_elc;

import claction_blc.Customer;
import claction_blc.CustomerService;

public class CabCustomerServiceTester {

	public static void main(String[] args) {
		CustomerService s1 = new CustomerService();
		try
		{
			Customer s = new Customer(101, "ravi", "ameerpat", "Sr nager", 8, "9658721126");
			s1.addCustomer(s);
			s1.printBill(s);
			Customer m = new Customer(102, "raj", "ameerpat", "Sr nager", 2, "9658721126");
			s1.addCustomer(m);
			s1.printBill(m);
			Customer k = new Customer(102, "rajrm", "ameerpat", "Sr nager", 12, "9658721126");
			s1.addCustomer(k);
			s1.printBill(k);
		}
		catch(IllegalArgumentException e)
		{
			e.printStackTrace();
		}

	}

}

package claction_blc;

import java.util.ArrayList;

public class CustomerService {
private   ArrayList<Customer> customers;
public CustomerService()
{
  customers = new ArrayList<>();
}
public void addCustomer(Customer customer)
{
	customers.add(customer);
}
private boolean  isFristCustomer(Customer customer)
{
	for(Customer c : customers)
	{
		if(c.phone().equals(c.phone()))
		{
			return false;
		}
	}
	return true;
}
public double calculateBill(Customer customer)
{
	if(isFristCustomer(customer))
	{
		return 0.0;
	}
	int distance = customer.distance();
	if(distance<4)
	{
		return 80.0;
	}
	else
	{
		return 80.0+(distance-4)*6.0;
	}
}
public void printBill(Customer customer)
{
	double bill = calculateBill(customer);
    System.out.println(customer.customerName() + " Please pay your bill of Rs." + bill);
}

}

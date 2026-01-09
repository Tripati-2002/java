package inteface.blc;

public class CreditCardPayement implements Payment {
private String cardHolderName;

	public CreditCardPayement(String cardHolderName) {
	super();
	this.cardHolderName = cardHolderName;
}

	
	public void makePayment(double amount) 
	{
		System.out.println("Starting checkout for amount RS :"+amount);
		System.out.println("paid RS :"+amount+" using Credit Card HOlder : "+cardHolderName );

	}

	
	public void makeRefund(double amount) {
		System.out.println("Order Canceled. Initiating Refund...");
		System.out.println("Cancelling order for amount RS :"+amount);
		System.out.println("Refunded RS :"+amount+" to credit Car Holder: "+cardHolderName);

	}

}

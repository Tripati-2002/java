package inteface.blc;

public class DebitCardPayment implements Payment {
private String bankName;

	public DebitCardPayment(String bankName) {
	super();
	this.bankName = bankName;
}

	@Override
	public void makePayment(double amount) {
		System.out.println("Starting checkout for amount RS :"+amount);
		System.out.println("paid RS :"+amount+" using Debit Card Bank : "+bankName );
		
	}

	@Override
	public void makeRefund(double amount) {
		System.out.println("Order Canceled. Initiating Refund...");
		System.out.println("Cancelling order for amount RS :"+amount);
		System.out.println("Refunded RS :"+amount+" to Debit Card Bank: "+bankName);

	}

}

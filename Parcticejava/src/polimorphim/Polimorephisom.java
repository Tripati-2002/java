package polimorphim;
class Alaph
{
	public void show()
	{
		System.out.println("Generic method");
	}
}
class Bita extends Alaph
{
	public void show()
	{
		System.out.println("Beta method");
	}
	public void brik()
	{
		System.out.println("Brik method");	
	}
}
class Lion extends Alaph
{
	public void show()
	{
		System.out.println("Lion method");
	}
	public void roar()
	{
		System.out.println("Lion roar method");	
	}
}

public class Polimorephisom {

	public static void main(String[] args) {
		Alpha p1 = new Beta();
		executeAcpect(p1);
	}
	public static void executeAcpect(Alpha alpha)
	{
		if( alpha instanceof Beta beta)
		{
			beta.show();
			beta.brik();
		}
	}

}

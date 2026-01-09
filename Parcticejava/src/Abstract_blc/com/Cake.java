package Abstract_blc.com;

public abstract class Cake {
	private String shape;
	private String flavor;
	private int quantity;
	public static double price=400;
	
	public Cake(String shape,String flavor,int quantity)
	{
		super();
		this.shape=shape;
		this.flavor=flavor;
		this.quantity=quantity;
		
	}
	public String getShape()
	{
		return this.shape;
	}
	public void setShape(String shape)
	{
		this.shape=shape;
	}
	public String getFlavor()
	{
		return this.flavor;
	}
	public void setFlavor(String flavor)
	{
		this.flavor=flavor;
	}
	public int getQuantity()
	{
		return this.quantity;
	}
	public void setQuantity(int quantity)
	{
		this.quantity=quantity;
	}
public String toString()
{
	return "A "+getShape()+" "+getFlavor()+" cake of "+getQuantity()+" KG is Ready  @ RS "+price+"";
}
}

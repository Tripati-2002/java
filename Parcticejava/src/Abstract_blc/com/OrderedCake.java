package Abstract_blc.com;

public class OrderedCake extends Cake {
	private String message;
	
	public OrderedCake()
	{
		super("round","vanila",1);
	}
	public OrderedCake(String shape,String flavor,int quantity)
	{
		super(shape,flavor,quantity);
	}
	public OrderedCake(String shape,String flavor,int quantity,String message)
	{
		super(shape,flavor,quantity);
		this.message=message;
		
	}
	public String toString()
	{
		if(message!=null)
		{
			return "A "+getShape()+" "+getFlavor()+" cake of "+getQuantity()+" is readdy with "+message+" @ RS "+price*getQuantity()+"";
		}
		else
		{
			return super.toString();
		}
	}

}

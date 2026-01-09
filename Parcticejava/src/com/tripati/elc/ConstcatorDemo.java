package com.tripati.elc;
class A
{
	public A()
	{
		System.out.println("A of constactor");
	}
}
 class B extends  A
{
	public B()
	{
		System.out.println("B of constactor");
	}
}

public class ConstcatorDemo {

	public static void main(String[] args) {
		
    B b1 = new B();
	}

}

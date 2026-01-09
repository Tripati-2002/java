package com.tiru.copyConstcotor.blc;

public class TestEmployee {

	public static void main(String[] args) {
		Employee s1 = new Employee(111, "Tiru");
		System.out.println(s1);
		Manger s2 = new Manger(s1);
	    System.out.println(s2);

	}

}

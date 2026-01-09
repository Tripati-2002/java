package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.product;

public class ProductDemo {

	public static void main(String[] args) {
		product s1 =new product();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product ID:");
		int id =Integer.parseInt(sc.nextLine());
		System.out.println("Enter Product name:");
		String name =sc.nextLine();
		System.out.println("Enter Product price:");
		double price=Double.parseDouble(sc.nextLine());
		s1.setProdcuteDetails(id, name, price);
		System.out.println(s1.toString());
		s1.caluculateDiscount();
		sc.close();




	}

}

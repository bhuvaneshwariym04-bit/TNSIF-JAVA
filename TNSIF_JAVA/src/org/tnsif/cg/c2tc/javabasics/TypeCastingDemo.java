package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {

	public static void main(String[] args) {
		//Implicit casting
		//shopping cart
		
		int quantity =3;
		double pricePerItem = 99.50;
		double totalPrice = quantity*pricePerItem; //int-> double Implicit casting
		
		//Explicit casting
		// Discount Example
		
		double discount = 10.75;
		int roundedDiscount= (int) discount; //Explicit
		double finalAmount= totalPrice-roundedDiscount;
		
		System.out.println("Online Shopping Summary");
		System.out.println("Items Bought :" + quantity);
		System.out.println("Total Price :"+ totalPrice);
		System.out.println("Price PerItem :"+pricePerItem);
		System.out.println("Discount of the Product :" + discount);
		System.out.println("Rounded Discount :"+ roundedDiscount);
		System.out.println("FinalAmount :"+ finalAmount);

	}

}

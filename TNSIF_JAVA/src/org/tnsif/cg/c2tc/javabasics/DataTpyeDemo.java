package org.tnsif.cg.c2tc.javabasics;

public class DataTpyeDemo {

	public static void main(String[] args) {
		// Primitive Data Types
		int orderID=101;
		double price=299.9;
		boolean isDelivered= false;
		char rating='A';
		float deliverydistance=5.3f;
		long deliveryBoyMobile=9876534545L;
		byte deliverTime = 45;
		short resturantId=12;
		
		// Non-Primitive Data Types
		String CustomerName= "Anjali";
		String[] foodItems= {"Burger", "fries", "Briyanni"};
		System.out.println("Order Summary");
		System.out.println("Customer Name:" + CustomerName);
		System.out.println("OrderId:" + orderID);
		System.out.println("Total Price:" + price);
		
		for(String item:foodItems) {
			System.out.println("-" + item);
		}
		System.out.println("Delivery distance:" + deliverydistance);
		System.out.println("delivery contact:"+ deliveryBoyMobile);
		System.out.println("deliverTime:" + deliverTime );
		System.out.println("resturantId:" + resturantId);
		
	}

}

package org.tnsif.cg.c2tc.oops;
class ShopBill{
	double calculateBill(double price) {
		return price;
	}
	double calculateBill(double price, int quantity) {
		return price*quantity;
	}
	double calculateBill(double price, int quantity, double disscountPercent) {
		double total= price*quantity;
		return total-(total-disscountPercent/100);
	}
}
public class MethodOverloadingDemo {

	public static void main(String[] args) {
		ShopBill shopbill=new ShopBill();
		System.out.println("Single item bill:"+shopbill.calculateBill(100));
		System.out.println("Bill for 3 items:"+shopbill.calculateBill(100,3));
		System.out.println("Bill with 10% discount :"+shopbill.calculateBill(100,3,10));

	}

}

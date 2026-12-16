package org.tnsif.cg.c2tc.oops;
abstract class ATM
{
	void welcomeMessage()  // concrete method
	{
		System.out.println("Welcome to ATM");
	}
	abstract void insertCard();
	abstract
	void enterPin();
	abstract void withDraw();
	abstract void checkBlance();
}
class SBI extends ATM {

	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		System.out.println("Entered pin is correct");
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter the amount to withdraw");
		
	}

	@Override
	void checkBlance() {
		System.out.println("The Balanced ammout is");
		
	}
	
}
public class AbstractionDemo {
	public static void main(String[] args) {
		ATM sbi = new SBI();
		sbi.welcomeMessage();
		sbi.insertCard();
		sbi.enterPin();
		sbi.checkBlance();
		
	}

}

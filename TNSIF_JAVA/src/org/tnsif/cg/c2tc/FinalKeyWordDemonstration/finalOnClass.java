package org.tnsif.cg.c2tc.FinalKeyWordDemonstration;
final class AdharCard{
	long adharNumber = 236549875;
	String name="Ravi Kumar";
	String dob="15/08/2026";
	void display() {
		System.out.println("Aadhar: " + adharNumber);
		System.out.println("Name: " + name);
		System.out.println("DOB " + dob);
		
		
	}
	//*class newaadhar extends from AdharCard
	//{
		
	//}
	
}
public class finalOnClass {
	public static void main(String[] args) {
		AdharCard a1 = new AdharCard();
		a1.display();
	}

}

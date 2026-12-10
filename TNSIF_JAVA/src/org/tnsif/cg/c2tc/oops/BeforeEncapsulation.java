package org.tnsif.cg.c2tc.oops;
 class Emaployee {
	 String name;
	 int id;
	 double slary;
	 void display() {
		 System.out.println("Employee Name :" + name);
		 System.out.println("Employee Id: " + id);
		 System.out.println("Slary: "+ slary);
	 }
	 
 }
public class BeforeEncapsulation {

	public static void main(String[] args) {
		Emaployee emaployee1 = new Emaployee();
		emaployee1.name = " Bhuvana";
		emaployee1.id = 4236985;
		emaployee1.slary = 25800;
		emaployee1.display();
		
	}

}

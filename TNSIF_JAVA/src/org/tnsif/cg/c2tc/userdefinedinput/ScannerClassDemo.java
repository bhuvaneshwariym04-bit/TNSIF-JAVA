package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerClassDemo {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the Name");
		String studentName = input.nextLine();
		System.out.println("Enter the age");
		int studentAge = input.nextInt();
		
		System.out.println(studentName + " " + studentAge);
		input.close();
		
	}

}

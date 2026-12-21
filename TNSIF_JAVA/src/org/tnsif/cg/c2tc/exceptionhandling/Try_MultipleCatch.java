package org.tnsif.cg.c2tc.exceptionhandling;

import java.lang.reflect.Array;

public class Try_MultipleCatch {
 public static void main(String[] args) {
	int arr [] = new int [4];
	try { 
		arr[9]=50/25;
	} catch (ArithmeticException  e) {
		System.out.println("ArithmeticException: "+ e);
	} catch (ArrayIndexOutOfBoundsException a) {
		System.out.println("ArrayIndexOutOfBoundsException:"+a);
	}
	
}
}

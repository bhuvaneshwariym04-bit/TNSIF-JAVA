package org.tnsif.cg.c2tc.lambdaexp;
interface Bouns1{
	double calculatte(double salary);
}
public class LambdWithOnePar {
public static void main(String[] args) {
	Bouns1 bouns= salary -> salary*10/100;
	double result= bouns.calculatte(40000);
	System.out.println("Bouns :" + result);
	
}
}

package org.tnsif.cg.c2tc.lambdaexp;

interface Salary1
{
	double calculate(double salary,double bonusPercentage);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Salary1 Totalsal = (salary,bonus)->salary+(salary*bonus/100);
		double result = Totalsal.calculate(40000,30);
		System.out.println("Total Salary after bonus:" +result);
	
	}

}
package org.tnsif.cg.c2tc.oops;
 class BankAccount1{
	 double balance=50000;
	 void checkBalance()
	 {
		 System.out.println("Balance:" + balance);
	 }
 }
 class LoanAmount extends BankAccount1{
	 double calculateInterest(double LoanAmount, double rate) {
		 return LoanAmount*rate/100;
	 }
 }
 class HomeLoanAmount extends LoanAmount{
	 void calculateTotal(double LoanAmount, double Interest) {
		 double Total=LoanAmount+Interest;
		 System.out.println("Loan Amount:"+LoanAmount);
		 System.out.println("Interest:"+Interest);
		 System.out.println("Total Amount:" + Total);
	 }
 }
public class MultiLevelInheritatnceDemo {

	 
	public static void main(String[] args) {
		HomeLoanAmount obj=new HomeLoanAmount();
		obj.checkBalance();
		double Interest = obj.calculateInterest(10000, 4);
		obj.calculateTotal(10000, Interest);
	}

}

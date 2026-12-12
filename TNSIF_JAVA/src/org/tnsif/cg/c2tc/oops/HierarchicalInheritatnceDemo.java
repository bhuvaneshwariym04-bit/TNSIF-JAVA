
package org.tnsif.cg.c2tc.oops;
class BankAccount2{
	double balance=20000;
	void deposit(double amount) {
		if(amount>0)
		{
			balance= balance+amount;
			System.out.println("Amount deposited successfully");
		}
		else {
			System.out.println("Invalid deposit amount");
		}
	}
}
class saving extends BankAccount2{
	void calculatedInterest() {
		double interest=balance*5/100;
  }
 }
class CurrentAccount extends BankAccount{
	void withDraw(double amount) {
		double overdraftLimit=1000;
		if (amount<=balance+overdraftLimit) {
			balance= balance-amount;
			System.out.println("Withdraw successfully");
			System.out.println("balance:"+balance);
		}
		else {
			System.out.println("Overdraft limit exceeded");
		}
	}
}

	

public class HierarchicalInheritatnceDemo {
	public static void main(String[] args) {
		saving savings = new saving();
		savings.deposit(10000);
		savings.calculatedInterest();
		CurrentAccount current=new CurrentAccount();
		current.deposit(20000);
		current.withDraw(200);
	}
     
}

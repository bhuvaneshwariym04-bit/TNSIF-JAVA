package org.tnsif.cg.c2tc.oops;
class BankAccount{
	double balance=10000;
	void deposit(double amount) {
		if(amount>0)
		{
			balance= balance+amount;
			System.out.println("Amount deposited :"+ amount);
			System.out.println("----------");
			System.out.println("Balance:" + balance);
		}
		else {
			System.out.println("Invalid deposit amount");
		}
	}
		void withDraw(double amount) {
			if(amount>0 && amount<=20000) {
				balance=balance-amount;
				System.out.println("Amount withdraw:" + amount);
				System.out.println("Balance after withdraw");
			}
		}
}
	class savingAccount extends BankAccount
	{

		void CalculateInterset()
		{
			double rate = 5.0;
			double intrest=balance*rate/100;
			balance=balance+intrest;
			System.out.println("Interset :"+ intrest);
			System.out.println("Balance :" +balance);
		}
	}
public class SingleLevelInheritatnceDemo {

	public static void main(String[] args) {
		savingAccount obj=new savingAccount();
		obj.deposit(30000);
		obj.withDraw(2000);
		obj.CalculateInterset();
		
	}

}

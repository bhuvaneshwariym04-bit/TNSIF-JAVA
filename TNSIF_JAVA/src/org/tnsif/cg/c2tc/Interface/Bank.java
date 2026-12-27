package org.tnsif.cg.c2tc.Interface;

public interface Bank {
   void deposit(double amount);
   void withDraw(double amount);
   double getInterestRate();
   
}
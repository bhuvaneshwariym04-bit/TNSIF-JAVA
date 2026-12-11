package org.tnsif.cg.c2tc.oops;

class Bank {
    void getLoanInterestRate() {
    }
}

class SBI1 extends Bank {
    @Override
    void getLoanInterestRate() {
        System.out.println("SBI interest rate: 12.3%");
    }
}

class HDFC extends Bank {
    @Override
    void getLoanInterestRate() {
        System.out.println("HDFC interest rate: 7.6%");
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        SBI1 sbi = new SBI1();
        HDFC hdfc = new HDFC();

        sbi.getLoanInterestRate();
        hdfc.getLoanInterestRate();

    }
}
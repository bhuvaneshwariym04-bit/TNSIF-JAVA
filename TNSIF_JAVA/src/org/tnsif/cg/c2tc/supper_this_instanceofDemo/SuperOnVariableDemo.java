package org.tnsif.cg.c2tc.supper_this_instanceofDemo;
class Patient{
	double consulationFee=500;
}
class InsuredPatient extends Patient{
	double consulationFee=100;
	void ShowFee(){
		System.out.println("Fee with insurance:" +consulationFee );
		System.out.println("Normal fee:"+ super.consulationFee);
	}
}
public class SuperOnVariableDemo {

	public static void main(String[] args) {
		InsuredPatient insuredpatient=new InsuredPatient();
		insuredpatient.ShowFee();
	}

}

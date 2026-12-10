package org.tnsif.cg.c2tc.oops;
class Employee1{
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getEmployeeid() {
		return employeeid;
	}
	public void setEmployeeid(int employeeid) {
		this.employeeid = employeeid;
	}
	public double getSlary() {
		return slary;
	}
	public void setSlary(double slary) {
		this.slary = slary;
	}
	private int employeeid;
	private double slary;
}

public class UsingEncapsulation {

	public static void main(String[] args) {
		Employee1 emp= new Employee1();
		emp.setName("Bhuvana");
		
		emp.setEmployeeid(23);
		emp.setSlary(24000);
		System.out.println("Employee Name: "+ emp.getName());
		System.out.println("Employee ID :" + emp.getEmployeeid());
		System.out.println("Salary: "+ emp.getSlary());

	}

}

package org.constructorinj;

public class Employee2 {

	int id;
	String name;
	String dept;
	double msal;
	String cname;
	double bonusper;
	double taxper;
	boolean salslip;
	Employee2(int id,String name,String dept,double msal,String cname,double bonusper,double taxper,boolean salslip)
	{
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.msal=msal;
		this.cname=cname;
		this.bonusper=bonusper;
		this.taxper=taxper;
		this.salslip=salslip;
	}
	double ann;
	double bonus;
	double tax;
	double finalsal;
	public void calannualsal()
	{
		 ann=msal*12;
	}
	public void calannbonus()
	{
		 bonus=ann*bonusper/100;
	}
	public void calanntax()
	{
		tax=(ann+bonus)*taxper/100;
	}
	public void calfinal()
	{
		finalsal=ann+bonus-tax;
	}
	public void display()
	{
		calannualsal();
		calannbonus();
		calanntax();
		calfinal();
		System.out.println("Employee id: "+id);
		System.out.println("Employee name: "+name);
		System.out.println("Department: "+dept);
		System.out.println("Monthly Salary: "+msal);
		System.out.println("Annual Salary: "+ann);
		System.out.println("Annual Bonus: "+bonus);
		System.out.println("Tax Amount: "+tax);
		System.out.println("Final Annual Salary: "+finalsal);



	}
}

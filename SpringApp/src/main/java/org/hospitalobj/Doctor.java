package org.hospitalobj;

public class Doctor {

	int did;
	String dname;
	String special;
	double fees;
	
	Doctor(int did,String dname,String special,double fees)
	{
		this.did=did;
		this.dname=dname;
		this.special=special;
		this.fees=fees;
	}
	
	public void docdisplay()
	{
		System.out.println("Doctor Details");
		System.out.println("Doctor id :"+did);
		System.out.println("Doctor name :"+dname);
		System.out.println("specialization  :"+special);
		System.out.println("consultation Fee :"+fees);

	}
}

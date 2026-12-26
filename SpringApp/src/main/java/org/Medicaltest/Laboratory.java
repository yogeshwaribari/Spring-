package org.Medicaltest;

public class Laboratory {

	int labid;
	String labname;
	String lablocation;
	String labcontact;
	
	Laboratory(int labid,String labname,String lablocation,String labcontact)
	{
		this.labid=labid;
		this.labname=labname;
		this.lablocation=lablocation;
		this.labcontact=labcontact;
	}
	
	public void ldisplay()
	{
		System.out.println("Laboratory Details");
		System.out.println("Lab Id :"+labid);
		System.out.println("Lab Name :"+labname);
		System.out.println("Lab Location :"+lablocation);
		System.out.println("Lab Contact :"+labcontact);

	}
}

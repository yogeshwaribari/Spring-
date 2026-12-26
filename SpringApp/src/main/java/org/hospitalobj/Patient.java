package org.hospitalobj;

public class Patient {

	int pid;
	String pname;
	int age;
	String gender;
	String contnum;
	
	Patient(int pid,String pname,int age,String gender,String contnum)
	{
		this.pid=pid;
		this.pname=pname;
		this.age=age;
		this.gender=gender;
		this.contnum=contnum;
	}
	public void display()
	{
		System.out.println("Patient Details");
		System.out.println("Patient id :"+pid);
		System.out.println("Patient name :"+pname);
		System.out.println("Age :"+age);
		System.out.println("Gender :"+gender);
		System.out.println("Contact Number :"+contnum);
	}
}

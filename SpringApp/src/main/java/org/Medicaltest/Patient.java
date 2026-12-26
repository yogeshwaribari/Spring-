package org.Medicaltest;

public class Patient {

	int pid;
	String pname;
	int age;
	String blood;
	String contact;
	
	Patient(int pid,String pname,int age,String blood,String contact)
	{
		this.pid=pid;
		this.pname=pname;
		this.age=age;
		this.blood=blood;
		this.contact=contact;
		}
	
	public void pdisplay()
	{
		System.out.println("Patient Details");
		System.out.println("Patient id :"+pid);
		System.out.println("Patient name :"+pname);
		System.out.println("Age :"+age);
		System.out.println("Blood Grp :"+blood);
		System.out.println("Contact Number :"+contact);
	}
}

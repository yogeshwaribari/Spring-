package org.hospitalobj;

public class Appointment {

	int aid;
	String adate;
	String atime;
	Patient p;
	Doctor d;
	
	Appointment(int aid,String adate,String atime,Patient p,Doctor d)
	{
		this.aid=aid;
		this.adate=adate;
		this.atime=atime;
		this.p=p;
		this.d=d;
	}
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("HOSPITAL PATIENT MANAGEMENT SYSTEM");
		p.display();
		d.docdisplay();
		System.out.println("Appointment Details");
		System.out.println("Appointment id :"+aid);
		System.out.println("Appointment Date :"+adate);
		System.out.println("Appointment Time :"+atime);
	}
}

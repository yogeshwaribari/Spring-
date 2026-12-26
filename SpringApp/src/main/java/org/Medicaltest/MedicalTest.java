package org.Medicaltest;

public class MedicalTest {

	int testid;
	String testname;
	String testDate;
	double testcharge;
	Patient p;
	Laboratory l;
	
	MedicalTest(int testid,String testname,String testDate,double testcharge,Patient p,Laboratory l)
	{
		this.testid=testid;
		this.testname=testname;
		this.testDate=testDate;
		this.testcharge=testcharge;
		this.p=p;
		this.l=l;
	}
	
	public void mdisplay()
	{
		p.pdisplay();
		l.ldisplay();
		System.out.println("Medical Test Details");
		System.out.println("Test id :"+testid);
		System.out.println("Test name :"+testname);
		System.out.println("Test date :"+testDate);
		System.out.println("Test charge :"+testcharge);
	}
}

package org.LoanApp;

public class Customer {

	private int cid;
	private String cname;
	private int mntincome;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getMntincome() {
		return mntincome;
	}
	public void setMntincome(int mntincome) {
		this.mntincome = mntincome;
	}
	public String getEmptype() {
		return emptype;
	}
	public void setEmptype(String emptype) {
		this.emptype = emptype;
	}
	private String emptype;
	
	Customer(int cid,String cname,int mntincome,String emptype)
	{
		this.cid=cid;
		this.cname=cname;
		this.mntincome=mntincome;
		this.emptype=emptype;
	}
	
	public void custdisplay()
	{
		System.out.println("Cust ID :"+cid);
		System.out.println("Cust Name :"+cname);
		System.out.println("Monthly income :"+mntincome);
		System.out.println("Employee Type :"+emptype);
	}
}

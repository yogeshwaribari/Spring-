package org.ATMcash;

public class BankAccout {

	private int accno;

	public int getAccno() {
		return accno;
	}

	public void setAccno(int accno) {
		this.accno = accno;
	}

	public String getAccname() {
		return accname;
	}

	public void setAccname(String accname) {
		this.accname = accname;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	private String accname;
	private double bal;

	BankAccout(int accno, String accname, double bal) {
		this.accno = accno;
		this.accname = accname;
		this.bal = bal;
	}
	
	public void bankdisplay()
	{
		System.out.println("Account Number :"+accno);
		System.out.println("Account holder name :"+accname);
		System.out.println("Balance :"+bal);
	}
}

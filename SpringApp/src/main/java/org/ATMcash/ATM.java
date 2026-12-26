package org.ATMcash;

public class ATM {
	
	private BankAccout bc;
	ATM(BankAccout bc)
	{
		this.bc=bc;
	}
	
	public void withdraw(int wamt)
	{
		bc.bankdisplay();
		if(wamt>bc.getBal())
		{
			System.out.println("Amount Insufficient");
		}
		else
		{
			double famt=bc.getBal()-wamt;
			System.out.println("Withdraw amount successful");
			System.out.println("Available Balace ="+famt);
		}
	}

}

package org.LoanApp;

public class Loan {
	private Customer c;
	Loan(Customer c)
	{
		this.c=c;
	}
	
	public void loan(int loanamt) {
		c.custdisplay();
		
		if(c.getMntincome()>=25000)
		{
			System.out.println("customer income : Eligible");
		}
		if(c.getEmptype().equals("salaried") || c.getEmptype().equals("self-employed")) 
		{
			System.out.println("valid employment type");
		}
		else
		{
			System.out.println("Invalid employment type");
		}
		if(loanamt>0)
		{
			System.out.println("valid loan amount");
		}
		else
		{
			System.out.println("Invalid loan amount");
		}
		if(c.getMntincome()>=25000 && 
				(c.getEmptype().equals("salaried") || c.getEmptype().equals("self-employed")) 
						&& loanamt>0)
				{
					System.out.println("Loan application : Approved");
				}
		else
		{
			System.out.println("Loan application : Rejected");
		}
	}
}

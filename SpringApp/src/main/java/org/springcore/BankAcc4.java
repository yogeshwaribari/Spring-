/*Assignment 4: Bank Account Management System
Problem Statement: Develop a Bank Account Management System using a single POJO class named
BankAccount.
Description:
Create a BankAccount class with the following properties:
1. Account Number
2. Account Holder Name
3. Bank Name
4. Account Type
5. Account Balance
Requirements:
Declare all properties as private.
Create setter methods to inject account information.
Create a method to display account details.
Create a method to check whether the account balance is greater than ₹10,000.
Create an object of the BankAccount class.
Inject all values using setter methods.
Display account details and balance status.
Expected Output:

Account Number: 123456789
Account Holder: Priya Deshmukh
Bank Name: SBI
Account Type: Savings
Account Balance: 25000
Balance Status: Sufficient Balance

*/
package org.springcore;

public class BankAcc4 {
	private long accno;
	private String name;
	private String bname;
	public long getAccno() {
		return accno;
	}
	public void setAccno(long accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getBal() {
		return bal;
	}
	public void setBal(int bal) {
		this.bal = bal;
	}
	private String type;
	private int bal;
	public void checkbal() {
		System.out.println("Account no: "+accno);
		System.out.println("Name: "+name);
		System.out.println("bname: "+bname);
		System.out.println("Account type: "+type);
		System.out.println("Account bal: "+bal);
		
		if(bal>10000)
		{
			System.out.println("Balance Status: Sufficient Balance");
		}
		else
		{
			System.out.println("Balance Status: Insufficient Balance");
			
		}

		
		
	}
	
	

}


/*Assignment 1: Bank Account Management System
Banking Domain
Beginner
Description
Develop a Bank Account Management System using Spring Constructor Injection. The application
should maintain customer information and bank account information.
A bank customer has personal details, while their bank account contains account-related
information. The Bank Account class should receive the Customer object through its constructor.
Scenario
A bank wants to develop an application to manage customer bank accounts. Every account belongs
to a particular customer.
When the application starts, it should display customer details along with their account information.
Requirements
1. Create a class named Customer
Properties:
Property Data
Type
customerId int
customerNam
e String
mobileNumber String
email String
address String
Requirements:
Create a parameterized constructor.
Initialize all properties through the constructor.
Create a method to display customer details.
2. Create a class named BankAccount
Properties:
Property Data Type

accountNumbe
r long
accountType String
balance double
customer Customer
(Object)
Requirements:
Create a parameterized constructor.
Inject the Customer object through the constructor.
Create a method to display complete bank account information.
Display customer details along with account information.
3. Spring Configuration Requirements
Configure both classes as Spring beans.
Inject the Customer bean into the BankAccount bean using constructor injection.
Use XML ref for object dependency injection.
Retrieve the BankAccount bean from the Spring container.
Expected Output
BANK ACCOUNT MANAGEMENT SYSTEM

Customer Details
Customer ID: 101
Customer Name: Rahul Sharma
Mobile Number: 9876543210
Email: rahul@gmail.com
Address: Pune

Bank Account Details
Account Number: 123456789
Account Type: Savings
Available Balance: 75000.0
*/
package org.objectdepend;

public class BankAccount1 {
	 Customer1 customer;
	long accno;
	String type;
	double bal;
	public BankAccount1( Customer1 customer,long accno,String type,double bal)
	{
		this.accno=accno;
		this.type=type;
		this.bal=bal;
		this.customer=customer;
	}
	void display()
	{
		
		//customer made method lihun call karu shakto 
		System.out.println("Customer Details");
		System.out.println("id :"+customer.cid);
		System.out.println("name :"+customer.cname);
		System.out.println("Mobile Number :"+customer.mobno);
		System.out.println("Email :"+customer.email);
		System.out.println("Address :"+customer.address);
		
		System.out.println("Bank Account Details");
		System.out.println("Account Number :"+accno);
		System.out.println("Account type :"+type);
		System.out.println("Available Balance :"+bal);


	}
	
}

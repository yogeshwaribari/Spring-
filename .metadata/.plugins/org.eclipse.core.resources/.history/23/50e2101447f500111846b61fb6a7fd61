package org.LoanApp;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LoanAppmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("Loan.xml");
Loan l=(Loan)c.getBean("l");

Scanner xyz=new Scanner(System.in);
System.out.println("Enter Loan Amt");
int lamt=xyz.nextInt();
l.loan(lamt);
	}

}

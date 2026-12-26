package org.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankAcc4main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c= new ClassPathXmlApplicationContext("testdata.xml");
		Object obj=c.getBean("b");
		BankAcc4 b=(BankAcc4)obj;
		b.checkbal();

	}

}

package org.objectdepend;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankAcc1 {

	public static void main(String x[])
	{
		ClassPathXmlApplicationContext c= new ClassPathXmlApplicationContext("obj1.xml");
		BankAccount1 b=(BankAccount1)c.getBean("b");
		b.display();
	}
}

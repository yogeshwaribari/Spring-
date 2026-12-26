package org.ATMcash;
import java.util.*;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ATMmain {
	public static void main(String x[])
	{
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("ATMcash.xml");
		ATM a=(ATM)c.getBean("A");
		
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter your withdraw amount");
		int wamt=xyz.nextInt();
		a.withdraw(wamt);
		
		
	}

}

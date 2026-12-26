package org.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Product3main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext  c= new ClassPathXmlApplicationContext("testdata.xml");
		Object obj=c.getBean("p");
		Product3 p1=(Product3)obj;
		p1.cal();

	}

}
